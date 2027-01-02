<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: f19047a3-a9fd-3b29-a63d-b2439e95b2cc | SPDX-FileCopyrightText: 2025 Junting Yang, Yunxiao Wu, Jinxin Guo et al.. Development and validation of identification algorithms for five autoimmune diseases using electronic health records: a retrospective cohort study in China. Frontiers in Immunology (2025). DOI: 10.3389/fimmu.2025.1541203. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Junting Yang, Yunxiao Wu, Jinxin Guo et al.. Development and validation of identification algorithms for five autoimmune diseases using electronic health records: a retrospective cohort study in China. Frontiers in Immunology (2025). DOI: 10.3389/fimmu.2025.1541203. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.provenance.ypipe -->

# Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China) — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China) locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.knowledgemodule.ypipe) [![Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China) — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384/) [![Download YPipe Free for macOS, Windows, and Linux](https://img.shields.io/badge/Download_YPipe-macOS_%C2%B7_Win_%C2%B7_Linux-C7123A?style=for-the-badge&logo=download&logoColor=white)](https://ypipe.com/download)

This repository directory contains the machine-verifiable **neuro-symbolic AI** symbolization of **Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China)** (_Frontiers in Immunology_, 2025, PMID: [40276516](https://pubmed.ncbi.nlm.nih.gov/40276516/), DOI: [10.3389/fimmu.2025.1541203](https://doi.org/10.3389/fimmu.2025.1541203)), packaged as an executable KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models with deterministic symbolic rules, half-open parameter ranges, algebraic formulas, and RDF/SKOS ontology triples so domain thresholds execute with zero arithmetic or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published literature, guidelines, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain symbolization errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on this module for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified, licensed professional. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

**KnowledgeModuleID:** `f19047a3-a9fd-3b29-a63d-b2439e95b2cc` · **Slug:** `ehr-autoimmune-disease-identification-algorithms-china-2c0734b384` · **Domain:** `medical/rheumatologic/autoimmune_disease` · **Document Type:** `research_article` · **PMID:** [40276516](https://pubmed.ncbi.nlm.nih.gov/40276516/) · **DOI:** [10.3389/fimmu.2025.1541203](https://doi.org/10.3389/fimmu.2025.1541203) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `auto_reviewed` · **Extracted:** `2027-01-02T04:45:55.628895746Z` (v2.0.0)

- **Domains:** `medical/rheumatologic/autoimmune_disease` · `medical/pathology/immunology/autoimmune_disease` · `medical/clinical_informatics/computable_phenotype` · `medical/public_health/epidemiology/real_world_evidence`
- **Domain Classifications:** **schemaOrg:** `https://schema.org/Rheumatologic`, `https://schema.org/Pathology`, `https://schema.org/PublicHealth`, `https://schema.org/Musculoskeletal` · **mesh:** `http://id.nlm.nih.gov/mesh/D000465`, `http://id.nlm.nih.gov/mesh/D057286`, `http://id.nlm.nih.gov/mesh/D001327`
- **Keywords:** `computable phenotype` · `ICD-10 code` · `electronic health records` · `positive predictive value` · `sensitivity` · `autoimmune disease` · `Hashimoto's thyroiditis` · `inflammatory bowel disease` · `primary immune thrombocytopenia` · `rheumatoid arthritis` · `type 1 diabetes` · `YRHIP` · `chart review adjudication` · `misclassification bias`

> Validated EHR algorithms for 5 autoimmune diseases: ICD-10 codes plus Chinese terms, chart review, PPV >= 70% threshold, sensitivity and PPV per disease.

Retrospective cohort study validating rule-based computable phenotypes for five autoimmune diseases (Hashimoto's thyroiditis, inflammatory bowel disease, primary immune thrombocytopenia, rheumatoid arthritis, type 1 diabetes) in the Yinzhou Regional Health Information Platform (2010-2021). Candidate cases are ascertained from ICD-10 codes (E06.3, K50, K51, D69.3, D69.4, M05.x, E10) and Chinese diagnostic terminology across outpatient, emergency, admission, discharge and inpatient records, then adjudicated by chart review on electronic case report forms against guideline 'Level 1 of certainty' criteria. Each algorithm is screened at a positive predictive value threshold of >= 70% and then optimized for maximal sensitivity, with multi-record requirements (2 or 3 or more records) and multi-source synthesis applied where single-source algorithms were too insensitive.

## Run & Reproduce Locally

This neuro-symbolic AI study and its underlying knowledge module are indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China) on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384/)** to inspect the hosted study overview, neuro-symbolic reasoning trace, and benchmark reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China) locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending data to external cloud APIs.
- **Download YPipe (Free Community Edition):** Install **[YPipe for macOS, Windows, or Linux](https://ypipe.com/download)** to evaluate inputs 100% locally.
- **Connect Claude, ChatGPT, Cursor & AI Agents (MCP):** Inspect `knowledgemodule: "ehr-autoimmune-disease-identification-algorithms-china-2c0734b384"` via **[YPipe MCP Server (`https://ypipe.com/mcp`)](https://ypipe.com/mcp/)** (`ypipe_inspect_module`), and upgrade your `"ypipe"` MCP URL in-place to `http://127.0.0.1:12000/mcp` once YPipe is running locally for full deterministic `ypipe_evaluate` execution.

### Verification Summary

- **Verification Gate:** **VERIFIED** (`47/47` simulation tests passed · `1680` ontology triples · `114` symbolic rules)

## Neuro-Symbolic AI Execution in YPipe

This retrospective cohort study in the Yinzhou Regional Health Information Platform (2010-2021) built and validated rule-based computable phenotypes for Hashimoto's thyroiditis, IBD, primary immune thrombocytopenia, rheumatoid arthritis and type 1 diabetes from ICD-10 codes and Chinese diagnostic terminology across outpatient, emergency, admission, discharge and inpatient records. Candidate cases were adjudicated by two-plus clinical physicians on eCRFs against guideline Level 1 certainty criteria, and every algorithm was screened at PPV >= 70% before maximizing sensitivity, yielding PPV 98.28% for Hashimoto's thyroiditis, 76.92% for rheumatoid arthritis, 74.00% for type 1 diabetes, 70.15% for IBD and 70.00% for primary immune thrombocytopenia. Deterministic execution requires cohort gating (permanent-resident registration, complete identifiers, one-year washout, hospital-based incident cases), record-channel synthesis, and multi-record thresholds of 2 or 3 or more qualifying records.

Unlike prompt-only RAG pipelines that approximate numeric cutoffs and multi-condition exclusions with token probabilities, **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Neural Perception (`800M–32B` Local Models):** Extracts structured parameter values and canonical entity synonyms from unstructured notes, documents, or conversation turns.
2. **Deterministic Symbolic Reasoning (`YPipe Manifold Engine`):** Evaluates deterministic formulas, half-open `[min, max)` parameter ranges, RDF/SKOS class hierarchies (`.triples.ypipe`), and prioritized `CoreRule` logic (`.rules.ypipe`) with verbatim `[module/ruleId]` evidence provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Runs locally or on-premise inside **YAgent** conversational agents and **SmartPipes** visual workflows with full **GDPR** and **EU AI Act** data sovereignty — zero sensitive data leaves your infrastructure.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - uri: "./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384/ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.knowledgemodule.ypipe"
      version: "latest"
```

Download **[YPipe Free (macOS, Windows, Linux)](https://ypipe.com/download)** or connect your AI assistant via the **[YPipe MCP Server](https://ypipe.com/mcp/)** (`https://ypipe.com/mcp` → local `http://127.0.0.1:12000/mcp`).

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.knowledgemodule.ypipe` loaded to test deterministic rule firing and verbatim source citations:

### 1. Ascertain Candidate Autoimmune Case

```text
Evaluate patient with autoimmune disease hashimotos thyroiditis, icd10 code E06.3, diagnostic term present present, diagnostic record channel discharge, resident registration status registered permanent resident, personal identifier complete present, hospitalization status admitted at initial diagnosis, no prior case flag, washout period years 1 years, definitive certainty grade level 1 certainty, adjudication consensus unanimous yes.
```

### 2. Adjudicate Case Certainty

```text
Evaluate patient with autoimmune disease hashimotos thyroiditis, icd10 code E06.3, diagnostic term present present, diagnostic record channel discharge, valid case count 116 cases, confirmed case count 114 cases, true case count 117 cases, algorithm sensitivity percent 97.44 percent, algorithm ppv percent 98.28 percent, ppv threshold percent 70 percent, definitive certainty grade level 1 certainty, adjudication consensus unanimous yes, resident registration status registered permanent resident, personal identifier complete present, hospitalization status admitted at initial diagnosis, washout period years 1 years, no prior case flag.
```

### 3. Evaluate Algorithm Performance

```text
Evaluate patient with autoimmune disease inflammatory bowel disease, icd10 code K51, diagnostic term present present, diagnostic channel breadth three or more channels, diagnostic record channel outpatient, diagnostic record count 3 records, algorithm sensitivity percent 79.66 percent, algorithm ppv percent 70.15 percent, ppv threshold percent 70 percent, valid case count 67 cases, confirmed case count 47 cases, true case count 59 cases, resident registration status registered permanent resident, residence duration months 84 months, personal identifier complete present, washout period years 1 years, hospitalization status admitted at initial diagnosis, no prior case flag, definitive certainty grade level 1 certainty, adjudication consensus unanimous yes, observation window months 138 months.
```

### 4. Optimize Identification Algorithm

```text
Evaluate patient with autoimmune disease hashimotos thyroiditis, diagnostic record channel discharge, diagnostic term present present, valid case count 116 cases, confirmed case count 114 cases, true case count 117 cases, algorithm sensitivity percent 97.44 percent, algorithm ppv percent 98.28 percent, ppv threshold percent 70 percent, resident registration status registered permanent resident, personal identifier complete present, washout period years 1 years, hospitalization status admitted at initial diagnosis, no prior case flag, definitive certainty grade level 1 certainty, adjudication consensus unanimous yes.
```

## Diagnoses & Clinical Classifications

| Condition / Classification | Role | Criteria & Threshold Summary | Key Parameters | Verified Codes |
| --- | --- | --- | --- | --- |
| **Hashimoto's thyroiditis** (`hashimotos_thyroiditis`) | `primary` | One of the five index autoimmune diseases; identified in the abstract by combining ICD-10 code E06.3 and Chinese medical terminology from outpatient, inpatient, and discharge records, with the final algorithm reported as the most accurate. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel`, `algorithm_ppv_percent`, `definitive_certainty_grade`, `imaging_finding_available`, `algorithm_sensitivity_percent` | `E06.3`, `mesh:D011659`, `mesh:D006801`, `mesh:D013967`, `sctid:66944004`, `wd:Q187842` |
| **Inflammatory bowel disease** (`inflammatory_bowel_disease`) | `primary` | One of the five index autoimmune diseases; the abstract reports that its algorithm required synthesis of multiple data sources to reach acceptable performance. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel`, `diagnostic_record_count`, `diagnostic_channel_breadth`, `algorithm_sensitivity_percent`, `algorithm_ppv_percent`, `definitive_certainty_grade` | `K50`, `K51`, `mesh:D001327`, `mesh:D000922`, `mesh:D015212`, `sctid:24526004`, `wd:Q917447` |
| **Primary immune thrombocytopenia** (`primary_immune_thrombocytopenia`) | `primary` | One of the five index autoimmune diseases; the abstract reports that its algorithm required synthesis of multiple data sources to reach acceptable performance. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel`, `diagnostic_record_count`, `diagnostic_channel_breadth`, `algorithm_sensitivity_percent`, `algorithm_ppv_percent`, `definitive_certainty_grade` | `D69.3`, `D69.4`, `mesh:D016553`, `wd:Q638729` |
| **Rheumatoid arthritis** (`rheumatoid_arthritis`) | `primary` | One of the five index autoimmune diseases; the abstract reports the final algorithm as the second most accurate after Hashimoto's thyroiditis. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel`, `confirmatory_data_available`, `imaging_finding_available`, `algorithm_sensitivity_percent`, `algorithm_ppv_percent`, `definitive_certainty_grade` | `M05.3`, `M05.6`, `M05.8`, `M05.9`, `mesh:D001172`, `M05.4`, `sctid:69896004`, `icd10:M06.9`, `wd:Q187255` |
| **Type 1 diabetes** (`type_1_diabetes`) | `primary` | One of the five index autoimmune diseases; the abstract reports that the final algorithm utilizing both admission and outpatient records yielded satisfactory results. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel`, `diagnostic_record_count`, `age`, `algorithm_sensitivity_percent`, `algorithm_ppv_percent`, `definitive_certainty_grade` | `E10`, `mesh:D003922` |
| **Autoimmune disease** (`autoimmune_disease`) | `target_state` | Umbrella target condition class for the five index diseases identified from electronic health record data using validated identification algorithms. | `autoimmune_disease` | `mesh:D001327`, `icd10:D84.9`, `sctid:85828009`, `wd:Q8084905` |
| **Complex autoimmune condition** (`complex_autoimmune_condition`) | `target_state` | Autoimmune conditions for which single-source case identification is insufficient and a combination of outpatient, inpatient and discharge data sources is crucial for accurate case identification (explicitly IBD and primary immune thrombocytopenia). | `autoimmune_disease`, `diagnostic_channel_breadth`, `diagnostic_record_count` | `mesh:D001327` |
| **Crohn's disease** (`crohns_disease`) | `subtype` | Inflammatory bowel disease subtype identified by the diagnostic term 'Crohn's disease' and/or ICD-10 K50 in admission, discharge and outpatient records. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel` | `K50`, `mesh:D003424`, `sctid:34000006`, `wd:Q1472` |
| **Ulcerative colitis** (`ulcerative_colitis`) | `subtype` | Inflammatory bowel disease subtype identified by the diagnostic term 'ulcerative colitis' and/or ICD-10 K51; the outpatient ulcerative colitis algorithm required 3 or more records to reach acceptable performance. | `autoimmune_disease`, `icd10_code`, `diagnostic_term_present`, `diagnostic_record_channel`, `diagnostic_record_count` | `K51`, `sctid:64766004`, `wd:Q1477` |
| **Type 2 diabetes (excluded comparator condition)** (`type_2_diabetes_excluded_comparator`) | `differential_exclusion` | Not one of the five index autoimmune diseases; the discharge rule 'E10 & diabetic ketoacidosis' produced very low positive predictive value, indicating that non-autoimmune diabetes coding contaminates type 1 diabetes identification and must be excluded from the final algorithm. | `icd10_code`, `diagnostic_term_present`, `algorithm_ppv_percent` | `sctid:44054006` |
| **Previous (prevalent) case** (`prevalent_case_exclusion`) | `differential_exclusion` | Reviewers indicated whether the case was a previous one; only incident cases of admission (admission at initial diagnosis or admission within one month of an outpatient diagnosis, after a one-year washout) are validated. | `prior_case_flag`, `washout_period_years`, `hospitalization_status`, `interval_outpatient_diagnosis_to_admission_months` | — |
| **Undeterminable case** (`undeterminable_case`) | `target_state` | Situations where insufficient data prevented a definitive conclusion during chart review were categorized as 'undeterminable'; in this study all extracted cases met criteria for further analysis without any being classified as indeterminate. | `definitive_certainty_grade`, `adjudication_consensus` | — |
| **Type 2 diabetes mellitus** (`type_2_diabetes`) | `differential_exclusion` | Predominant diabetes subtype in adults over 30 years; its predominance in the full age spectrum included by this study introduced additional diagnostic challenge and misclassification risk for type 1 diabetes identification. | `age` | — |
| **False-positive case identification** (`false_positive_case_identification`) | `complication` | Algorithm-identified cases not confirmed on chart review; may increase healthcare utilization by triggering unnecessary diagnostic evaluations or overtreatment and escalating medical costs, and may artificially inflate prevalence estimates in disease burden estimation. | `algorithm_ppv_percent`, `intended_study_use` | — |
| **False-negative case identification** (`false_negative_case_identification`) | `complication` | True cases missed by the algorithm; risks missing individuals with genuine healthcare needs, potentially leading to delayed diagnoses and adverse clinical outcomes. | `algorithm_sensitivity_percent`, `diagnostic_delay_years` | — |
| **Diabetic ketosis / diabetic ketoacidosis** (`diabetic_ketosis`) | `complication` | Clinical complication term combined with E10 or 'Type I diabetes' in discharge and outpatient algorithms; the discharge 'E10 & diabetic ketoacidosis' rule maximized sensitivity but had very low positive predictive value and was excluded from the final algorithm. | `diagnostic_term_present`, `icd10_code`, `algorithm_ppv_percent` | — |

## Parameters, Ranges & Deterministic Formulas

| Parameter | Type & Unit | Ranges / Enum / Formula | Description |
| --- | --- | --- | --- |
| `autoimmune_disease` | string | Enum: `hashimotos_thyroiditis`, `inflammatory_bowel_disease`, `primary_immune_thrombocytopenia`, `rheumatoid_arthritis`, `type_1_diabetes`, `none_of_the_five` | The index autoimmune disease of interest being identified by the computable phenotype in the YRHIP electronic health record cohort; the abstract names five conditions. |
| `icd10_code` | string | Enum: `E06.3`, `K50`, `K51`, `D69.3`, `D69.4`, `M05.3`, `M05.4`, `M05.6`, `M05.8`, `M05.9`, `E10`, `not_recorded` | International Classification of Diseases, 10th revision code recorded in the health record and combined with Chinese medical terminology to build the identification algorithm. |
| `diagnostic_term_present` | boolean | — | True when the Chinese diagnostic terminology related to the disease of interest (for example Hashimoto/Chiomoto, lymphocytic goiter, Crohn's disease, ulcerative colitis, immune thrombocytopenia, idiopathic thrombocytopenia, rheumatoid arthritis, type I diabetes, insulin-dependent diabetes, autoimmune diabetes, diabetic ketosis) is recorded in the selected record channel. |
| `diagnostic_record_channel` | string | Enum: `outpatient`, `emergency`, `admission`, `discharge`, `inpatient`, `not_applicable` | The electronic health record channel in which the disease diagnosis was captured; the abstract specifies outpatient, inpatient, and discharge records as the sources combined for algorithm construction. |
| `diagnostic_record_count` | number (records) | `insufficient_single_record`: [0.0, 1.0), `single_record`: [1.0, 2.0), `two_records`: [2.0, 3.0), `three_or_more_records`: [3.0, 1000.0); Enum: `insufficient_single_record`, `single_record`, `two_records`, `three_or_more_records` | Number of qualifying diagnostic records for the disease of interest captured for the patient within the observation period; used to enforce the 2-or-more and 3-or-more record requirements. |
| `diagnostic_channel_breadth` | string | Enum: `single_channel`, `two_channels`, `three_or_more_channels` | Breadth of health record channels contributing the disease diagnosis for the candidate case; the Conclusions state that a combination of data sources is crucial for accurate case identification in complex autoimmune conditions. |
| `washout_period_years` | number (years) | `within_washout`: [0.0, 1.0), `beyond_washout`: [1.0, 30.0); Enum: `within_washout`, `beyond_washout` | Washout interval applied before case ascertainment to ensure incident rather than prevalent status; the study applied one year consistent with previous studies. |
| `observation_window_months` | number (months) | `partial_window`: [0.0, 138.0), `full_window`: [138.0, 300.0); Enum: `partial_window`, `full_window` | Length of the YRHIP population registry data extraction window stated in the abstract as 2010-2021. |
| `resident_registration_status` | string | Enum: `registered_permanent_resident`, `residence_under_six_months`, `not_registered` | Permanent-resident registration status in the YRHIP electronic health record, where permanent residents are those residing in the area for more than six months and registered in the YRHIP EHR. |
| `personal_identifier_complete` | boolean | — | True when a unique personal identification code is present, permitting linkage of records across the platform; missing codes are a cohort exclusion criterion. |
| `hospitalization_status` | string | Enum: `admitted_at_initial_diagnosis`, `admitted_within_one_month_of_outpatient_diagnosis`, `non_hospitalized` | Hospitalization context of the candidate diagnosis, determining whether chart-review validation data are sufficient. |
| `prior_case_flag` | boolean | — | True when reviewers indicate the case is a previous (prevalent) case rather than an incident case. |
| `definitive_certainty_grade` | string | Enum: `level_1_certainty`, `below_level_1`, `undeterminable` | Definitive grading assigned on the disease-specific electronic case report form using symptom manifestation, auxiliary examination results and surgical outcomes against reference clinical guidelines. |
| `adjudication_consensus` | string | Enum: `unanimous_yes`, `unanimous_no`, `disagreement_resolved_by_third_physician`, `undeterminable` | Outcome of independent chart review by two clinical physicians at or above department head level, with a third physician convened when they disagree. |
| `valid_case_count` | number (cases) | — | Number of cases identified by the algorithm (valid cases) used as the denominator of positive predictive value. |
| `confirmed_case_count` | number (cases) | — | Number of algorithm-identified cases validated as confirmed through chart review (gold standard), the numerator of both sensitivity and positive predictive value. |
| `algorithm_sensitivity_percent` | number (percent) | Formula: `algorithm_sensitivity_percent = (confirmed_case_count / true_case_count) * 100`; `insufficient_sensitivity`: [0.0, 40.0), `limited_sensitivity`: [40.0, 70.0), `acceptable_sensitivity`: [70.0, 90.0), `high_sensitivity`: [90.0, 100.1); Enum: `insufficient_sensitivity`, `limited_sensitivity`, `acceptable_sensitivity`, `high_sensitivity` | Sensitivity of the autoimmune disease identification algorithm, evaluated in the abstract as one of the two algorithm performance measures. |
| `algorithm_ppv_percent` | number (percent) | Formula: `algorithm_ppv_percent = (confirmed_case_count / valid_case_count) * 100`; `below_ppv_threshold`: [0.0, 70.0), `at_or_above_ppv_threshold`: [70.0, 100.1); Enum: `below_ppv_threshold`, `at_or_above_ppv_threshold` | Positive predictive value of the autoimmune disease identification algorithm, evaluated in the abstract against a 70% threshold for optimization. |
| `ppv_threshold_percent` | number (percent) | `below_screening_condition`: [0.0, 70.0), `meets_screening_condition`: [70.0, 100.1); Enum: `below_screening_condition`, `meets_screening_condition` | Positive predictive value screening condition applied before maximizing sensitivity when finalizing the identification algorithm. |
| `confirmatory_data_available` | string | Enum: `biomarker_and_imaging_available`, `biomarker_only`, `imaging_only`, `not_available` | Availability of laboratory biomarker or imaging confirmation data in the platform for conditions where such confirmation would strengthen identification. |
| `record_linkage_era` | string | Enum: `pre_real_name_2017`, `post_real_name_2017`, `unknown` | Historical versus real-name medical system era of the record, which affects historical data linkage and case identification accuracy. |
| `intended_study_use` | string | Enum: `disease_burden_estimation`, `pharmacovigilance`, `vaccine_safety_surveillance`, `risk_assessment`, `comparative_effectiveness` | Downstream real-world study application for which the validated algorithm is intended; the Conclusions position the algorithms as a methodological foundation for future real-world studies in Chinese populations. |
| `residence_duration_months` | number (months) | `non_permanent`: [0.0, 6.0), `permanent`: [6.0, 200.0); Enum: `non_permanent`, `permanent` | Duration of residence in the Yinzhou District area, used with YRHIP EHR registration to determine permanent-resident cohort eligibility. |
| `interval_outpatient_diagnosis_to_admission_months` | number (months) | `incident_within_one_month`: [0.0, 1.0), `beyond_one_month`: [1.0, 120.0); Enum: `incident_within_one_month`, `beyond_one_month` | Interval between the outpatient diagnosis and the subsequent admission, used to classify a candidate as an incident case of admission. |
| `true_case_count` | number (cases) | — | Number of patients confirmed as cases through case verification (gold standard), used as the denominator of algorithm sensitivity. |
| `imaging_finding_available` | string | Enum: `available`, `not_available` | Availability of imaging confirmation for the candidate disease, including radiographic assessment of rheumatoid arthritis and thyroid ultrasound features used by computer-aided diagnostic systems for Hashimoto's thyroiditis. |
| `age` | number (years) | `younger_than_20`: [0.0, 20.0), `between_20_and_30`: [20.0, 30.0), `over_30`: [30.0, 120.0); Enum: `younger_than_20`, `between_20_and_30`, `over_30` | Patient age at candidate diagnosis, which influences identification algorithm performance because type 1 diabetes dominates in younger cohorts while type 2 diabetes predominates in adults over 30. |
| `diagnostic_delay_years` | number (years) | `shorter_than_average`: [0.0, 4.5), `prolonged_delay`: [4.5, 60.0); Enum: `shorter_than_average`, `prolonged_delay` | Elapsed time from first presentation to definitive diagnosis of an autoimmune condition; the source reports diagnostic journeys averaging over 4.5 years, motivating earlier algorithm-based identification. |
| `physician_consultations_before_diagnosis` | number (consultations) | `single_consultation`: [1.0, 2.0), `multiple_consultations`: [2.0, 100.0); Enum: `single_consultation`, `multiple_consultations` | Number of physician consultations occurring before a definitive autoimmune diagnosis, described in the source as multiple consultations preceding diagnosis. |

## Extracted Symbolic Rules & Evidence Provenance

- **`candidate_identified_by_code_or_terminology`** (`AXIOM`, priority `25`) → `case_ascertainment_status = candidate_identified` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "Diagnostic data was extracted from YRHIP’s population registry (2010-2021), combining ICD-10 codes and Chinese medical terminology from outpatient, inpatient, and discharge records."
- **`not_index_autoimmune_disease_fallthrough`** (`INFERENCE`, priority `31`) → `case_ascertainment_status = not_index_autoimmune_disease` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Objective
  > "This study aims to assess the identification algorithms for five autoimmune diseases—Hashimoto’s thyroiditis, inflammatory bowel disease (IBD), primary immune thrombocytopenia (ITP), rheumatoid arthritis (RA), and type 1 diabetes (T1D)—using the Yinzhou Regional Health Information Platform (YRHIP) in China."
- **`chart_review_level1_confirms_case`** (`INFERENCE`, priority `25`) → `adjudication_verdict = confirmed_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "Algorithms were validated through chart reviews, adhering to global clinical guidelines. Cases were adjudicated using electronic case report forms."
- **`ppv_threshold_meets_screening_condition`** (`EQUATION`, priority `24`) → `algorithm_validation_verdict = validated_ppv_above_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "We evaluated algorithm performance based on sensitivity and positive predictive value (PPV), with a 70% PPV threshold for optimization."
- **`ppv_below_threshold_algorithm_rejected`** (`CONSTRAINT`, priority `30`) → `algorithm_validation_verdict = below_ppv_threshold_rejected` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "We evaluated algorithm performance based on sensitivity and positive predictive value (PPV), with a 70% PPV threshold for optimization."
- **`ppv_below_threshold_exclusion_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = below_ppv_screening_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "We evaluated algorithm performance based on sensitivity and positive predictive value (PPV), with a 70% PPV threshold for optimization."
- **`hashimoto_final_algorithm_optimal_accuracy`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = hashimoto_optimal_accuracy` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "the final algorithm for Hashimoto’s thyroiditis achieved optimal accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100.00%, PPV 76.92%)."
- **`rheumatoid_arthritis_final_algorithm_performance`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = ra_second_best_accuracy` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "the final algorithm for Hashimoto’s thyroiditis achieved optimal accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100.00%, PPV 76.92%)."
- **`ibd_requires_multi_source_synthesis`** (`INFERENCE`, priority `20`) → `algorithm_validation_verdict = insufficient_sensitivity_single_source` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "Algorithms for IBD and ITP required synthesis of multiple data sources to achieve acceptable performance (IBD: sensitivity 79.66%, PPV 70.15%; ITP: sensitivity 62.50%, PPV 70.00%)."
- **`ibd_multi_source_synthesis_recommendation`** (`NORMATIVE`, priority `18`) → `data_source_synthesis_recommendation = combine_outpatient_inpatient_discharge_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "Algorithms for IBD and ITP required synthesis of multiple data sources to achieve acceptable performance (IBD: sensitivity 79.66%, PPV 70.15%; ITP: sensitivity 62.50%, PPV 70.00%)."
- **`itp_requires_multi_source_synthesis`** (`INFERENCE`, priority `20`) → `algorithm_validation_verdict = insufficient_sensitivity_single_source` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "Algorithms for IBD and ITP required synthesis of multiple data sources to achieve acceptable performance (IBD: sensitivity 79.66%, PPV 70.15%; ITP: sensitivity 62.50%, PPV 70.00%)."
- **`itp_multi_source_synthesis_recommendation`** (`NORMATIVE`, priority `18`) → `data_source_synthesis_recommendation = combine_outpatient_inpatient_discharge_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "Algorithms for IBD and ITP required synthesis of multiple data sources to achieve acceptable performance (IBD: sensitivity 79.66%, PPV 70.15%; ITP: sensitivity 62.50%, PPV 70.00%)."
- **`t1d_final_algorithm_admission_outpatient`** (`NORMATIVE`, priority `18`) → `final_algorithm_selection = admission_and_outpatient_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "For T1D, the final algorithm utilizing both admission and outpatient records yielded satisfactory results (sensitivity 84.09%, PPV 74.00%)."
- **`t1d_final_algorithm_performance_finding`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = t1d_satisfactory_performance` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "For T1D, the final algorithm utilizing both admission and outpatient records yielded satisfactory results (sensitivity 84.09%, PPV 74.00%)."
- **`proc_yrhip_registry_to_validated_algorithm_workflow`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Objective / Methods
  > "Diagnostic data was extracted from YRHIP’s population registry (2010-2021), combining ICD-10 codes and Chinese medical terminology from outpatient, inpatient, and discharge records. Algorithms were validated through chart reviews, adhering to global clinical guidelines. Cases were adjudicated using electronic case report forms. We evaluated algorithm performance based on sensitivity and positive predictive value (PPV), with a 70% PPV threshold for optimization."
- **`proc_chart_review_ecrf_adjudication_sequence`** (`PROCEDURAL`, priority `20`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "Algorithms were validated through chart reviews, adhering to global clinical guidelines. Cases were adjudicated using electronic case report forms."
- **`proc_performance_scoring_then_ppv_threshold_optimization`** (`PROCEDURAL`, priority `25`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Statistical analysis
  > "The performance of each identification algorithm was assessed by determining its sensitivity, and PPV, with 95% confidence intervals calculated using a binomial distribution."
- **`proc_multi_source_resynthesis_after_ppv_failure`** (`PROCEDURAL`, priority `30`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "Algorithms for IBD and ITP required synthesis of multiple data sources to achieve acceptable performance (IBD: sensitivity 79.66%, PPV 70.15%; ITP: sensitivity 62.50%, PPV 70.00%)."
- **`exclude_missing_health_record_registration_date`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = missing_registration_date_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "Exclusion criteria for the cohort were: a. Missing health record registration date in YRHIP; b. Missing unique personal identification code."
- **`exclude_case_missing_registration_date`** (`CONSTRAINT`, priority `30`) → `case_ascertainment_status = excluded_missing_registration_date` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "Exclusion criteria for the cohort were: a. Missing health record registration date in YRHIP; b. Missing unique personal identification code."
- **`exclude_missing_unique_personal_identifier`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = missing_personal_identifier_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "Exclusion criteria for the cohort were: a. Missing health record registration date in YRHIP; b. Missing unique personal identification code."
- **`exclude_case_missing_personal_identifier`** (`CONSTRAINT`, priority `30`) → `case_ascertainment_status = excluded_missing_personal_identifier` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "Exclusion criteria for the cohort were: a. Missing health record registration date in YRHIP; b. Missing unique personal identification code."
- **`exclude_washout_period_violation`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = washout_period_violation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "A one-year washout period was applied, consistent with previous studies."
- **`exclude_case_within_washout`** (`CONSTRAINT`, priority `30`) → `case_ascertainment_status = excluded_within_washout_period` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "A one-year washout period was applied, consistent with previous studies."
- **`exclude_non_hospitalized_insufficient_validation_data`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = non_hospitalized_insufficient_validation_data` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Non- hospitalized patients were excluded due to insufficient data for validation."
- **`exclude_case_non_hospitalized`** (`CONSTRAINT`, priority `30`) → `adjudication_verdict = excluded_non_hospitalized` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Non- hospitalized patients were excluded due to insufficient data for validation."
- **`exclude_prevalent_previous_case`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = prevalent_case_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "They provided a conclusion of “yes,” “no,” or “undeterminable,” and also indicated whether the case was a previous one."
- **`exclude_case_previous_case`** (`CONSTRAINT`, priority `30`) → `adjudication_verdict = excluded_previous_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "They provided a conclusion of “yes,” “no,” or “undeterminable,” and also indicated whether the case was a previous one."
- **`permanent_resident_cohort_eligibility`** (`AXIOM`, priority `28`) → `case_ascertainment_status = eligible_permanent_resident` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "Permanent residents are defined as those who have resided in the area for more than six months and have been registered in the EHR of YRHIP; b. Diagnosis during the observation period with one of the five ADs of interest."
- **`five_index_autoimmune_disease_membership`** (`AXIOM`, priority `27`) → `case_ascertainment_status = index_autoimmune_disease_of_interest` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "The study specifically focused on healthcare visitations related to five ADs of interests: Hashimoto’s thyroiditis, inflammatory bowel disease (IBD), primary immune thrombocytopenia (ITP), rheumatoid arthritis (RA), and type I diabetes (T1D)."
- **`ascertain_candidate_by_icd10_or_diagnostic_term`** (`INFERENCE`, priority `20`) → `case_ascertainment_status = candidate_identified` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Within the cohort, cases were identified using disease diagnostic terms and/or International Classification of Diseases (ICD-10) codes ( Table 1 ). We identified potential patients by assessing any disease diagnoses in outpatient records, emergency records, admission records, discharge records, and inpatient records."
- **`ascertain_candidate_type_1_diabetes_terms_and_e10`** (`INFERENCE`, priority `20`) → `case_ascertainment_status = candidate_type_1_diabetes` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Notably, T1D was identified using terms such as “type I diabetes,” “insulin-dependent diabetes,” and ICD-10 code “E10”."
- **`no_diabetes_candidate_without_term_or_e10`** (`INFERENCE`, priority `31`) → `case_ascertainment_status = no_candidate_diabetes_code_or_term`
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Notably, T1D was identified using terms such as “type I diabetes,” “insulin-dependent diabetes,” and ICD-10 code “E10”."
- **`incident_case_admission_at_initial_diagnosis`** (`INFERENCE`, priority `22`) → `case_ascertainment_status = incident_case_of_admission` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Incident cases included those patients who were admitted upon their initial diagnosis and patients admitted within one month following an outpatient diagnosis."
- **`incident_case_admission_within_one_month_of_outpatient_diagnosis`** (`INFERENCE`, priority `22`) → `case_ascertainment_status = incident_case_within_one_month` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Identification of autoimmune diseases and incident cases
  > "Incident cases included those patients who were admitted upon their initial diagnosis and patients admitted within one month following an outpatient diagnosis."
- **`adjudication_confirmed_case_level_1_certainty`** (`INFERENCE`, priority `25`) → `adjudication_verdict = confirmed_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "In this study, we employed a chart review method for case verification, engaging two clinical physicians (at or above the department head level) to independently assess the cases based on clinical guidelines and standards."
- **`adjudication_not_confirmed_case`** (`INFERENCE`, priority `25`) → `adjudication_verdict = not_confirmed_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "They provided a conclusion of “yes,” “no,” or “undeterminable,” and also indicated whether the case was a previous one."
- **`adjudication_undeterminable_insufficient_data`** (`INFERENCE`, priority `25`) → `adjudication_verdict = undeterminable_insufficient_data` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "Situations where insufficient data prevented a definitive conclusion were categorized as “undeterminable.”"
- **`third_physician_consensus_on_disagreement`** (`NORMATIVE`, priority `20`) → `adjudication_verdict = third_physician_consensus_reached` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "If there was a disagreement between the two physicians, a third clinical physician participated in a discussion to reach a consensus."
- **`ecrf_definitive_grading_subcomponents`** (`DECOMPOSITION`, priority `15`) → `adjudication_verdict = ecrf_definitive_grading_applied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "The definitive grading incorporated criteria such as symptom manifestation, auxiliary examination results, and surgical outcomes."
- **`compute_algorithm_ppv_against_screening_threshold`** (`EQUATION`, priority `25`) → `algorithm_performance_finding = ppv_screened_against_70_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "The identification algorithm was constructed using diagnostic terms and ICD-10 codes, with a screening condition of positive predictive value (PPV)≥70% to finalize the algorithm with the optimal sensitivity (13)."
- **`reject_algorithm_below_ppv_screening_threshold`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = algorithm_below_ppv_screening_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "For T1D, the discharge diagnosis “E10 & diabetic ketoacidosis” algorithm had the highest sensitivity at 86.36% (95% CI: 76.22%, 96.50%) but a very low PPV, leading to its exclusion from the final algorithm."
- **`final_algorithm_rejected_low_ppv`** (`CONSTRAINT`, priority `30`) → `final_algorithm_selection = candidate_algorithm_rejected` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "For T1D, the discharge diagnosis “E10 & diabetic ketoacidosis” algorithm had the highest sensitivity at 86.36% (95% CI: 76.22%, 96.50%) but a very low PPV, leading to its exclusion from the final algorithm."
- **`select_max_sensitivity_among_ppv_passing_algorithms`** (`NORMATIVE`, priority `25`) → `algorithm_validation_verdict = validated_ppv_above_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "The identification algorithm was constructed using diagnostic terms and ICD-10 codes, with a screening condition of positive predictive value (PPV)≥70% to finalize the algorithm with the optimal sensitivity (13)."
- **`hashimotos_combined_icd10_and_terminology_final_algorithm`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = hashimoto_sensitivity_97_44_ppv_98_28` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "For Hashimoto’s thyroiditis, the algorithm utilizing both ICD-10 codes and diagnostic terms demonstrated the highest accuracy, with a sensitivity of 97.44% (95%CI: 94.57%, 100.00%) and a PPV of 98.28% (95%CI: 95.91%, 100.00%)."
- **`hashimoto_single_icd10_identifier_insensitive`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = single_identifier_sensitivity_11_11` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "Notably, the use of ICD-10 “E06.3” alone resulted in a sensitivity of 11.11% and a PPV of 100.00%, highlighting the limitations of using a single identifier."
- **`ibd_outpatient_terms_high_ppv_low_sensitivity`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = ibd_outpatient_ppv_100_sensitivity_18_64` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "For IBD, the algorithm using outpatient diagnostic terms alone showed a high PPV of 100.00% but a low sensitivity of 18.64%."
- **`ibd_discharge_diagnosis_below_ppv_threshold`** (`CONSTRAINT`, priority `30`) → `algorithm_validation_verdict = below_ppv_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "Conversely, the discharge diagnosis algorithm had a sensitivity of 59.32% and a PPV of 52.24%."
- **`ibd_final_algorithm_outpatient_inpatient_synthesis`** (`NORMATIVE`, priority `20`) → `data_source_synthesis_recommendation = combine_outpatient_and_inpatient_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "The final algorithm, which combined both outpatient and inpatient data, achieved a sensitivity of 79.66% (95% CI: 69.39%, 89.93%) and a PPV of 70.15% (95% CI: 59.19%, 81.11%), reflecting the complexity of diagnosing IBD and the need for multidimensional evidence."
- **`ibd_multi_source_synthesis_required`** (`INFERENCE`, priority `20`) → `algorithm_validation_verdict = insufficient_sensitivity_single_source` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "The final algorithm, which included multiple data sources, significantly improved sensitivity while maintaining a high PPV."
- **`itp_outpatient_terms_high_ppv_low_sensitivity`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = itp_outpatient_ppv_100_sensitivity_below_20` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "The ITP algorithm using only outpatient diagnostic terms showed a PPV of 100% but a sensitivity below 20%."
- **`itp_multi_source_synthesis_final_algorithm`** (`NORMATIVE`, priority `20`) → `data_source_synthesis_recommendation = synthesize_multiple_data_sources` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "The final algorithm, which synthesized multiple data sources, achieved a sensitivity of 62.50% (95% CI: 49.82%, 75.18%) and a PPV of 70.00% (95% CI: 57.30%, 82.70%), demonstrating that combining various data sources was necessary to improve the identification of ITP cases."
- **`ra_discharge_icd10_code_sufficient_final_algorithm`** (`INFERENCE`, priority `26`) → `final_algorithm_selection = ra_discharge_icd10_code_algorithm` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "In the case of RA, the discharge diagnosis ICD-10 code algorithm showed a sensitivity of 100.00% and a PPV of 76.92% (95% CI: 63.70%, 90.15%), which was identical to the final algorithm’s performance."
- **`t1d_discharge_e10_ketoacidosis_excluded`** (`CONSTRAINT`, priority `30`) → `algorithm_validation_verdict = below_ppv_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "For T1D, the discharge diagnosis “E10 & diabetic ketoacidosis” algorithm had the highest sensitivity at 86.36% (95% CI: 76.22%, 96.50%) but a very low PPV, leading to its exclusion from the final algorithm."
- **`t1d_final_algorithm_two_or_more_outpatient_records`** (`NORMATIVE`, priority `20`) → `data_source_synthesis_recommendation = require_two_or_more_outpatient_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "The final algorithm, requiring at least two outpatient records, resulted in a PPV of 74.00% (95% CI: 61.84%, 86.16%), demonstrating the need for multiple diagnostic records to ensure accurate identification of T1D cases."
- **`route_pharmacovigilance_high_sensitivity`** (`NORMATIVE`, priority `20`) → `surveillance_routing_recommendation = prioritize_high_sensitivity_case_capture` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Discussion
  > "Pharmacovigilance and vaccine safety studies require high sensitivity for comprehensive case capture, while risk assessment research may prioritize high PPV combined with nested case-control designs."
- **`route_vaccine_safety_surveillance_high_sensitivity`** (`NORMATIVE`, priority `20`) → `surveillance_routing_recommendation = route_to_hpv_vaccine_safety_surveillance` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Introduction
  > "Furthermore, we emphasize that assessing the accuracy of AD diagnostic records in the YRHIP is crucial for the active post-market surveillance of the HPV vaccine safety (16)."
- **`route_risk_assessment_high_ppv_nested_case_control`** (`NORMATIVE`, priority `20`) → `surveillance_routing_recommendation = prioritize_high_ppv_nested_case_control` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Discussion
  > "Pharmacovigilance and vaccine safety studies require high sensitivity for comprehensive case capture, while risk assessment research may prioritize high PPV combined with nested case-control designs."
- **`misclassification_bias_alert_disease_burden_estimation`** (`INFERENCE`, priority `20`) → `misclassification_bias_alert = false_positives_inflate_prevalence_estimates` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Discussion
  > "For instance: In disease burden estimation, a high false-positive rate could artificially inflate prevalence estimates, distorting public health prioritization (41)."
- **`misclassification_bias_alert_comparative_effectiveness`** (`NORMATIVE`, priority `20`) → `misclassification_bias_alert = apply_predictive_value_adjustment` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Discussion
  > "In comparative effectiveness or risk assessment studies, adjustments using predictive values (e.g., PPV) or sensitivity analyses are essential to mitigate bias in effect estimates (40)."
- **`followup_mortality_censoring`** (`REACTIVE`, priority `22`) → `followup_censoring_event = mortality_data_censoring_applied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population
  > "Mortality data were included to appropriately address censoring."
- **`proc_execute_cohort_case_ascertainment_workflow`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Data sources and study population / Identification of autoimmune diseases and incident cases
  > "This study utilized a retrospective cohort design, utilizing the YRHIP database to compile registration information for all permanent residents documented in the EHRs maintained within the YRHIP. Data collection spanned from January 2010 to June 2021. The study specifically focused on healthcare visitations related to five ADs of interests: Hashimoto’s thyroiditis, inflammatory bowel disease (IBD), primary immune thrombocytopenia (ITP), rheumatoid arthritis (RA), and type I diabetes (T1D). Mortality data were included to appropriately address censoring."
- **`proc_execute_chart_review_adjudication_workflow`** (`PROCEDURAL`, priority `5`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Adjudication of autoimmune diseases and algorithms
  > "In this study, we employed a chart review method for case verification, engaging two clinical physicians (at or above the department head level) to independently assess the cases based on clinical guidelines and standards. They provided a conclusion of “yes,” “no,” or “undeterminable,” and also indicated whether the case was a previous one. Situations where insufficient data prevented a definitive conclusion were categorized as “undeterminable.” If there was a disagreement between the two physicians, a third clinical physician participated in a discussion to reach a consensus."
- **`proc_execute_algorithm_performance_evaluation_workflow`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Statistical analysis
  > "The performance of each identification algorithm was assessed by determining its sensitivity, and PPV, with 95% confidence intervals calculated using a binomial distribution."
- **`proc_reject_and_rebuild_low_ppv_algorithm`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "For T1D, the discharge diagnosis “E10 & diabetic ketoacidosis” algorithm had the highest sensitivity at 86.36% (95% CI: 76.22%, 96.50%) but a very low PPV, leading to its exclusion from the final algorithm."
- **`proc_execute_multi_source_synthesis_workflow`** (`PROCEDURAL`, priority `30`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Studies have shown that requiring two or more visits within six months improved ITP identification (PPV 93.00%) (29), with comparable benefits observed in IBD (30) and RA (31) algorithms. Despite these limitations in data dimensions, we achieved modest improvements through strategic data synthesis, combining outpatient, inpatient, and discharge records. This approach notably enhanced disease identification: for IBD, while single outpatient records showed perfect PPV but limited sensitivity (18.64%), our comprehensive algorithm improved sensitivity to 79.66%."
- **`hashimoto_final_algorithm_high_accuracy`** (`COMPUTE`, priority `25`) → `algorithm_performance_finding = hashimoto_sensitivity_97_44_ppv_98_28` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "While HT achieved the highest accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100%, PPV 76.92%), IBD (sensitivity 79.66%, PPV 70.15%), ITP (sensitivity 62.50%, PPV 70.00%), and T1D (sensitivity 84.09%, PPV 74.00%), most algorithms except HT demonstrated lower performance compared to international studies."
- **`rheumatoid_arthritis_algorithm_high_sensitivity`** (`COMPUTE`, priority `25`) → `algorithm_performance_finding = ra_sensitivity_100_ppv_76_92` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "While HT achieved the highest accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100%, PPV 76.92%), IBD (sensitivity 79.66%, PPV 70.15%), ITP (sensitivity 62.50%, PPV 70.00%), and T1D (sensitivity 84.09%, PPV 74.00%), most algorithms except HT demonstrated lower performance compared to international studies."
- **`ibd_algorithm_acceptable_performance`** (`COMPUTE`, priority `25`) → `algorithm_performance_finding = ibd_sensitivity_79_66_ppv_70_15` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "While HT achieved the highest accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100%, PPV 76.92%), IBD (sensitivity 79.66%, PPV 70.15%), ITP (sensitivity 62.50%, PPV 70.00%), and T1D (sensitivity 84.09%, PPV 74.00%), most algorithms except HT demonstrated lower performance compared to international studies."
- **`itp_algorithm_limited_sensitivity`** (`COMPUTE`, priority `25`) → `algorithm_performance_finding = itp_sensitivity_62_50_ppv_70_00` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "While HT achieved the highest accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100%, PPV 76.92%), IBD (sensitivity 79.66%, PPV 70.15%), ITP (sensitivity 62.50%, PPV 70.00%), and T1D (sensitivity 84.09%, PPV 74.00%), most algorithms except HT demonstrated lower performance compared to international studies."
- **`type_1_diabetes_algorithm_performance`** (`COMPUTE`, priority `25`) → `algorithm_performance_finding = t1d_sensitivity_84_09_ppv_74_00` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "While HT achieved the highest accuracy (sensitivity 97.44%, PPV 98.28%), followed by RA (sensitivity 100%, PPV 76.92%), IBD (sensitivity 79.66%, PPV 70.15%), ITP (sensitivity 62.50%, PPV 70.00%), and T1D (sensitivity 84.09%, PPV 74.00%), most algorithms except HT demonstrated lower performance compared to international studies."
- **`alert_candidate_below_ppv_screening`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = candidate_below_ppv_screening` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Our algorithm selection process balanced these considerations, prioritizing practical utility despite sensitivity limitations in some disease categories."
- **`maximize_sensitivity_after_ppv_screen`** (`NORMATIVE`, priority `25`) → `final_algorithm_selection = maximize_sensitivity_above_ppv_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Our algorithm selection process balanced these considerations, prioritizing practical utility despite sensitivity limitations in some disease categories."
- **`synthesize_sources_for_insufficient_sensitivity`** (`NORMATIVE`, priority `25`) → `data_source_synthesis_recommendation = combine_outpatient_inpatient_discharge` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Similar patterns emerged for ITP, where initial high PPV (82.61%-100.00%) but low sensitivity (<40%) improved to 62.50% after combining multiple data sources."
- **`ibd_single_outpatient_low_sensitivity`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = ibd_outpatient_sensitivity_18_64` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "This approach notably enhanced disease identification: for IBD, while single outpatient records showed perfect PPV but limited sensitivity (18.64%), our comprehensive algorithm improved sensitivity to 79.66%."
- **`itp_multi_source_lifts_sensitivity`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = itp_sensitivity_lifted_to_62_50`
  - _Section:_ Algorithm performance and optimization
  > "Similar patterns emerged for ITP, where initial high PPV (82.61%-100.00%) but low sensitivity (<40%) improved to 62.50% after combining multiple data sources."
- **`require_two_or_more_visits`** (`DECOMPOSITION`, priority `15`) → `data_source_synthesis_recommendation = require_two_or_more_visits`
  - _Section:_ Algorithm performance and optimization
  > "Studies have shown that requiring two or more visits within six months improved ITP identification (PPV 93.00%) (29), with comparable benefits observed in IBD (30) and RA (31) algorithms."
- **`type_1_diabetes_younger_cohort_accuracy`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = younger_cohort_t1d_higher_accuracy`
  - _Section:_ Algorithm performance and optimization
  > "Previous T1D studies focused primarily on younger cohorts (<20 years), where T1D comprises ≥85% of diabetes cases, achieving higher accuracy (PPV 85.50% (32), 89.30% (33))."
- **`ra_radiographic_model_when_imaging`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = ra_radiographic_model_sensitivity_95`
  - _Section:_ Algorithm performance and optimization
  > "Notable achievements include convolutional neural network models for RA radiographic assessment (sensitivity 95.00%, specificity 94.00%) (35), and computer-aided diagnostic systems utilizing ultrasound features for HT detection (sensitivity 82.80%, PPV 88.90%) (36)."
- **`ht_ultrasound_model_when_imaging`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = ht_ultrasound_model_ppv_88_90`
  - _Section:_ Algorithm performance and optimization
  > "Notable achievements include convolutional neural network models for RA radiographic assessment (sensitivity 95.00%, specificity 94.00%) (35), and computer-aided diagnostic systems utilizing ultrasound features for HT detection (sensitivity 82.80%, PPV 88.90%) (36)."
- **`route_pharmacovigilance_high_sensitivity_c5`** (`NORMATIVE`, priority `18`) → `surveillance_routing_recommendation = prioritize_high_sensitivity_capture` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Pharmacovigilance and vaccine safety studies require high sensitivity for comprehensive case capture, while risk assessment research may prioritize high PPV combined with nested case-control designs."
- **`route_vaccine_surveillance_high_sensitivity`** (`NORMATIVE`, priority `18`) → `surveillance_routing_recommendation = prioritize_high_sensitivity_capture` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Pharmacovigilance and vaccine safety studies require high sensitivity for comprehensive case capture, while risk assessment research may prioritize high PPV combined with nested case-control designs."
- **`route_risk_assessment_high_ppv`** (`NORMATIVE`, priority `18`) → `surveillance_routing_recommendation = prioritize_high_ppv_nested_case_control`
  - _Section:_ Algorithm performance and optimization
  > "Pharmacovigilance and vaccine safety studies require high sensitivity for comprehensive case capture, while risk assessment research may prioritize high PPV combined with nested case-control designs."
- **`comparative_effectiveness_ppv_adjustment`** (`NORMATIVE`, priority `18`) → `misclassification_bias_alert = predictive_value_adjustment_required` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "In comparative effectiveness or risk assessment studies, adjustments using predictive values (e.g., PPV) or sensitivity analyses are essential to mitigate bias in effect estimates (40)."
- **`disease_burden_false_positive_inflation`** (`INFERENCE`, priority `20`) → `misclassification_bias_alert = inflated_prevalence_estimate_risk`
  - _Section:_ Algorithm performance and optimization
  > "For instance: In disease burden estimation, a high false-positive rate could artificially inflate prevalence estimates, distorting public health prioritization (41)."
- **`safety_surveillance_tolerated_false_positives`** (`NORMATIVE`, priority `18`) → `misclassification_bias_alert = tolerated_false_positives_signal_detection`
  - _Section:_ Algorithm performance and optimization
  > "For vaccine/drug safety surveillance, tolerating a controlled level of false positives might enhance sensitivity in early signal detection, albeit at the cost of specificity (42)."
- **`false_positive_overtreatment_alert`** (`INFERENCE`, priority `20`) → `misclassification_bias_alert = false_positive_overtreatment_risk`
  - _Section:_ Algorithm performance and optimization
  > "False positives may increase healthcare utilization by triggering unnecessary diagnostic evaluations or overtreatment, thereby escalating medical costs."
- **`false_negative_delayed_diagnosis_alert`** (`INFERENCE`, priority `20`) → `misclassification_bias_alert = false_negative_delayed_diagnosis_risk`
  - _Section:_ Algorithm performance and optimization
  > "Conversely, false negatives risk missing individuals with genuine healthcare needs, potentially leading to delayed diagnoses and adverse clinical outcomes (40)."
- **`record_linkage_era_bias_alert`** (`REACTIVE`, priority `22`) → `followup_censoring_event = historical_linkage_gap_pre_2017`
  - _Section:_ Methodological limitations and potential improvements
  > "The 2017 implementation of the real-name medical system introduced challenges in historical data linkage, potentially affecting both case identification accuracy."
- **`washout_mitigates_linkage_bias`** (`NORMATIVE`, priority `18`) → `followup_censoring_event = washout_mitigates_linkage_bias`
  - _Section:_ Methodological limitations and potential improvements
  > "While we employed washout periods to mitigate these effects, future improvements in data linkage technologies and governance are needed to enhance analysis quality and reduce potential biases."
- **`prolonged_diagnostic_journey_event`** (`REACTIVE`, priority `22`) → `followup_censoring_event = prolonged_diagnostic_journey_flagged`
  - _Section:_ Methodological limitations and potential improvements
  > "Research indicates that patients with autoimmune diseases often experience diagnostic journeys averaging over 4.5 years, with multiple physician consultations before receiving a definitive diagnosis (43)."
- **`multiple_consultations_pre_diagnosis`** (`DECOMPOSITION`, priority `15`) → `surveillance_routing_recommendation = earlier_algorithmic_identification`
  - _Section:_ Methodological limitations and potential improvements
  > "Research indicates that patients with autoimmune diseases often experience diagnostic journeys averaging over 4.5 years, with multiple physician consultations before receiving a definitive diagnosis (43)."
- **`proc_multi_source_synthesis_workflow`** (`PROCEDURAL`, priority `20`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Algorithm performance and optimization
  > "Studies have shown that requiring two or more visits within six months improved ITP identification (PPV 93.00%) (29), with comparable benefits observed in IBD (30) and RA (31) algorithms. Despite these limitations in data dimensions, we achieved modest improvements through strategic data synthesis, combining outpatient, inpatient, and discharge records. This approach notably enhanced disease identification: for IBD, while single outpatient records showed perfect PPV but limited sensitivity (18.64%), our comprehensive algorithm improved sensitivity to 79.66%."
- **`exclude_algorithm_below_ppv_screening_threshold`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = ppv_below_screening_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Conclusion
  > "By combining diagnostic terminology and ICD-10 codes, we developed algorithms with satisfactory performance (PPV >70%) across most diseases, demonstrating their utility in real-world applications."
- **`reject_candidate_algorithm_low_ppv`** (`CONSTRAINT`, priority `30`) → `algorithm_validation_verdict = below_ppv_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Conclusion
  > "By combining diagnostic terminology and ICD-10 codes, we developed algorithms with satisfactory performance (PPV >70%) across most diseases, demonstrating their utility in real-world applications."
- **`reject_t1d_discharge_e10_ketosis_rule`** (`CONSTRAINT`, priority `30`) → `algorithm_validation_verdict = below_ppv_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 2: Performance of algorithms/computable phenotype for identification of autoimmune diseases
  > "8: Diagnosis of discharge records: E10 & “diabetic ketosis” | 218 | 38 | 86.36 (76.22,96.50) | 17.43 (12.4,22.47)"
- **`validate_algorithm_above_ppv_threshold`** (`COMPUTE`, priority `24`) → `algorithm_validation_verdict = validated_ppv_above_threshold` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Conclusion
  > "By combining diagnostic terminology and ICD-10 codes, we developed algorithms with satisfactory performance (PPV >70%) across most diseases, demonstrating their utility in real-world applications."
- **`hashimoto_single_term_code_phenotype_sufficient`** (`INFERENCE`, priority `20`) → `final_algorithm_selection = single_term_or_code_phenotype` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Conclusion
  > "For diseases such as Hashimoto’s thyroiditis and RA, high accuracy of the algorithms was achieved using single diagnostic terms or codes."
- **`rheumatoid_arthritis_single_term_code_phenotype_sufficient`** (`INFERENCE`, priority `20`) → `final_algorithm_selection = single_term_or_code_phenotype` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Conclusion
  > "For diseases such as Hashimoto’s thyroiditis and RA, high accuracy of the algorithms was achieved using single diagnostic terms or codes."
- **`complex_disease_algorithm_sensitivity_deficit`** (`INFERENCE`, priority `20`) → `algorithm_validation_verdict = insufficient_sensitivity_single_source` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Conclusion
  > "However, the algorithms of more complex diseases like IBD and ITP need to improve sensitivity, highlighting the potential for further optimization by the inclusion of additional clinical biomarkers or advanced modeling techniques."
- **`optimize_complex_disease_with_biomarkers_modeling`** (`NORMATIVE`, priority `16`) → `data_source_synthesis_recommendation = add_biomarkers_advanced_modeling`
  - _Section:_ Conclusion
  > "However, the algorithms of more complex diseases like IBD and ITP need to improve sensitivity, highlighting the potential for further optimization by the inclusion of additional clinical biomarkers or advanced modeling techniques."
- **`improvement_area_clinical_parameters`** (`DECOMPOSITION`, priority `15`) → `data_source_synthesis_recommendation = incorporate_biomarkers_imaging_data`
  - _Section:_ Conclusion
  > "These findings suggest two key areas for improvement: leveraging additional clinical parameters (such as laboratory biomarkers and imaging data) into algorithm development, and strengthening multi-center validation to enhance algorithm generalizability across diverse healthcare settings."
- **`improvement_area_multicenter_validation`** (`DECOMPOSITION`, priority `15`) → `algorithm_performance_finding = multicenter_validation_recommended`
  - _Section:_ Conclusion
  > "These findings suggest two key areas for improvement: leveraging additional clinical parameters (such as laboratory biomarkers and imaging data) into algorithm development, and strengthening multi-center validation to enhance algorithm generalizability across diverse healthcare settings."
- **`route_validated_algorithm_pharmacovigilance`** (`NORMATIVE`, priority `18`) → `surveillance_routing_recommendation = pharmacovigilance_high_sensitivity`
  - _Section:_ Conclusion
  > "The validated algorithms provide essential tools for future research in autoimmune disease epidemiology and pharmacovigilance studies, while emphasizing the importance of continued methodological refinement to support more accurate disease identification in real-world settings."
- **`route_validated_algorithm_epidemiology_research`** (`NORMATIVE`, priority `18`) → `surveillance_routing_recommendation = epidemiology_research_tool_use`
  - _Section:_ Conclusion
  > "The validated algorithms provide essential tools for future research in autoimmune disease epidemiology and pharmacovigilance studies, while emphasizing the importance of continued methodological refinement to support more accurate disease identification in real-world settings."
- **`mandate_methodological_refinement`** (`NORMATIVE`, priority `15`) → `algorithm_performance_finding = continued_methodological_refinement`
  - _Section:_ Conclusion
  > "The validated algorithms provide essential tools for future research in autoimmune disease epidemiology and pharmacovigilance studies, while emphasizing the importance of continued methodological refinement to support more accurate disease identification in real-world settings."
- **`ibd_itp_t1d_level_one_certainty_confirmation`** (`AXIOM`, priority `25`) → `adjudication_verdict = confirmed_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Clinical guidelines and diagnostic criteria of autoimmune diseases
  > "Level 1 of certainty"
- **`hashimoto_essential_clinical_criteria_confirmation`** (`AXIOM`, priority `25`) → `adjudication_verdict = confirmed_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Clinical guidelines and diagnostic criteria of autoimmune diseases
  > "Considering that the definitive criteria for Hashimoto’s thyroiditis involve pathological examinations such as biopsy, which are difficult to obtain, meeting certain essential clinical criteria is sufficient for diagnosis."
- **`rheumatoid_arthritis_either_guideline_criteria`** (`AXIOM`, priority `25`) → `adjudication_verdict = confirmed_case` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Clinical guidelines and diagnostic criteria of autoimmune diseases
  > "The standards of the two clinical guidelines are not entirely identical, but their diagnostic capabilities are equivalent; therefore, meeting the criteria of either one is acceptable."
- **`ibd_outpatient_ulcerative_colitis_three_record_rule`** (`NORMATIVE`, priority `31`) → `data_source_synthesis_recommendation = require_three_or_more_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 2: Performance of algorithms/computable phenotype for identification of autoimmune diseases
  > "***: 3 or more records."
- **`itp_t1d_outpatient_two_record_rule`** (`NORMATIVE`, priority `31`) → `data_source_synthesis_recommendation = require_two_or_more_records` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 2: Performance of algorithms/computable phenotype for identification of autoimmune diseases
  > "**: 2 or more records."
- **`itp_complex_combination_still_limited_sensitivity`** (`INFERENCE`, priority `20`) → `algorithm_performance_finding = itp_limited_sensitivity_despite_complex_combinations`
  - _Section:_ Discussion
  > "The final algorithms demonstrated varying performance, with Hashimoto’s thyroiditis and rheumatoid arthritis achieving excellent accuracy through single diagnostic terms or ICD-10 codes (PPV>70%), while diseases like ITP required more complex combinations yet still showed limited sensitivity."
- **`recommend_advanced_multi_source_clinical_data_methodologies`** (`NORMATIVE`, priority `16`) → `data_source_synthesis_recommendation = explore_advanced_methodologies_combining_multi_source_clinical_data`
  - _Section:_ Discussion
  > "Based on these considerations, future research directions should prioritize: establishing multi-center research networks to validate algorithms across diverse healthcare settings; exploring advanced methodologies for combining multi-source clinical data."
- **`single_channel_insufficient_sensitivity_deficit`** (`INFERENCE`, priority `26`) → `algorithm_validation_verdict = insufficient_sensitivity_single_source` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of algorithms to identify autoimmune diseases
  > "The final algorithm, which included multiple data sources, significantly improved sensitivity while maintaining a high PPV."

## Ontology, Taxonomies & Grounded Concepts

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical:rheumatologic/autoimmune_disease`** (parent: `medical`) · `schema:MedicalEntity` — Domain of immune-mediated disease entities including Hashimoto's thyroiditis, inflammatory bowel disease, primary immune thrombocytopenia, rheumatoid arthritis and type 1 diabetes.
- **`medical:clinical_informatics/computable_phenotype`** (parent: `medical`) · `schema:DiagnosticProcedure` — Domain of rule-based identification algorithms that derive disease phenotypes from ICD-10 codes, diagnostic terminology and electronic health record channels.
- **`medical:pathology/immunology/autoimmune_disease`** (parent: `medical`) · `schema:MedicalCondition` — Autoimmune conditions in which the immune system attacks the body's own tissues, including Hashimoto's thyroiditis, inflammatory bowel disease, primary immune thrombocytopenia, rheumatoid arthritis and type 1 diabetes.
- **`medical:public_health/epidemiology/real_world_evidence`** (parent: `medical`) · `schema:MedicalEntity` — Domain of real-world data applications such as disease burden estimation, pharmacovigilance and vaccine safety surveillance that consume validated case definitions.
- **`medical/epidemiology/bias_and_real_world_evidence`** (parent: `medical`) · `schema:QuantitativeValue` — Methods addressing misclassification bias, quantitative bias analysis and predictive-value adjustment in real-world evidence studies.

### Grounded Entities (Top 25 of 93)

| Entity ID | Label | Broader (`skos:broader`) | Verified External Codes / Links |
| --- | --- | --- | --- |
| `autoimmune_disease` | Autoimmune Disease | `medical_pathology_immunology_autoimmune_disease` | `mesh:D001327`, `icd10:D84.9`, `sctid:85828009`, `wd:Q8084905` |
| `hashimotos_thyroiditis` | Hashimoto's thyroiditis | `autoimmune_disease` | `E06.3`, `mesh:D011659`, `mesh:D013967`, `sctid:66944004`, `wd:Q187842` |
| `inflammatory_bowel_disease` | Inflammatory bowel disease | `autoimmune_disease` | `K50`, `K51`, `mesh:D000922`, `mesh:D015212`, `sctid:24526004`, `wd:Q917447` |
| `primary_immune_thrombocytopenia` | Primary immune thrombocytopenia | `autoimmune_disease` | `D69.3`, `D69.4`, `mesh:D016553`, `wd:Q638729` |
| `rheumatoid_arthritis` | Rheumatoid arthritis | `autoimmune_disease` | `M05.3`, `M05.6`, `M05.8`, `M05.9`, `mesh:D001172`, `M05.4`, `sctid:69896004`, `icd10:M06.9` |
| `type_1_diabetes` | Type I diabetes | `autoimmune_disease` | `E10`, `mesh:D003922` |
| `icd10_code` | ICD-10 code | `computable_phenotype` | `wd:Q45127` |
| `diagnostic_record_channel` | Diagnostic record channel | — | — |
| `algorithm_sensitivity_percent` | Algorithm Sensitivity | `algorithm_performance_metric` | — |
| `algorithm_ppv_percent` | Algorithm Positive Predictive Value | `algorithm_performance_metric` | `wd:Q851440` |
| `ppv_screening_threshold_rule` | PPV threshold screening rule | — | — |
| `chart_review_adjudication` | Chart review adjudication | — | — |
| `electronic_case_report_form` | Electronic case report form | — | `wd:Q48740070` |
| `computable_phenotype_algorithm` | Identification algorithm (computable phenotype) | — | `mesh:D000465` |
| `yinzhou_regional_health_information_platform` | Yinzhou Regional Health Information Platform | `medical_clinical_informatics_computable_phenotype` | — |
| `electronic_health_record` | Electronic health record | `medical_clinical_informatics_computable_phenotype` | `mesh:D057286`, `wd:Q10871684` |
| `validated_identification_algorithm` | Validated identification algorithm | `medical_clinical_informatics_computable_phenotype` | — |
| `computable_phenotype` | Computable Phenotype | `medical_clinical_informatics_computable_phenotype` | `mesh:D000465` |
| `positive_predictive_value` | Positive predictive value | `medical_clinical_informatics_computable_phenotype` | `wd:Q3553769` |
| `algorithm_sensitivity` | Algorithm sensitivity | `medical_clinical_informatics_computable_phenotype` | — |
| `ppv_screening_condition` | PPV screening condition | `medical_clinical_informatics_computable_phenotype` | — |
| `multi_source_data_synthesis` | Multi-Source Data Synthesis | `medical_clinical_informatics_computable_phenotype` | — |
| `real_world_study` | Real-world study | `medical_public_health_epidemiology_real_world_evidence` | — |
| `china` | China | — | `mesh:D002681`, `wd:Q29520` |
| `complex_autoimmune_condition` | Complex autoimmune condition | `autoimmune_disease` | — |

## Module Files

| File | Role |
| --- | --- |
| [`ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.knowledgemodule.ypipe`](./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.rules.ypipe`](./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.rules.ypipe) | Prioritized symbolic rules with verbatim source quotes (`kind: KnowledgeModuleRules`) |
| [`ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.triples.ypipe`](./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.triples.ypipe) | RDF4J-validated SKOS/Schema.org ontology entities & `CoreRelation` mappings (`kind: KnowledgeModuleTriples`) |
| [`structureddetails.md`](./structureddetails.md) | Structured human-readable index table of identifiers (PMID/DOI), domains, keywords, thresholds, diagnoses & direct `.rules.ypipe` links |
| [`ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.provenance.ypipe`](./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.provenance.ypipe) | Machine-readable licensing, citation & multi-source acquisition provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim SPDX / custom license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Acquisition Sources

- **Required Source Attribution:** Junting Yang, Yunxiao Wu, Jinxin Guo et al.. Development and validation of identification algorithms for five autoimmune diseases using electronic health records: a retrospective cohort study in China. Frontiers in Immunology (2025). DOI: 10.3389/fimmu.2025.1541203. License: CC-BY-4.0
- **Source Institutions:** [Peking University](https://ror.org/02v51f717) (Beijing, China) · [Peking University Third Hospital](https://ror.org/04wwqze12) (Beijing, China)
- **Study Location:** Ningbo, Zhejiang Province, China
- **Origin Study Language:** `en`
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.provenance.ypipe`](./ehr-autoimmune-disease-identification-algorithms-china-2c0734b384.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the original source(s). No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by the original authors, medical societies, standards bodies, or publishers is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Automated neuro-symbolic clinical symbolization provided "AS IS" without warranty of any kind; may contain extraction, formula, or threshold errors. Never use for patient diagnosis or treatment without independent verification against the primary clinical guideline by a qualified, licensed clinician.
- **Governance & Review Status:** `auto_reviewed`
- **Software / Spec Versions:** SAS 9.4
- **Jurisdiction:** China
- **Automated Extraction Provenance:** YPipe KnowledgeModule Extractor `v2.0.0` — model `qwen4-35b-a3b` (provider: `alibaba-cloud`)

### Acquisition Sources

- **NCBI PubMed E-utilities** (`bibliographic_metadata_and_abstract`): https://pubmed.ncbi.nlm.nih.gov/40276516/
- **NCBI PubMed Central (JATS XML)** (`full_text_jats`): https://pmc.ncbi.nlm.nih.gov/articles/PMC12018398/
- **OpenAlex Works API** (`citation_and_license_enrichment`): https://openalex.org/W4409345076
- **Open-Access Repository PDF** (`full_text_pdf`): https://www.frontiersin.org/journals/immunology/articles/10.3389/fimmu.2025.1541203/pdf

## Frequently Asked Questions

### What positive predictive value threshold was used to screen candidate identification algorithms?

A screening condition of PPV >= 70% was applied; among algorithms meeting it, the one with optimal sensitivity was selected as the final algorithm.

### Which algorithm performed best and what were its sensitivity and PPV?

Hashimoto's thyroiditis achieved the best performance with sensitivity 97.44% (95% CI 94.57-100.00%) and PPV 98.28% (95% CI 95.91-100.00%) using discharge-record diagnosis; rheumatoid arthritis followed with sensitivity 100.00% and PPV 76.92%.

### How were incident cases defined for chart-review validation?

Only incident cases were validated: patients admitted at initial diagnosis, or admitted within one month after an outpatient diagnosis, with a one-year washout period; non-hospitalized patients were excluded for insufficient validation data.

### Which patients were excluded from the cohort?

Residents with a missing health record registration date in YRHIP or a missing unique personal identification code were excluded; only permanent residents (residing in the area more than six months and registered in the YRHIP EHR) with a diagnosis of one of the five diseases during January 2010 to June 2021 were included.

### Why did the type 1 diabetes discharge 'E10 & diabetic ketoacidosis' algorithm get rejected?

It had the highest sensitivity (86.36%, 95% CI 76.22-96.50%) but a PPV of only 17.43% (95% CI 12.4-22.47%), far below the 70% screening threshold, so it was excluded from the final algorithm.

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `knowledge graph reasoning` · `Development and validation of identification algorithms for five autoimmune diseases using electronic health records (YRHIP, China)` · `medical/rheumatologic/autoimmune disease` · `research article` · `PMID 40276516` · `10.3389/fimmu.2025.1541203` · `computable phenotype` · `ICD-10 code` · `electronic health records` · `positive predictive value` · `sensitivity` · `autoimmune disease` · `Hashimoto's thyroiditis` · `inflammatory bowel disease` · `primary immune thrombocytopenia` · `rheumatoid arthritis` · `type 1 diabetes` · `YRHIP` · `chart review adjudication` · `misclassification bias` · `icd10 code` · `diagnostic term present` · `diagnostic record channel` · `diagnostic record count` · `diagnostic channel breadth` · `case ascertainment status` · `adjudication verdict` · `clinical exclusion alert` · `algorithm performance finding`
