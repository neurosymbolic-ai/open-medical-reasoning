///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 21+
//DEPS com.fasterxml.jackson.core:jackson-databind:2.23.0
//DEPS com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.23.0

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.yaml.snakeyaml.LoaderOptions;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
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
    private static final ObjectMapper YAML = createLargeYamlMapper();

    private static ObjectMapper createLargeYamlMapper() {
        LoaderOptions opts = new LoaderOptions();
        opts.setCodePointLimit(64 * 1024 * 1024);
        return new YAMLMapper(YAMLFactory.builder().loaderOptions(opts).build());
    }
    private static final Set<String> SKIP_DIRS = Set.of(".git", ".github", "LICENSES", "licenses", "assets");
    private static final String MODULES_START_MARKER = "<!-- MODULES-TABLE:START -->";
    private static final String MODULES_END_MARKER = "<!-- MODULES-TABLE:END -->";
    private static final String DEFAULT_REASONING_BASE_URL = "https://ypipe.com/reasoning";

    private record ModuleMeta(
            String slug,
            String relPath,
            String version,
            String sourceVersion,
            String label,
            List<String> domains,
            Map<String, List<String>> domainClassifications,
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
        String ownerRepo = resolveGithubOwnerRepo(repoRoot);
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
                Path slugCustomLic = repoRoot.resolve(m.relPath()).resolve("LICENSE-CUSTOM.txt");
                Path slugLic = repoRoot.resolve(m.relPath()).resolve("LICENSE");
                boolean isCustomRef = licId.regionMatches(true, 0, "LicenseRef-", 0, "LicenseRef-".length());
                if (isCustomRef && Files.isRegularFile(slugCustomLic) && Files.size(slugCustomLic) > 0) {
                    copyCanonicalLicenseText(slugCustomLic, targetLic);
                } else if (Files.isRegularFile(slugLic) && Files.size(slugLic) > 0) {
                    copyCanonicalLicenseText(slugLic, targetLic);
                }
            }
        }

        // 1. catalog.jsonld (preserve dateModified if dataset array is unchanged)
        String reasoningBase = firstNonBlank(
                System.getenv("YPIPE_REASONING_BASE_URL"),
                System.getProperty("ypipe.catalog.reasoningBaseUrl"),
                DEFAULT_REASONING_BASE_URL).replaceAll("/+$", "");
        String repoSlug = extractRepoSlug(ownerRepo);

        List<Map<String, Object>> datasets = new ArrayList<>();
        for (ModuleMeta m : modules) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("@type", "Dataset");
            item.put("identifier", m.slug());
            if (!m.version().isBlank()) item.put("version", m.version());
            if (!m.sourceVersion().isBlank()) item.put("sourceVersion", m.sourceVersion());
            item.put("name", m.label());
            if (!m.domains().isEmpty()) item.put("domains", m.domains());
            if (!m.domainClassifications().isEmpty()) item.put("domainClassifications", m.domainClassifications());
            if (!m.keywords().isEmpty()) {
                item.put("keywords", m.keywords());
            } else if (!m.domains().isEmpty()) {
                item.put("keywords", List.of(m.domains().get(0)));
            }
            if (!m.extractedAt().isBlank()) item.put("dateCreated", m.extractedAt());
            if (!m.applicabilityStatus().isBlank()) item.put("applicabilityStatus", m.applicabilityStatus());
            if (!m.reviewStatus().isBlank()) item.put("reviewStatus", m.reviewStatus());
            if (!m.moduleLicense().isBlank()) item.put("license", m.moduleLicense());
            if (!m.attribution().isBlank()) item.put("creditText", m.attribution());
            item.put("url", m.relPath() + "/README.md");
            if (!repoSlug.isBlank()) {
                item.put("sameAs", reasoningBase + "/" + repoSlug + "/" + m.relPath() + "/");
            }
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
        catalog.put("apiVersion", "ypipe.com/v2");
        catalog.put("kind", "KnowledgeModuleCatalog");
        catalog.put("@context", "https://schema.org");
        catalog.put("@type", "DataCatalog");
        catalog.put("name", !ownerRepo.isBlank()
                ? "YPipe KnowledgeModules (" + ownerRepo + ")"
                : "YPipe KnowledgeModules Repository");
        if (!repoSlug.isBlank()) {
            catalog.put("url", reasoningBase + "/" + repoSlug + "/");
        }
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
        String modulesBlock = renderModulesMarkerBlock(modules, ownerRepo);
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

    private static String renderModulesMarkerBlock(List<ModuleMeta> modules, String ownerRepo) {
        String reasoningBase = firstNonBlank(
                System.getenv("YPIPE_REASONING_BASE_URL"),
                System.getProperty("ypipe.catalog.reasoningBaseUrl"),
                DEFAULT_REASONING_BASE_URL).replaceAll("/+$", "");
        String repoSlug = extractRepoSlug(ownerRepo);

        StringBuilder block = new StringBuilder();
        block.append(MODULES_START_MARKER).append("\n");
        block.append("## Modules (").append(modules.size()).append(")\n\n");
        if (modules.isEmpty()) {
            block.append("_No modules published yet._\n");
        } else {
            block.append("| Study | Domains & Keywords | License | Links |\n");
            block.append("| --- | --- | --- | --- |\n");
            for (ModuleMeta m : modules) {
                String studyCell = m.label().equals(m.slug())
                        ? "[`" + m.slug() + "`](" + m.relPath() + "/)"
                        : "**[" + escapeMdCell(m.label()) + "](" + m.relPath() + "/README.md)**<br>[`" + m.slug() + "`](" + m.relPath() + "/)";
                String domainsText = !m.domains().isEmpty()
                        ? formatInlineCodeList(m.domains())
                        : "—";
                String areasAndKeywordsCell = m.keywords().isEmpty()
                        ? domainsText
                        : domainsText + "<details><summary>" + m.keywords().size()
                                + (m.keywords().size() == 1 ? " keyword" : " keywords")
                                + "</summary>" + formatHtmlCodeList(m.keywords()) + "</details>";
                String licenseCell = buildLicenseCell(m);
                List<String> linkItems = new ArrayList<>();
                if (!ownerRepo.isBlank() && !repoSlug.isBlank()) {
                    String studyPageUrl = reasoningBase + "/" + repoSlug + "/" + m.relPath() + "/";
                    String runLocallyUrl = reasoningBase + "/?knowledgemodule=https://github.com/"
                            + ownerRepo + "/blob/main/" + m.relPath() + "/" + m.slug() + ".knowledgemodule.ypipe";
                    linkItems.add("**[Run&nbsp;Locally](" + runLocallyUrl + ")**");
                    linkItems.add("**[Study&nbsp;Page](" + studyPageUrl + ")**");
                }
                linkItems.add("[Overview](" + m.relPath() + "/README.md)");
                linkItems.add("[Details](" + m.relPath() + "/structureddetails.md)");
                linkItems.add("[NOTICE](" + m.relPath() + "/NOTICE)");
                linkItems.addAll(buildSourceLinks(m));
                String linksCell = String.join("<br>", linkItems);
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

    private static String resolveGithubOwnerRepo(Path repoRoot) {
        String candidate = firstNonBlank(
                System.getProperty("ypipe.catalog.githubRepo"),
                System.getenv("GITHUB_REPOSITORY"));
        if (!candidate.isBlank() && candidate.contains("/")) {
            return candidate.replaceAll("^/+|/+$", "");
        }
        try {
            Process p = new ProcessBuilder("git", "config", "--get", "remote.origin.url")
                    .directory(repoRoot.toFile())
                    .redirectErrorStream(true)
                    .start();
            if (p.waitFor() == 0) {
                String remote = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
                java.util.regex.Matcher m = java.util.regex.Pattern
                        .compile("github\\.com[:/]([^/\\s]+/[^/\\s]+?)(?:\\.git)?/?$")
                        .matcher(remote);
                if (m.find()) {
                    return m.group(1);
                }
            }
        } catch (Exception ignored) {
        }
        return "";
    }

    private static String extractRepoSlug(String ownerRepo) {
        if (ownerRepo == null || !ownerRepo.contains("/")) {
            return "";
        }
        String rawRepo = ownerRepo.substring(ownerRepo.indexOf('/') + 1).trim();
        return rawRepo.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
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
                String topName = dir.getFileName().toString();
                if (topName.startsWith(".") || SKIP_DIRS.contains(topName)) {
                    continue;
                }
                Path directManifest = findManifestInDir(dir);
                if (directManifest != null) {
                    modules.add(parseModuleMeta(dir, topName, topName, directManifest));
                } else {
                    try (Stream<Path> subEntries = Files.list(dir)) {
                        List<Path> subDirs = subEntries
                                .filter(Files::isDirectory)
                                .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                                .toList();
                        for (Path subDir : subDirs) {
                            String subSlug = subDir.getFileName().toString();
                            if (subSlug.startsWith(".")) continue;
                            Path subManifest = findManifestInDir(subDir);
                            if (subManifest != null) {
                                modules.add(parseModuleMeta(subDir, subSlug, topName + "/" + subSlug, subManifest));
                            }
                        }
                    }
                }
            }
        }
        return modules;
    }

    private static Path findManifestInDir(Path dir) throws IOException {
        try (Stream<Path> files = Files.list(dir)) {
            return files
                    .filter(p -> p.getFileName().toString().endsWith(".knowledgemodule.ypipe"))
                    .findFirst()
                    .orElse(null);
        }
    }

    private static ModuleMeta parseModuleMeta(Path dir, String slug, String relPath, Path manifestPath) throws IOException {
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

        return new ModuleMeta(
                slug,
                relPath,
                meta.path("version").asText(""),
                app.path("sourceVersion").asText(""),
                firstNonBlank(spec.path("label").asText(""), slug),
                extractDomainsFromSpec(spec),
                extractDomainClassifications(spec.path("domainClassifications")),
                extractStringList(spec.path("keywords")),
                firstNonBlank(spec.path("extractedAt").asText(""), meta.path("extractedAt").asText("")),
                app.path("status").asText(""),
                gov.path("status").asText(""),
                moduleLicense,
                sourceLicense,
                publishAllowed,
                lic.path("copyrightStatement").asText(""),
                attribution,
                cit.path("doi").asText(""),
                cit.path("url").asText(""));
    }

    private static List<String> extractDomainsFromSpec(JsonNode spec) {
        if (spec == null || spec.isMissingNode()) return List.of();
        Set<String> out = new LinkedHashSet<>();
        List<String> explicit = extractStringList(spec.path("domains"));
        for (String d : explicit) {
            String clean = normalizeDomainPath(d);
            if (!clean.isBlank()) out.add(clean);
        }
        String rawLegacyDomain = normalizeRootAlias(spec.path("domain").asText("").trim());
        List<String> legacyAreas = extractStringList(spec.path("areas"));
        if (out.isEmpty() && !legacyAreas.isEmpty()) {
            String rootOnly = rawLegacyDomain.contains("/")
                    ? rawLegacyDomain.substring(0, rawLegacyDomain.indexOf('/'))
                    : rawLegacyDomain;
            for (String area : legacyAreas) {
                String combinedRaw = (!rootOnly.isBlank()
                        && !"general".equals(rootOnly)
                        && !area.startsWith(rootOnly + "/"))
                        ? rootOnly + "/" + area
                        : area;
                String cleanArea = normalizeDomainPath(combinedRaw);
                if (!cleanArea.isBlank()) out.add(cleanArea);
            }
        }
        if (out.isEmpty() && !rawLegacyDomain.isBlank()) {
            out.add(rawLegacyDomain);
        }
        if (out.size() > 1) {
            List<String> snapshot = new ArrayList<>(out);
            out.removeIf(c -> snapshot.stream().anyMatch(o -> !o.equals(c) && o.startsWith(c + "/")));
        }
        return List.copyOf(out);
    }

    private static String normalizeRootAlias(String raw) {
        return normalizeDomainPath(raw);
    }

    private static String normalizeDomainPath(String raw) {
        if (raw == null || raw.isBlank()) return "";
        String[] parts = raw.trim().toLowerCase(Locale.ROOT).replace(':', '/').split("/+");
        List<String> rawParts = new ArrayList<>();
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].trim().replaceAll("[^a-z0-9_]+", "_").replaceAll("^_+|_+$", "");
            if (p.isBlank()) continue;
            if (rawParts.isEmpty()) {
                String head = switch (p) {
                    case "medicine", "clinical", "healthcare", "health" -> "medical";
                    case "pharmacology", "clinical_pharmacology", "pharmacy", "pharmacy_specialty" -> "medical/pharmacy_specialty";
                    case "endocrinology", "clinical_endocrinology", "endocrine" -> "medical/endocrine";
                    case "nephrology", "renal" -> "medical/renal";
                    case "toxicology", "clinical_toxicology", "toxicologic" -> "medical/toxicologic";
                    case "legal", "legislation", "jurisprudence" -> "law";
                    case "financial", "financial_compliance" -> "finance";
                    case "computer_science", "software", "it" -> "computing";
                    case "natural_sciences" -> "science";
                    case "enterprise_operations", "systems_engineering", "industrial_engineering", "operations" -> "engineering";
                    case "general_knowledge" -> "general";
                    case "world_relations" -> "general/world_relations";
                    case "howto" -> "creative_work/howto";
                    case "reference", "reference_dataset" -> "creative_work/reference_dataset";
                    default -> p;
                };
                for (String sub : head.split("/")) {
                    if (!sub.isBlank()) rawParts.add(sub);
                }
            } else {
                rawParts.add(p);
            }
        }
        if (rawParts.isEmpty()) return "";
        boolean isMedical = "medical".equals(rawParts.get(0));
        List<String> out = new ArrayList<>();
        for (int i = 0; i < rawParts.size(); i++) {
            String seg = rawParts.get(i);
            String mapped = (isMedical && i >= 1) ? canonicalizeMedicalSegment(seg, i == 1) : seg;
            for (String sub : mapped.split("/")) {
                if (!sub.isBlank() && (out.isEmpty() || !out.get(out.size() - 1).equals(sub))) {
                    out.add(sub);
                }
            }
        }
        return String.join("/", out);
    }

    private static String canonicalizeMedicalSegment(String seg, boolean topChild) {
        return switch (seg) {
            case "anesthesiology", "anaesthesiology", "anesthetic", "anaesthesia" -> "anesthesia";
            case "cardiology", "cardiac" -> "cardiovascular";
            case "vascular_medicine" -> topChild ? "cardiovascular/vascular_medicine" : "vascular_medicine";
            case "oral_surgery" -> topChild ? "dentistry/oral_surgery" : "oral_surgery";
            case "oral_maxillofacial_pathology", "oral_pathology" ->
                    topChild ? "dentistry/oral_maxillofacial_pathology" : "oral_maxillofacial_pathology";
            case "dermatologic" -> "dermatology";
            case "nutrition", "dietetics", "clinical_nutrition", "nutritional_science" -> "diet_nutrition";
            case "emergency_medicine" -> "emergency";
            case "critical_care", "intensive_care", "icu" -> topChild ? "emergency/critical_care" : "critical_care";
            case "endocrinology", "clinical_endocrinology" -> "endocrine";
            case "mineral_metabolism" -> topChild ? "endocrine/mineral_metabolism" : "mineral_metabolism";
            case "gastroenterology" -> "gastroenterologic";
            case "hepatology" -> topChild ? "gastroenterologic/hepatology" : "hepatology";
            case "genetics", "medical_genetics", "clinical_genetics", "genomics" -> "genetic";
            case "geriatrics", "gerontology" -> "geriatric";
            case "gynecology", "gynaecology" -> "gynecologic";
            case "hematology", "haematology" -> "hematologic";
            case "infectious_disease", "infectious_diseases" -> "infectious";
            case "laboratory_medicine", "clinical_chemistry" -> "laboratory_science";
            case "orthopedics", "orthopaedics", "orthopedic", "orthopaedic" -> "musculoskeletal";
            case "bone_metabolism" -> topChild ? "musculoskeletal/bone_metabolism" : "bone_metabolism";
            case "neurology", "neurosciences" -> "neurologic";
            case "obstetrics" -> "obstetric";
            case "oncology", "cancer_medicine" -> "oncologic";
            case "ophthalmologic" -> "ophthalmology";
            case "optometry" -> "optometric";
            case "otolaryngology", "ent" -> "otolaryngologic";
            case "immunology" -> topChild ? "pathology/immunology" : "immunology";
            case "allergy_immunology" -> topChild ? "pathology/allergy_immunology" : "allergy_immunology";
            case "pediatrics", "paediatrics" -> "pediatric";
            case "pharmacology", "clinical_pharmacology", "pharmacy" -> "pharmacy_specialty";
            case "physical_therapy", "rehabilitation" -> "physiotherapy";
            case "podiatry" -> "podiatric";
            case "internal_medicine", "family_medicine", "general_practice" -> "primary_care";
            case "psychiatry", "mental_health" -> "psychiatric";
            case "healthcare_policy", "health_policy" -> topChild ? "public_health/healthcare_policy" : "healthcare_policy";
            case "epidemiology" -> topChild ? "public_health/epidemiology" : "epidemiology";
            case "pulmonology", "respiratory_medicine", "pneumology" -> "pulmonary";
            case "radiology", "medical_imaging", "diagnostic_imaging" -> "radiography";
            case "nuclear_medicine" -> topChild ? "radiography/nuclear_medicine" : "nuclear_medicine";
            case "interventional_radiology" -> topChild ? "radiography/interventional_radiology" : "interventional_radiology";
            case "optical_imaging" -> topChild ? "radiography/optical_imaging" : "optical_imaging";
            case "nephrology" -> "renal";
            case "rheumatology" -> "rheumatologic";
            case "surgery", "general_surgery" -> "surgical";
            case "endocrine_surgery" -> topChild ? "surgical/endocrine_surgery" : "endocrine_surgery";
            case "bariatric_surgery" -> topChild ? "surgical/bariatric_surgery" : "bariatric_surgery";
            case "surgical_oncology" -> topChild ? "surgical/surgical_oncology" : "surgical_oncology";
            case "transplant_medicine" -> topChild ? "surgical/transplantation" : "transplantation";
            case "toxicology", "clinical_toxicology" -> "toxicologic";
            case "urology" -> "urologic";
            case "veterinary_medicine", "veterinary" -> "veterinary_care";
            case "zoological_medicine" -> topChild ? "veterinary_care/zoological_medicine" : "zoological_medicine";
            case "ckd_mbd", "chronic_kidney_disease_mineral_bone_disorder" -> "ckd_mineral_bone_disorder";
            case "mineral_bone_disorders", "mineral_disorder" -> "mineral_bone_disorder";
            case "endocrine_tumours" -> "endocrine_tumors";
            case "neuroendocrine_tumours" -> "neuroendocrine_tumors";
            case "kidney_stones" -> "nephrolithiasis";
            default -> seg;
        };
    }

    private static Map<String, List<String>> extractDomainClassifications(JsonNode clsNode) {
        if (clsNode == null || !clsNode.isObject()) return Map.of();
        Map<String, List<String>> out = new LinkedHashMap<>();
        Iterator<Map.Entry<String, JsonNode>> fields = clsNode.fields();
        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> e = fields.next();
            String key = e.getKey() == null ? "" : e.getKey().trim();
            if (key.isBlank()) continue;
            List<String> vals = extractStringList(e.getValue());
            if (!vals.isEmpty()) {
                out.put(key, vals);
            }
        }
        return out.isEmpty() ? Map.of() : Collections.unmodifiableMap(out);
    }

    private static String buildLicenseCell(ModuleMeta m) {
        String modLic = escapeMdCell(m.moduleLicense());
        String srcLic = escapeMdCell(m.sourceLicense());
        if (srcLic.equals("—") || srcLic.equalsIgnoreCase("UNKNOWN") || srcLic.equalsIgnoreCase(modLic)) {
            return "`" + modLic + "`";
        }
        return "`" + modLic + "`<br><sub>Source: `" + srcLic + "`</sub>";
    }

    private static List<String> buildSourceLinks(ModuleMeta m) {
        List<String> links = new ArrayList<>();
        if (!m.doi().isBlank()) {
            String cleanDoi = m.doi().replaceFirst("^https?://(?:dx\\.)?doi\\.org/", "");
            links.add("[DOI](https://doi.org/" + cleanDoi + ")");
        }
        if (!m.url().isBlank()) {
            links.add("[Source](" + m.url().replace(")", "%29") + ")");
        }
        return links;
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
