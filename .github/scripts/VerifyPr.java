///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 21+
//DEPS com.fasterxml.jackson.core:jackson-databind:2.18.2
//DEPS com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.18.2
//DEPS com.networknt:json-schema-validator:1.5.4

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Pure-Java JBang PR Verification Gate for YPipe KnowledgeModules Repository (ypipe.com/v2).
 * Validates:
 *   1. Path Confinement (single <slug>/** plus LICENSES/** or licenses/**; no root catalog/NOTICE/README edits).
 *   2. Privacy & Copyright Hygiene (zero email addresses, .pdf, .jsonl, private .tests.ypipe/.tests.json, or private metadata files).
 *   3. SPDX Licensing & Commercial Redistribution Eligibility (ShareAlike preservation, blocks UNKNOWN/-NC/-ND).
 *   4. JSON Schema Draft 2020-12 validation (<slug>.knowledgemodule.ypipe, <slug>.rules.ypipe) + ypipe.com/v2 facet checks.
 */
public class VerifyPr {

    private static final ObjectMapper YAML = new YAMLMapper();
    private static final JsonSchemaFactory SCHEMA_FACTORY =
            JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012);

    private static final Pattern EMAIL_RE =
            Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    private static final Set<String> FORBIDDEN_FILENAMES = Set.of(
            "extracted-text.txt",
            "digitized-metadata.ypipe",
            "digitized-metadata.yaml",
            "license-and-sources.yaml",
            "source-metadata.json",
            "training-manifest.ypipe",
            "training-manifest.yaml");
    private static final Set<String> ROOT_RESERVED = Set.of(
            "catalog.jsonld", "NOTICE", "README.md", "LICENSE");
    private static final Set<String> ALLOWED_COMMERCIAL_STANDARD_SPDX = Set.of(
            "CC-BY-4.0",
            "CC-BY-SA-4.0",
            "CC0-1.0",
            "CC-PDDC",
            "APACHE-2.0",
            "MIT",
            "MIT-0",
            "0BSD",
            "BSD-2-CLAUSE",
            "BSD-3-CLAUSE",
            "ISC",
            "UNLICENSE",
            "ZLIB",
            "BSL-1.0",
            "MPL-2.0",
            "EPL-2.0",
            "EUPL-1.2",
            "LGPL-3.0-ONLY",
            "LGPL-3.0-OR-LATER",
            "OGL-UK-3.0",
            "DL-DE-BY-2-0",
            "ETALAB-2.0",
            "ODC-BY-1.0",
            "ODBL-1.0",
            "PDDL-1.0",
            "CDLA-PERMISSIVE-1.0",
            "CDLA-PERMISSIVE-2.0",
            "CDLA-SHARING-1.0",
            "PUBLIC-DOMAIN-STATUTE");

    public static void main(String[] args) throws Exception {
        Path repoRoot = Path.of("").toAbsolutePath().normalize();
        Path schemasDir = repoRoot.resolve(".github/schemas");
        String baseRef = System.getenv("GITHUB_BASE_REF");
        if (baseRef == null || baseRef.isBlank()) {
            baseRef = "main";
        }

        List<String> touched = getChangedFiles(repoRoot, baseRef);
        if (touched.isEmpty()) {
            System.out.println("No changed files detected relative to origin/" + baseRef);
            return;
        }

        List<String> errors = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        Set<String> slugs = new LinkedHashSet<>();

        boolean isRootDocsOnlyPr = touched.stream().allMatch(VerifyPr::isAllowedRootDocsPath);
        if (isRootDocsOnlyPr) {
            verifyRootDocsPr(repoRoot, touched, errors);
        } else {
            for (String relPath : touched) {
                Path p = Path.of(relPath);
                String first = p.getName(0).toString();
                if (p.getNameCount() == 1 && ROOT_RESERVED.contains(first)) {
                    errors.add("Root index file '" + relPath
                            + "' must NOT be modified in module PRs (rebuilt automatically on main post-merge).");
                    continue;
                }
                if (".github".equals(first)) {
                    errors.add("Module PR must not modify workflow/schema files: " + relPath);
                    continue;
                }
                if ("LICENSES".equals(first) || "licenses".equals(first)) {
                    continue;
                }
                slugs.add(first);
            }

            if (slugs.isEmpty()) {
                errors.add("PR did not include any <slug>/ module directory.");
            } else if (slugs.size() > 1) {
                errors.add("Each PR must contain exactly ONE KnowledgeModule slug, found: " + slugs);
            } else {
                String slug = slugs.iterator().next();
                if (!slug.matches("^[a-z0-9][a-z0-9-]*$")) {
                    errors.add("Invalid module slug '" + slug + "' (must match ^[a-z0-9][a-z0-9-]*$).");
                } else {
                    verifyModule(repoRoot, schemasDir, slug, errors, warnings);
                }
            }
        }

        StringBuilder summary = new StringBuilder();
        summary.append("## YPipe KnowledgeModule PR Verification Gate (Java · ypipe.com/v2)\n\n");
        if (isRootDocsOnlyPr) {
            summary.append("- **PR Type:** `Root Repository Docs & Assets Update`\n");
        } else if (!slugs.isEmpty()) {
            summary.append("- **Module Slug(s):** `").append(String.join(", ", slugs)).append("`\n");
        }
        summary.append("- **Files Inspected:** `").append(touched.size()).append("`\n");
        if (!warnings.isEmpty()) {
            summary.append("\n### Warnings\n");
            for (String w : warnings) {
                summary.append("- ⚠️ ").append(w).append("\n");
            }
        }
        if (!errors.isEmpty()) {
            summary.append("\n### ❌ Failed (").append(errors.size()).append(" blocking issue(s))\n");
            for (String e : errors) {
                summary.append("- ❌ ").append(e).append("\n");
            }
        } else {
            summary.append("\n### ✅ Passed All Repository Gates (License, Privacy, Path Confinement & ypipe.com/v2 Schemas)\n");
        }

        String reportMd = summary.toString();
        System.out.print(reportMd);

        String stepSummary = System.getenv("GITHUB_STEP_SUMMARY");
        if (stepSummary != null && !stepSummary.isBlank()) {
            Files.writeString(
                    Path.of(stepSummary),
                    reportMd,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        }

        if (!errors.isEmpty()) {
            System.exit(1);
        }
    }

    private static final Set<String> ROOT_DOCS_ALLOWED_EXTENSIONS = Set.of(
            ".md", ".txt", ".cff");

    private static boolean isAllowedRootDocsPath(String relPath) {
        if (relPath == null || relPath.isBlank()) {
            return false;
        }
        String normalized = relPath.replace('\\', '/');
        if (normalized.startsWith("assets/")) {
            return true;
        }
        // Top-level repository documentation/metadata files (e.g. README.md, AGENTS.md, CONTRIBUTING.md, llms.txt, CITATION.cff)
        // Explicitly excludes auto-generated/legal umbrella files (catalog.jsonld, NOTICE, LICENSE) and .github/
        if (!normalized.contains("/")) {
            if ("catalog.jsonld".equals(normalized) || "NOTICE".equals(normalized) || "LICENSE".equals(normalized)) {
                return false;
            }
            String lower = normalized.toLowerCase(Locale.ROOT);
            return ROOT_DOCS_ALLOWED_EXTENSIONS.stream().anyMatch(lower::endsWith);
        }
        return false;
    }

    private static void verifyRootDocsPr(Path repoRoot, List<String> touched, List<String> errors) throws IOException {
        Set<String> allowedAssetExts = Set.of(".gif", ".png", ".jpg", ".jpeg", ".webp", ".svg");
        long maxAssetBytes = 10L * 1024L * 1024L;
        for (String relPath : touched) {
            String normalized = relPath.replace('\\', '/');
            Path full = repoRoot.resolve(normalized);
            if ("README.md".equals(normalized)) {
                if (!Files.isRegularFile(full)) {
                    errors.add("Root README.md must not be deleted.");
                    continue;
                }
                String content = Files.readString(full, StandardCharsets.UTF_8);
                int startIdx = content.indexOf("<!-- MODULES-TABLE:START -->");
                int endIdx = startIdx >= 0 ? content.indexOf("<!-- MODULES-TABLE:END -->", startIdx) : -1;
                if (startIdx < 0 || endIdx < 0) {
                    errors.add("Root README.md must preserve both <!-- MODULES-TABLE:START --> and <!-- MODULES-TABLE:END --> markers.");
                }
            } else if (normalized.startsWith("assets/")) {
                if (!Files.isRegularFile(full)) {
                    continue;
                }
                String lower = normalized.toLowerCase(Locale.ROOT);
                boolean extOk = allowedAssetExts.stream().anyMatch(lower::endsWith);
                if (!extOk) {
                    errors.add("Disallowed asset file type under assets/: " + normalized
                            + " (allowed: " + allowedAssetExts + ")");
                }
                long size = Files.size(full);
                if (size > maxAssetBytes) {
                    errors.add("Asset file exceeds 10 MB GitHub limit: " + normalized + " (" + size + " bytes)");
                }
            }
        }
    }

    private static void verifyModule(
            Path repoRoot,
            Path schemasDir,
            String slug,
            List<String> errors,
            List<String> warnings) throws IOException {
        Path packDir = repoRoot.resolve(slug);
        if (!Files.isDirectory(packDir)) {
            errors.add("Module directory '" + slug + "/' does not exist.");
            return;
        }

        Path manifestPath = packDir.resolve(slug + ".knowledgemodule.ypipe");
        Path triplesPath = packDir.resolve(slug + ".triples.ypipe");
        Path rulesPath = packDir.resolve(slug + ".rules.ypipe");
        Path provPath = packDir.resolve(slug + ".provenance.ypipe");
        Path licPath = packDir.resolve("LICENSE");
        Path noticePath = packDir.resolve("NOTICE");
        Path readmePath = packDir.resolve("README.md");
        Path detailsPath = packDir.resolve("structureddetails.md");

        for (Path req : List.of(manifestPath, rulesPath, provPath, licPath, noticePath, readmePath, detailsPath)) {
            if (!Files.isRegularFile(req)) {
                errors.add("Missing required module file: " + repoRoot.relativize(req));
            }
        }
        if (!errors.isEmpty()) {
            return;
        }

        // 1. Privacy & forbidden artifact scan
        try (Stream<Path> walk = Files.walk(packDir)) {
            for (Path p : walk.filter(Files::isRegularFile).toList()) {
                String name = p.getFileName().toString();
                String lower = name.toLowerCase(Locale.ROOT);
                String rel = repoRoot.relativize(p).toString().replace('\\', '/');
                if (FORBIDDEN_FILENAMES.contains(name)
                        || lower.endsWith(".pdf")
                        || lower.endsWith(".jsonl")
                        || lower.endsWith(".tests.ypipe")
                        || lower.endsWith(".tests.json")) {
                    errors.add("Forbidden private/copyrighted artifact in public PR: " + rel);
                    continue;
                }
                try {
                    String text = Files.readString(p, StandardCharsets.UTF_8);
                    Matcher m = EMAIL_RE.matcher(text);
                    if (m.find()) {
                        errors.add("Privacy violation: email address '" + m.group() + "' found in " + rel);
                    }
                } catch (IOException e) {
                    errors.add("Unexpected binary/unreadable file in public KnowledgeModule: " + rel);
                }
            }
        }

        // 2. License & Commercial Redistribution Gate
        JsonNode prov = YAML.readTree(Files.readString(provPath, StandardCharsets.UTF_8));
        if (!"ypipe.com/v2".equals(prov.path("apiVersion").asText(""))) {
            errors.add(slug + ".provenance.ypipe: apiVersion must be 'ypipe.com/v2'.");
        }
        if (!"KnowledgeModuleProvenance".equals(prov.path("kind").asText(""))) {
            errors.add(slug + ".provenance.ypipe: kind must be 'KnowledgeModuleProvenance'.");
        }
        JsonNode lic = prov.path("licensing");
        String sourceLicense = nonBlank(lic.path("sourceLicense").asText(""), lic.path("license").asText("UNKNOWN"));
        String moduleLicense = nonBlank(lic.path("moduleLicense").asText(""), sourceLicense);
        boolean publicAllowed = lic.path("publicPublishAllowed").asBoolean(false);
        boolean commercialAllowed = lic.path("commercialUseAllowed").asBoolean(false);

        if (!publicAllowed) {
            String reason = lic.path("publishRestrictionReason").asText("publicPublishAllowed is not true");
            errors.add("License gate blocked '" + slug + "': sourceLicense='" + sourceLicense
                    + "', moduleLicense='" + moduleLicense + "' -> " + reason);
        }
        if (!commercialAllowed) {
            errors.add("License gate blocked '" + slug + "': commercialUseAllowed="
                    + lic.path("commercialUseAllowed") + " (must be true for public repository).");
        }

        String upperSrc = sourceLicense.toUpperCase(Locale.ROOT);
        boolean isCustom = moduleLicense.regionMatches(true, 0, "LicenseRef-", 0, "LicenseRef-".length());
        if (("UNKNOWN".equals(upperSrc) || "ALL-RIGHTS-RESERVED".equals(upperSrc)
                || upperSrc.contains("-NC") || upperSrc.contains("-ND")) && !isCustom) {
            errors.add("Restricted/unverified upstream license '" + sourceLicense
                    + "' without a commercial LicenseRef-* grant.");
        }
        if (upperSrc.startsWith("CC-BY-SA") && !"CC-BY-SA-4.0".equalsIgnoreCase(moduleLicense)) {
            errors.add("ShareAlike violation: sourceLicense is '" + sourceLicense
                    + "' so moduleLicense must be 'CC-BY-SA-4.0' (got '" + moduleLicense + "').");
        }

        if (isCustom) {
            String safeCustom = moduleLicense.replaceAll("[^A-Za-z0-9._-]", "-") + ".txt";
            Path reuseFile = repoRoot.resolve("LICENSES").resolve(safeCustom);
            Path regFile = repoRoot.resolve("licenses").resolve(safeCustom);
            Path customFile = packDir.resolve("LICENSE-CUSTOM.txt");
            if (!Files.isRegularFile(reuseFile) && !Files.isRegularFile(regFile) && !Files.isRegularFile(customFile)) {
                errors.add("Custom license '" + moduleLicense + "' requires LICENSES/" + safeCustom
                        + ", licenses/" + safeCustom + ", or " + slug + "/LICENSE-CUSTOM.txt.");
            }
        } else {
            String upperMod = moduleLicense.toUpperCase(Locale.ROOT);
            if (!ALLOWED_COMMERCIAL_STANDARD_SPDX.contains(upperMod)
                    && !(upperMod.startsWith("CC-BY-") && !upperMod.contains("-NC") && !upperMod.contains("-ND"))) {
                errors.add("Unrecognized SPDX output license '" + moduleLicense + "'.");
            }
            String safeSpdx = moduleLicense.replaceAll("[^A-Za-z0-9._-]", "-") + ".txt";
            if (!Files.isRegularFile(repoRoot.resolve("LICENSES").resolve(safeSpdx))
                    && (!Files.isRegularFile(licPath) || Files.size(licPath) == 0)) {
                errors.add("Missing standard SPDX license file: LICENSES/" + safeSpdx + " (and empty " + slug + "/LICENSE).");
            }
        }

        checkSpdxHeader(repoRoot, manifestPath, moduleLicense, errors);
        checkSpdxHeader(repoRoot, rulesPath, moduleLicense, errors);
        checkSpdxHeader(repoRoot, provPath, moduleLicense, errors);
        if (Files.isRegularFile(triplesPath) && !Files.readString(triplesPath, StandardCharsets.UTF_8).isBlank()) {
            checkSpdxHeader(repoRoot, triplesPath, moduleLicense, errors);
            JsonNode triplesDoc = YAML.readTree(Files.readString(triplesPath, StandardCharsets.UTF_8));
            if (!"ypipe.com/v2".equals(triplesDoc.path("apiVersion").asText(""))) {
                errors.add(slug + ".triples.ypipe: apiVersion must be 'ypipe.com/v2'.");
            }
            if (!"KnowledgeModuleTriples".equals(triplesDoc.path("kind").asText(""))) {
                errors.add(slug + ".triples.ypipe: kind must be 'KnowledgeModuleTriples'.");
            }
        }

        String licText = Files.readString(licPath, StandardCharsets.UTF_8);
        if (licText.isBlank()) {
            errors.add(slug + "/LICENSE must contain the verbatim license text.");
        }
        String noticeText = Files.readString(noticePath, StandardCharsets.UTF_8);
        if (!noticeText.contains("SPDX-License-Identifier: " + moduleLicense)
                && !licText.contains("SPDX-License-Identifier: " + moduleLicense)) {
            errors.add(slug + "/NOTICE does not declare 'SPDX-License-Identifier: " + moduleLicense + "'.");
        }

        // 3. JSON Schema Draft 2020-12 Validation (ypipe.com/v2)
        JsonNode manifestDoc = YAML.readTree(Files.readString(manifestPath, StandardCharsets.UTF_8));
        JsonNode rulesDoc = YAML.readTree(Files.readString(rulesPath, StandardCharsets.UTF_8));

        validateAgainstSchema(schemasDir.resolve("knowledgemodule.schema.json"), manifestDoc, slug + ".knowledgemodule.ypipe", errors);
        validateAgainstSchema(schemasDir.resolve("rules.schema.json"), rulesDoc, slug + ".rules.ypipe", errors);

        String metaName = manifestDoc.path("metadata").path("name").asText("");
        if (!slug.equals(metaName)) {
            errors.add("Manifest metadata.name ('" + metaName + "') must match directory slug ('" + slug + "').");
        }
    }

    private static void validateAgainstSchema(Path schemaFile, JsonNode doc, String label, List<String> errors)
            throws IOException {
        if (!Files.isRegularFile(schemaFile)) {
            errors.add("Missing schema file: " + schemaFile.getFileName());
            return;
        }
        JsonSchema schema = SCHEMA_FACTORY.getSchema(Files.readString(schemaFile, StandardCharsets.UTF_8));
        Set<ValidationMessage> msgs = schema.validate(doc);
        for (ValidationMessage vm : msgs) {
            errors.add("Schema error in " + label + ": " + vm.getMessage());
        }
    }

    private static void checkSpdxHeader(Path repoRoot, Path file, String expectedSpdx, List<String> errors)
            throws IOException {
        String expected = "# SPDX-License-Identifier: " + expectedSpdx;
        boolean found = Files.readAllLines(file, StandardCharsets.UTF_8).stream()
                .limit(15)
                .map(String::trim)
                .anyMatch(expected::equals);
        if (!found) {
            errors.add(repoRoot.relativize(file) + ": missing expected header '" + expected + "'");
        }
    }

    private static List<String> getChangedFiles(Path repoRoot, String baseRef) throws Exception {
        Process p = new ProcessBuilder("git", "diff", "--name-only", "origin/" + baseRef + "...HEAD")
                .directory(repoRoot.toFile())
                .redirectErrorStream(true)
                .start();
        int code = p.waitFor();
        String out = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        if (code != 0) {
            throw new IllegalStateException("git diff failed: " + out);
        }
        List<String> files = new ArrayList<>();
        for (String line : out.split("\r?\n")) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                files.add(trimmed);
            }
        }
        return files;
    }

    private static String nonBlank(String candidate, String fallback) {
        return (candidate != null && !candidate.isBlank()) ? candidate.trim() : fallback;
    }
}
