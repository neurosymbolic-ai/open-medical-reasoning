///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 21+
//DEPS com.fasterxml.jackson.core:jackson-databind:2.18.2
//DEPS com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.18.2

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.*;
import java.util.stream.Stream;

/**
 * Pure-Java JBang Catalog Builder for YPipe KnowledgeModules Repository.
 * Deterministically and idempotently rebuilds catalog.jsonld, NOTICE, and missing
 * LICENSES/<id>.txt files on the main branch from .github/templates/NOTICE.template.txt and all
 * <slug>/ directories present in the repository. For root README.md, only the
 * MODULES-TABLE marker block is updated in place (initial README.md creation and root LICENSE
 * bootstrapping live in github-publisher's RepoBootstrapService).
 */
public class RebuildCatalog {

    private static final ObjectMapper JSON = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private static final ObjectMapper YAML = new YAMLMapper();
    private static final Set<String> SKIP_DIRS = Set.of(".git", ".github", "LICENSES", "licenses");
    private static final String MODULES_START_MARKER = "<!-- MODULES-TABLE:START -->";
    private static final String MODULES_END_MARKER = "<!-- MODULES-TABLE:END -->";

    private record ModuleMeta(
            String slug,
            String label,
            String domain,
            List<String> areas,
            List<String> keywords,
            String extractedAt,
            String applicabilityStatus,
            String reviewStatus,
            String moduleLicense,
            String sourceLicense,
            boolean publicPublishAllowed,
            String copyrightStatement,
            String attribution,
            String doi,
            String url
    ) {}

    public static void main(String[] args) throws Exception {
        Path repoRoot = Path.of("").toAbsolutePath().normalize();
        List<ModuleMeta> modules = collectModules(repoRoot);

        // 0. Ensure root LICENSES/<SPDX-or-LicenseRef>.txt exists for every module's license (without overwriting existing files)
        Path rootLicensesDir = repoRoot.resolve("LICENSES");
        Files.createDirectories(rootLicensesDir);
        for (ModuleMeta m : modules) {
            String licId = m.moduleLicense();
            if (licId == null || licId.isBlank() || "UNKNOWN".equalsIgnoreCase(licId)) {
                continue;
            }
            String safeLicFile = licId.replaceAll("[^A-Za-z0-9._-]", "-") + ".txt";
            Path targetLic = rootLicensesDir.resolve(safeLicFile);
            if (!Files.isRegularFile(targetLic)) {
                Path slugCustomLic = repoRoot.resolve(m.slug()).resolve("LICENSE-CUSTOM.txt");
                Path slugLic = repoRoot.resolve(m.slug()).resolve("LICENSE");
                boolean isCustomRef = licId.regionMatches(true, 0, "LicenseRef-", 0, "LicenseRef-".length());
                if (isCustomRef && Files.isRegularFile(slugCustomLic) && Files.size(slugCustomLic) > 0) {
                    copyCanonicalLicenseText(slugCustomLic, targetLic);
                } else if (Files.isRegularFile(slugLic) && Files.size(slugLic) > 0) {
                    copyCanonicalLicenseText(slugLic, targetLic);
                }
            }
        }

        // 1. catalog.jsonld (preserve dateModified if dataset array is unchanged)
        List<Map<String, Object>> datasets = new ArrayList<>();
        for (ModuleMeta m : modules) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("@type", "Dataset");
            item.put("identifier", m.slug());
            item.put("name", m.label());
            if (!m.domain().isBlank()) item.put("domain", m.domain());
            if (!m.areas().isEmpty()) item.put("areas", m.areas());
            if (!m.keywords().isEmpty()) {
                item.put("keywords", m.keywords());
            } else if (!m.domain().isBlank()) {
                item.put("keywords", List.of(m.domain()));
            }
            if (!m.extractedAt().isBlank()) item.put("dateCreated", m.extractedAt());
            if (!m.applicabilityStatus().isBlank()) item.put("applicabilityStatus", m.applicabilityStatus());
            if (!m.reviewStatus().isBlank()) item.put("reviewStatus", m.reviewStatus());
            if (!m.moduleLicense().isBlank()) item.put("license", m.moduleLicense());
            if (!m.attribution().isBlank()) item.put("creditText", m.attribution());
            item.put("url", m.slug() + "/README.md");
            datasets.add(item);
        }

        Path catPath = repoRoot.resolve("catalog.jsonld");
        String dateModified = Instant.now().toString();
        if (Files.isRegularFile(catPath)) {
            try {
                JsonNode oldCat = JSON.readTree(Files.readString(catPath, StandardCharsets.UTF_8));
                JsonNode newDsNode = JSON.valueToTree(datasets);
                if (oldCat.path("dataset").equals(newDsNode) && !oldCat.path("dateModified").asText("").isBlank()) {
                    dateModified = oldCat.path("dateModified").asText();
                }
            } catch (Exception ignored) {
            }
        }

        Map<String, Object> catalog = new LinkedHashMap<>();
        catalog.put("@context", "https://schema.org");
        catalog.put("@type", "DataCatalog");
        catalog.put("name", "YPipe KnowledgeModules Repository");
        catalog.put("dateModified", dateModified);
        catalog.put("dataset", datasets);
        writeIfChanged(catPath, JSON.writeValueAsString(catalog) + "\n");

        // 2. Root NOTICE (deterministically rendered from .github/templates/NOTICE.template.txt + live modules ledger)
        Path noticeTemplatePath = repoRoot.resolve(".github/templates/NOTICE.template.txt");
        String noticeHeader = Files.isRegularFile(noticeTemplatePath)
                ? Files.readString(noticeTemplatePath, StandardCharsets.UTF_8)
                : "5. Published KnowledgeModules Attribution Ledger\n";
        if (!noticeHeader.endsWith("\n")) {
            noticeHeader += "\n";
        }

        StringBuilder notice = new StringBuilder(noticeHeader);
        if (modules.isEmpty()) {
            notice.append("   No KnowledgeModules currently present in this repository.\n");
        } else {
            for (ModuleMeta m : modules) {
                notice.append("-------------------------------------------------------------------\n");
                notice.append("Module: ").append(m.slug()).append(" (").append(m.label()).append(")\n");
                notice.append("SPDX-License-Identifier: ").append(m.moduleLicense()).append("\n");
                notice.append("Upstream Source License: ").append(m.sourceLicense()).append("\n");
                if (!m.copyrightStatement().isBlank()) {
                    notice.append("Copyright: ").append(m.copyrightStatement()).append("\n");
                }
                notice.append("Required Attribution: ").append(m.attribution()).append("\n");
                if (!m.doi().isBlank()) {
                    String cleanDoi = m.doi().replaceFirst("^https?://(?:dx\\.)?doi\\.org/", "");
                    notice.append("DOI: https://doi.org/").append(cleanDoi).append("\n");
                }
                if (!m.url().isBlank()) {
                    notice.append("Source URL: ").append(m.url()).append("\n");
                }
                notice.append("Modifications: Converted prose, tables, and formulas into symbolic .ypipe rules, ontology triples, and parameter schemas.\n");
                notice.append("No Endorsement: Attribution does not imply endorsement by the original authors or publisher.\n");
            }
        }
        writeIfChanged(repoRoot.resolve("NOTICE"), notice.toString());

        // 3. Root README.md (preserve existing root README.md and only update the MODULES-TABLE marker block)
        String modulesBlock = renderModulesMarkerBlock(modules);
        String updatedReadme = updateReadme(repoRoot, modulesBlock);
        writeIfChanged(repoRoot.resolve("README.md"), updatedReadme);
        System.out.println("Rebuilt catalog.jsonld, NOTICE, and README.md modules table for " + modules.size() + " module(s).");
    }

    private static void copyCanonicalLicenseText(Path source, Path target) throws IOException {
        String raw = Files.readString(source, StandardCharsets.UTF_8).replace("\r\n", "\n");
        String[] lines = raw.split("\n", -1);
        int idx = 0;
        while (idx < lines.length) {
            String trimmed = lines[idx].trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                idx++;
            } else {
                break;
            }
        }
        String content = (idx > 0 && idx < lines.length)
                ? String.join("\n", Arrays.copyOfRange(lines, idx, lines.length))
                : raw;
        if (!content.endsWith("\n")) {
            content = content + "\n";
        }
        Files.writeString(target, content, StandardCharsets.UTF_8);
    }

    private static void writeIfChanged(Path target, String content) throws IOException {
        if (Files.isRegularFile(target)) {
            String existing = Files.readString(target, StandardCharsets.UTF_8);
            if (existing.equals(content)) {
                return;
            }
        }
        Files.writeString(target, content, StandardCharsets.UTF_8);
    }

    private static String renderModulesMarkerBlock(List<ModuleMeta> modules) {
        StringBuilder block = new StringBuilder();
        block.append(MODULES_START_MARKER).append("\n");
        block.append("## Modules (").append(modules.size()).append(")\n\n");
        if (modules.isEmpty()) {
            block.append("_No modules published yet._\n");
        } else {
            block.append("| Study | Areas & Keywords | License | Links |\n");
            block.append("| --- | --- | --- | --- |\n");
            for (ModuleMeta m : modules) {
                String studyCell = m.label().equals(m.slug())
                        ? "[`" + m.slug() + "`](" + m.slug() + "/)"
                        : "**[" + escapeMdCell(m.label()) + "](" + m.slug() + "/README.md)**<br>[`" + m.slug() + "`](" + m.slug() + "/)";
                String areasText = !m.areas().isEmpty()
                        ? formatInlineCodeList(m.areas())
                        : (!m.domain().isBlank() ? formatInlineCodeList(List.of(m.domain())) : "—");
                String areasAndKeywordsCell = m.keywords().isEmpty()
                        ? areasText
                        : areasText + "<details><summary>" + m.keywords().size()
                                + (m.keywords().size() == 1 ? " keyword" : " keywords")
                                + "</summary>" + formatHtmlCodeList(m.keywords()) + "</details>";
                String licenseCell = buildLicenseCell(m);
                String sourceCell = buildSourceLinkCell(m);
                String moduleLinks = "[Overview](" + m.slug() + "/README.md) · "
                        + "[Details](" + m.slug() + "/structureddetails.md) · "
                        + "[NOTICE](" + m.slug() + "/NOTICE)";
                String linksCell = "—".equals(sourceCell)
                        ? moduleLinks
                        : moduleLinks + "<br>" + sourceCell;
                block.append("| ").append(studyCell)
                        .append(" | ").append(areasAndKeywordsCell)
                        .append(" | ").append(licenseCell)
                        .append(" | ").append(linksCell)
                        .append(" |\n");
            }
        }
        block.append(MODULES_END_MARKER);
        return block.toString();
    }

    private static String updateReadme(Path repoRoot, String modulesBlock) throws IOException {
        Path readmePath = repoRoot.resolve("README.md");
        if (!Files.isRegularFile(readmePath)) {
            return modulesBlock + "\n";
        }
        String baseContent = Files.readString(readmePath, StandardCharsets.UTF_8);

        int startIdx = baseContent.indexOf(MODULES_START_MARKER);
        int endIdx = baseContent.indexOf(MODULES_END_MARKER);
        if (startIdx >= 0 && endIdx > startIdx) {
            return baseContent.substring(0, startIdx)
                    + modulesBlock
                    + baseContent.substring(endIdx + MODULES_END_MARKER.length());
        }
        throw new IOException("Root README.md is missing required marker pair: "
                + MODULES_START_MARKER + " ... " + MODULES_END_MARKER
                + " (cannot update modules table without overwriting custom README content).");
    }

    private static List<ModuleMeta> collectModules(Path repoRoot) throws IOException {
        List<ModuleMeta> modules = new ArrayList<>();
        try (Stream<Path> entries = Files.list(repoRoot)) {
            List<Path> dirs = entries
                    .filter(Files::isDirectory)
                    .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                    .toList();
            for (Path dir : dirs) {
                String slug = dir.getFileName().toString();
                if (slug.startsWith(".") || SKIP_DIRS.contains(slug)) {
                    continue;
                }
                Path manifestPath;
                try (Stream<Path> files = Files.list(dir)) {
                    manifestPath = files
                            .filter(p -> p.getFileName().toString().endsWith(".knowledgemodule.ypipe"))
                            .findFirst()
                            .orElse(null);
                }
                if (manifestPath == null) {
                    continue;
                }
                JsonNode manifest = YAML.readTree(Files.readString(manifestPath, StandardCharsets.UTF_8));
                JsonNode meta = manifest.path("metadata");
                JsonNode spec = manifest.path("spec");
                Path provPath = dir.resolve(slug + ".provenance.ypipe");
                JsonNode prov = Files.isRegularFile(provPath)
                        ? YAML.readTree(Files.readString(provPath, StandardCharsets.UTF_8))
                        : YAML.createObjectNode();
                JsonNode cit = prov.has("citation") ? prov.path("citation") : spec.path("citation");
                JsonNode lic = prov.path("licensing");
                JsonNode app = spec.path("applicability");
                JsonNode gov = spec.path("governance");

                String moduleLicense = firstNonBlank(
                        lic.path("moduleLicense").asText(""),
                        cit.path("moduleLicense").asText(""),
                        cit.path("license").asText(""),
                        "UNKNOWN");
                String sourceLicense = firstNonBlank(
                        lic.path("sourceLicense").asText(""),
                        lic.path("license").asText(""),
                        cit.path("license").asText(""),
                        "UNKNOWN");
                boolean publishAllowed = lic.has("publicPublishAllowed")
                        ? lic.path("publicPublishAllowed").asBoolean(true)
                        : true;
                String attribution = firstNonBlank(
                        cit.path("attribution").asText(""),
                        spec.path("label").asText(""),
                        slug);

                modules.add(new ModuleMeta(
                        slug,
                        firstNonBlank(spec.path("label").asText(""), slug),
                        spec.path("domain").asText(""),
                        extractStringList(spec.path("areas")),
                        extractStringList(spec.path("keywords")),
                        meta.path("extractedAt").asText(""),
                        app.path("status").asText(""),
                        gov.path("status").asText(""),
                        moduleLicense,
                        sourceLicense,
                        publishAllowed,
                        lic.path("copyrightStatement").asText(""),
                        attribution,
                        cit.path("doi").asText(""),
                        cit.path("url").asText("")));
            }
        }
        return modules;
    }

    private static String buildLicenseCell(ModuleMeta m) {
        String modLic = escapeMdCell(m.moduleLicense());
        String srcLic = escapeMdCell(m.sourceLicense());
        if (srcLic.equals("—") || srcLic.equalsIgnoreCase("UNKNOWN") || srcLic.equalsIgnoreCase(modLic)) {
            return "`" + modLic + "`";
        }
        return "`" + modLic + "`<br><sub>Source: `" + srcLic + "`</sub>";
    }

    private static String buildSourceLinkCell(ModuleMeta m) {
        List<String> links = new ArrayList<>();
        if (!m.doi().isBlank()) {
            String cleanDoi = m.doi().replaceFirst("^https?://(?:dx\\.)?doi\\.org/", "");
            links.add("[DOI](https://doi.org/" + cleanDoi + ")");
        }
        if (!m.url().isBlank()) {
            links.add("[Source](" + m.url().replace(")", "%29") + ")");
        }
        return links.isEmpty() ? "—" : String.join(" · ", links);
    }

    private static List<String> extractStringList(JsonNode arrayNode) {
        if (arrayNode == null || !arrayNode.isArray()) {
            return List.of();
        }
        Map<String, String> unique = new LinkedHashMap<>();
        for (JsonNode item : arrayNode) {
            String value = item.asText("").trim();
            if (!value.isBlank()) {
                unique.putIfAbsent(value.toLowerCase(Locale.ROOT), value);
            }
        }
        return List.copyOf(unique.values());
    }

    private static String formatInlineCodeList(List<String> items) {
        if (items == null || items.isEmpty()) {
            return "—";
        }
        List<String> out = new ArrayList<>();
        for (String item : items) {
            if (item != null && !item.isBlank()) {
                String clean = item.replace("\r", " ")
                        .replace("\n", " ")
                        .replace("`", "")
                        .replace("|", "\\|")
                        .trim();
                if (!clean.isEmpty()) {
                    out.add("`" + clean + "`");
                }
            }
        }
        return out.isEmpty() ? "—" : String.join(", ", out);
    }

    private static String formatHtmlCodeList(List<String> items) {
        if (items == null || items.isEmpty()) {
            return "—";
        }
        List<String> out = new ArrayList<>();
        for (String item : items) {
            if (item != null && !item.isBlank()) {
                String clean = item.replace("\r", " ")
                        .replace("\n", " ")
                        .replace("&", "&amp;")
                        .replace("<", "&lt;")
                        .replace(">", "&gt;")
                        .replace("|", "\\|")
                        .trim();
                if (!clean.isEmpty()) {
                    out.add("<code>" + clean + "</code>");
                }
            }
        }
        return out.isEmpty() ? "—" : String.join(", ", out);
    }

    private static String escapeMdCell(String value) {
        if (value == null || value.isBlank()) {
            return "—";
        }
        return value.replace("\r", " ").replace("\n", " ").replace("|", "\\|").trim();
    }

    private static String firstNonBlank(String... values) {
        for (String v : values) {
            if (v != null && !v.isBlank()) {
                return v.trim();
            }
        }
        return "";
    }
}
