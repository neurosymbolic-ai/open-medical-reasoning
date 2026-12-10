<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; may contain symbolization errors or omissions. Not medical, legal, financial, or professional advice — verify against the authoritative primary source with a qualified professional. | SPDX-FileCopyrightText: YPipe KnowledgeModules Contributors and Attributed Source Authors | SPDX-License-Identifier: CC-BY-4.0 | License Details: ./LICENSE, ./NOTICE, ./LICENSES/CC-BY-4.0.txt -->

# Open Medical Reasoning — YPipe Deterministic Neuro-Symbolic AI KnowledgeModules

Declarative, machine-verifiable **deterministic neuro-symbolic AI** clinical KnowledgeModules (`.knowledgemodule.ypipe`, `.rules.ypipe`, `.triples.ypipe`) built for **[YPipe — The Sovereign Deterministic Neuro-Symbolic AI Platform](https://ypipe.com)**.

> [!IMPORTANT]
> **Local Execution Requirement:** The **[YPipe AI](https://ypipe.com)** deterministic neuro-symbolic AI application must be installed locally to load, verify, and execute these medical studies and clinical guideline KnowledgeModules.

Executed locally by the **YPipe Deterministic Neuro-Symbolic Manifold Engine**, each KnowledgeModule pairs on-premise **0.8B–32B** language models with deterministic symbolic rules, half-open clinical parameter ranges, exact scoring formulas, hierarchical area classifications, medical taxonomies, and RDF/SKOS ontology triples — designed for zero-egress **GDPR** and **EU AI Act** environments.

### Motivation
We believe that publishing structured, machine-verifiable **symbolized medical knowledge** derived from clinical studies and guidelines can meaningfully advance medical research — turning static prose into inspectable rules, formulas, and ontologies that researchers can test, compare, and build upon. We believe **open source** is the right solution here: medical knowledge representations must be transparent, auditable, community-reviewable, and freely reproducible rather than locked inside opaque proprietary black boxes.

### Why Local Neuro-Symbolic Execution for Clinical Guidelines?
- **No Hallucinated Thresholds or Dosing Ranges:** Clinical scores, lab cutoffs, and half-open parameter intervals are evaluated deterministically by symbolic rules rather than probabilistic token sampling (see [Frey, arXiv:2612.11826](https://arxiv.org/abs/2612.11826) on sub-1B CPU SLMs paired with symbolic verification).
- **100% Local & Sovereign (Zero Patient Data Egress):** Runs offline on local CPU/NPU hardware inside **[YPipe AI](https://ypipe.com)** so sensitive clinical inputs never leave the device or hospital network.
- **Auditable Evidence Traces:** Every rule carries priority tiers, provenance metadata, and verbatim source evidence quotes linked to the primary publication (`PMID`/`DOI`).

### Quickstart: Execute a Medical Study Locally in YPipe AI
1. **Install YPipe AI locally:** Download and install the local **[YPipe AI](https://ypipe.com)** deterministic neuro-symbolic AI application for your OS (macOS, Windows, or Linux).
2. **Open any study with 1 click:** Open a module and click the **Open with YPipe** link — the study opens automatically in your local YPipe AI app.
3. **Run & Verify:** Execute the study locally on your CPU/NPU (`0.8B–32B` model) with deterministic symbolic rule verification and full provenance traces.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> Every KnowledgeModule in this repository is an automated and/or editor-assisted neuro-symbolic symbolization of published guidelines, studies, regulations, policies, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on these modules for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified professional. Use is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

<!-- MODULES-TABLE:START -->
## Modules (1)

| Study | Areas & Keywords | License | Links |
| --- | --- | --- | --- |
| **[Hyperparathyroidism: Diagnosis and Surgical Treatment (Wang & Yu, 2026)](hyperparathyroidism-diagnosis-surgical-treatment-wang-2026-7bac5e07c4/README.md)**<br>[`hyperparathyroidism-diagnosis-surgical-treatment-wang-2026-7bac5e07c4`](hyperparathyroidism-diagnosis-surgical-treatment-wang-2026-7bac5e07c4/) | `endocrinology/hyperparathyroidism`, `surgery/endocrine-surgery`, `nephrology/mineral-metabolism`<details><summary>12 keywords</summary><code>hyperparathyroidism</code>, <code>primary hyperparathyroidism</code>, <code>normocalcemic primary hyperparathyroidism</code>, <code>secondary hyperparathyroidism</code>, <code>tertiary hyperparathyroidism</code>, <code>parathyroidectomy</code>, <code>minimally invasive parathyroidectomy</code>, <code>bilateral neck exploration</code>, <code>intraoperative PTH monitoring</code>, <code>fluorocholine PET/CT</code>, <code>hungry bone syndrome</code>, <code>familial hypocalciuric hypercalcemia</code></details> | `CC-BY-4.0` | [Overview](hyperparathyroidism-diagnosis-surgical-treatment-wang-2026-7bac5e07c4/README.md) · [Details](hyperparathyroidism-diagnosis-surgical-treatment-wang-2026-7bac5e07c4/structureddetails.md) · [NOTICE](hyperparathyroidism-diagnosis-surgical-treatment-wang-2026-7bac5e07c4/NOTICE)<br>[DOI](https://doi.org/10.3389/fendo.2026.1809252) · [Source](https://pmc.ncbi.nlm.nih.gov/articles/PMC13350269/) |
<!-- MODULES-TABLE:END -->

## Repository Directory Structure

Each top-level `<slug>/` directory is a **self-contained, independently deployable KnowledgeModule** discovered directly by directory layout:

- `<slug>/<slug>.knowledgemodule.ypipe` — Primary manifest (`areas`, `keywords`, `diagnoses`, `parameters`, `outputs`, `sub_intents`, deterministic `formula` expressions, `applicability`, `governance`, `citation`, and `suggestions`).
- `<slug>/<slug>.rules.ypipe` — Deterministic symbolic decision rules with priority tiers and verbatim source evidence quotes.
- `<slug>/<slug>.triples.ypipe` — Deduplicated RDF/SKOS ontology entities, external terminology codes, domain `taxonomies`, and `CoreRelation`-grounded relational triples.
- `<slug>/<slug>.provenance.ypipe` — Machine-readable citation, licensing, and acquisition source provenance.
- `<slug>/README.md` — Human-readable documentation, ready-to-run prompts, parameter/rule tables, and risk disclaimers.
- `<slug>/structureddetails.md` — Structured human-readable index tables covering identifiers (PMID/DOI), classification areas, keywords, target diagnoses/conditions, thresholds, and direct links to `./<slug>.rules.ypipe`.
- `<slug>/LICENSE` & `<slug>/NOTICE` — Full verbatim module license text, copyright notice, attribution, modifications statement, and risk disclaimer.

## REUSE-Compliant Multi-License & Standalone Module Governance

This repository follows a **REUSE 3.x compliant umbrella + standalone per-module SPDX multi-license layout** (see [`LICENSE`](./LICENSE), [`NOTICE`](./NOTICE), and [`LICENSES/`](./LICENSES/)):

- Supported module licenses include `CC-BY-4.0`, `CC-BY-SA-4.0`, `CC0-1.0`, `Apache-2.0`, `MIT`, `BSD-3-Clause`, `OGL-UK-3.0`, `LicenseRef-Public-Domain-Statute`, custom `LicenseRef-*` grants, and any other license declared in `<slug>/LICENSE`.
- Every `<slug>/` folder can be copied, cited, or loaded into **[YPipe](https://ypipe.com)** standalone without external dependencies.
- Full SPDX and `LicenseRef-*` license texts are maintained in [`LICENSES/`](./LICENSES/).
- Original full-text PDFs, figures, personal author contact details, and private verification test suites (`<slug>.tests.ypipe`) are stored strictly in the isolated private sources repository and **never** placed in this public repository.

## Author Corrections & Takedown Requests

If you are an author, society, or rights holder and would like to review, correct, update attribution, attach a custom license grant, or request removal of a KnowledgeModule, please open an issue or contact the repository maintainer.
