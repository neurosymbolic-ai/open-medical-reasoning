<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: bd494cf3-3776-3796-b20d-5617ce4e4d6a | SPDX-FileCopyrightText: 2022 Sungdam Han, Minkook Son, Byungjin Choi et al.. Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model. BioMed Research International (2022). DOI: 10.1155/2021/5504873. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Sungdam Han, Minkook Son, Byungjin Choi et al.. Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model. BioMed Research International (2022). DOI: 10.1155/2021/5504873. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.provenance.ypipe -->

# Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.knowledgemodule.ypipe) [![Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d/) [![Download YPipe Free for macOS, Windows, and Linux](https://img.shields.io/badge/Download_YPipe-macOS_%C2%B7_Win_%C2%B7_Linux-C7123A?style=for-the-badge&logo=download&logoColor=white)](https://ypipe.com/download)

This repository directory contains the machine-verifiable **neuro-symbolic AI** symbolization of **Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model** (_BioMed Research International_, 2022, PMID: [34853790](https://pubmed.ncbi.nlm.nih.gov/34853790/), DOI: [10.1155/2021/5504873](https://doi.org/10.1155/2021/5504873)), packaged as an executable KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models with deterministic symbolic rules, half-open parameter ranges, algebraic formulas, and RDF/SKOS ontology triples so domain thresholds execute with zero arithmetic or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published literature, guidelines, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain symbolization errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on this module for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified, licensed professional. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

**KnowledgeModuleID:** `bd494cf3-3776-3796-b20d-5617ce4e4d6a` · **Slug:** `ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d` · **Domain:** `medical/renal/chronic_kidney_disease` · **Document Type:** `research_article` · **PMID:** [34853790](https://pubmed.ncbi.nlm.nih.gov/34853790/) · **DOI:** [10.1155/2021/5504873](https://doi.org/10.1155/2021/5504873) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `draft` · **Extracted:** `2026-12-24T10:31:47.389944962Z` (v2.0.0)

- **Domains:** `medical/renal/chronic_kidney_disease` · `medical/endocrine/mineral_and_bone_disorder` · `medical/pharmacy_specialty/drug_therapy_monitoring`
- **Domain Classifications:** **schemaOrg:** `https://schema.org/Renal`, `https://schema.org/Endocrine`, `https://schema.org/PharmacySpecialty`, `https://schema.org/Musculoskeletal` · **mesh:** `http://id.nlm.nih.gov/mesh/D012080`
- **Keywords:** `CKD-MBD` · `phosphate binder` · `vitamin D receptor activator` · `cinacalcet` · `parathyroid hormone` · `serum calcium` · `serum phosphate` · `eGFR` · `OMOP CDM` · `KDIGO guidelines` · `prescription trends` · `corrected calcium`

> Retrospective CKD-MBD medication trend study (2008–2019, 3 Korean hospitals, OMOP CDM): calcium 8.6–10.2 mg/dL, phosphate 2.5–4.5 mg/dL, iPTH 130–600 pg/mL targets; aluminium hydroxide use eliminated; VDRA use increased annually.

Retrospective observational study analyzing CKD-MBD medication prescription patterns across three Korean tertiary university hospitals (2008–2019) using OMOP CDM v5.3. Evaluates trends in calcium-containing phosphate binders, non-calcium-containing phosphate binders, aluminium hydroxide, vitamin D receptor activators (VDRA), and cinacalcet against KDIGO 2017 target ranges for serum calcium (8.6–10.2 mg/dL), phosphate (2.5–4.5 mg/dL), and iPTH (130–600 pg/mL). Demonstrates declining overall CKD-MBD medication use, disappearance of aluminium hydroxide, and increasing VDRA use, while mean serologic markers remained within target ranges throughout the study period.

## Run & Reproduce Locally

This neuro-symbolic AI study and its underlying knowledge module are indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d/)** to inspect the hosted study overview, neuro-symbolic reasoning trace, and benchmark reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending data to external cloud APIs.
- **Download YPipe (Free Community Edition):** Install **[YPipe for macOS, Windows, or Linux](https://ypipe.com/download)** to evaluate inputs 100% locally.
- **Connect Claude, ChatGPT, Cursor & AI Agents (MCP):** Inspect `knowledgemodule: "ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d"` via **[YPipe MCP Server (`https://ypipe.com/mcp`)](https://ypipe.com/mcp/)** (`ypipe_inspect_module`), and upgrade your `"ypipe"` MCP URL in-place to `http://127.0.0.1:12000/mcp` once YPipe is running locally for full deterministic `ypipe_evaluate` execution.

### Verification Summary

- **Verification Gate:** **FAILED** (`35/35` simulation tests passed · `932` ontology triples · `78` symbolic rules)

## Neuro-Symbolic AI Execution in YPipe

This 12-year retrospective study across three Korean tertiary hospitals used OMOP CDM v5.3 to characterize CKD-MBD medication trends in adults initially diagnosed with CKD. Overall CKD-MBD medication prescription proportions declined yearly regardless of hospital or CKD stage, aluminium hydroxide use disappeared, and VDRA use increased annually, yet mean serum calcium, phosphate, and iPTH values remained within KDIGO-recommended target ranges throughout the observation period.

Unlike prompt-only RAG pipelines that approximate numeric cutoffs and multi-condition exclusions with token probabilities, **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Neural Perception (`800M–32B` Local Models):** Extracts structured parameter values and canonical entity synonyms from unstructured notes, documents, or conversation turns.
2. **Deterministic Symbolic Reasoning (`YPipe Manifold Engine`):** Evaluates deterministic formulas, half-open `[min, max)` parameter ranges, RDF/SKOS class hierarchies (`.triples.ypipe`), and prioritized `CoreRule` logic (`.rules.ypipe`) with verbatim `[module/ruleId]` evidence provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Runs locally or on-premise inside **YAgent** conversational agents and **SmartPipes** visual workflows with full **GDPR** and **EU AI Act** data sovereignty — zero sensitive data leaves your infrastructure.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - uri: "./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d/ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.knowledgemodule.ypipe"
      version: "latest"
```

Download **[YPipe Free (macOS, Windows, Linux)](https://ypipe.com/download)** or connect your AI assistant via the **[YPipe MCP Server](https://ypipe.com/mcp/)** (`https://ypipe.com/mcp` → local `http://127.0.0.1:12000/mcp`).

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.knowledgemodule.ypipe` loaded to test deterministic rule firing and verbatim source citations:

### 1. Classify Ckd Stage

```text
Evaluate patient with egfr 11.2 mL/min/1.73m², age 65 years, hospital id hospital a, cohort year 2015, dialysis status none, ckd stage stage 5, serum calcium 9.1 mg/dL, serum phosphate 4.8 mg/dL, intact pth 320 pg/mL, observation period days 365 days.
```

### 2. Route Phosphate Binder Selection

```text
Evaluate patient with egfr 22 mL/min/1.73m², serum calcium 8.9 mg/dL, serum albumin 3.9 g/dL, serum phosphate 4.8 mg/dL, intact pth 350 pg/mL, ckd stage stage 4, dialysis status none, age 63 years, cohort year 2010, hospital id hospital a, prior binder use aluminium hydroxide, no prior vdra use, no prior cinacalcet use, observation period days 365 days.
```

### 3. Classify Ckd Stage — No Egfr Measurement Near Index Date

```text
A 58-year-old male patient received an initial CKD diagnosis coded as ICD-10 N18.3 at Hospital A in 2016. However, no eGFR measurement was recorded within the 30-day window before or after the index date due to a gap in laboratory ordering during his hospitalization. The clinical team needs to determine whether this patient can be included in the CKD stage subclassification analysis for CKD-MBD medication pattern evaluation.
```

### 4. Classify Ckd Stage — Excluded No Egfr For Staging

```text
Evaluate patient with egfr 72 mL/min/1.73m², age 45 years, hospital id hospital a, cohort year 2019.
```

## Parameters, Ranges & Deterministic Formulas

| Parameter | Type & Unit | Ranges / Enum / Formula | Description |
| --- | --- | --- | --- |
| `egfr` | number (mL/min/1.73m²) | `stage_5_or_eskd`: [0.0, 15.0), `stage_4`: [15.0, 30.0), `stage_3b`: [30.0, 45.0), `stage_3a`: [45.0, 60.0), `normal_or_mild_reduction`: [60.0, 200.0); Enum: `stage_5_or_eskd`, `stage_4`, `stage_3b`, `stage_3a`, `normal_or_mild_reduction` | Estimated glomerular filtration rate calculated using the Modification of Diet in Renal Disease (MDRD) equation; must be measured within 30 days before or after the CKD index date for reliable staging. |
| `serum_calcium` | number (mg/dL) | `low`: [0.0, 8.6), `target`: [8.6, 10.2), `elevated`: [10.2, 25.0); Enum: `low`, `target`, `elevated` | Measured total serum calcium concentration; must be corrected for albumin when serum albumin is below 4.0 g/dL. Target range per 2017 KDIGO guidelines and Korean multicentre study: [8.6, 10.2) mg/dL. |
| `corrected_calcium` | number (mg/dL) | Formula: `serum_calcium + 0.8 * (4.0 - serum_albumin)`; `low`: [0.0, 8.6), `target`: [8.6, 10.2), `elevated`: [10.2, 25.0); Enum: `low`, `target`, `elevated` | Albumin-corrected serum calcium value used when serum albumin is below 4.0 g/dL. Calculated using Equation (1) from Section 2.5. |
| `serum_phosphate` | number (mg/dL) | `low`: [0.0, 2.5), `target`: [2.5, 4.5), `elevated`: [4.5, 25.0); Enum: `low`, `target`, `elevated` | Measured serum inorganic phosphate concentration. Target range per 2017 KDIGO guidelines and Korean multicentre study: [2.5, 4.5) mg/dL. |
| `serum_albumin` | number (g/dL) | `below_correction_threshold`: [0.0, 4.0), `normal`: [4.0, 10.0); Enum: `below_correction_threshold`, `normal` | Serum albumin level used to calculate corrected calcium when below 4.0 g/dL. Threshold for triggering correction: <4.0 g/dL. |
| `intact_pth` | number (pg/mL) | `low`: [0.0, 130.0), `target`: [130.0, 600.0), `elevated`: [600.0, 5000.0), `target_figure4`: [100.0, 300.0), `intermediate_study_wide`: [300.0, 600.0); Enum: `low`, `target`, `elevated`, `target_figure4`, `intermediate_study_wide` | Intact parathyroid hormone concentration measured by second-generation PTH assay. Target range per 2017 KDIGO guidelines and Korean multicentre study: [130, 600) pg/mL. |
| `calcium_phosphate_product` | number (mg²/dL²) | Formula: `serum_calcium * serum_phosphate`; `at_target`: [0.0, 55.0), `above_target`: [55.0, 200.0); Enum: `at_target`, `above_target` | Product of serum calcium and serum phosphate concentrations. Target <55 mg²/dL² per study Figure 4 caption. |
| `ckd_stage` | string | Enum: `stage_3`, `stage_4`, `stage_5`, `eskd_dialysis` | Chronic kidney disease stage classified by eGFR-derived category or SNOMED diagnosis code; governs subsequent CKD-MBD treatment strategy selection. |
| `dialysis_status` | string | Enum: `none`, `hemodialysis`, `peritoneal_dialysis` | Current dialysis modality status for the patient; ESKD patients with dialysis are subclassified for separate analysis. |
| `age` | number (years) | `excluded_under_20`: [0.0, 20.0), `eligible_adult`: [20.0, 200.0); Enum: `excluded_under_20`, `eligible_adult` | Patient age in years at CKD index date; study population restricted to adults ≥ 20 years. |
| `observation_period_days` | number (days) | — | Fixed observation window for each cohort year; set to 365 days in this study. |
| `cohort_year` | number | — | Calendar year of patient enrollment in the annual cohort (2008–2019 in this study). |
| `hospital_id` | string | Enum: `hospital_a`, `hospital_b`, `hospital_c` | Identifier for the contributing tertiary university hospital database (A, B, or C). |
| `prior_binder_use` | string | Enum: `none`, `calcium_containing`, `noncalcium_containing`, `aluminium_hydroxide` | Most recent phosphate binder class prescribed before current decision point, used to track treatment pathway sequencing. |
| `prior_vdra_use` | boolean | — | Whether the patient has previously been prescribed a vitamin D receptor activator. |
| `prior_cinacalcet_use` | boolean | — | Whether the patient has previously been prescribed cinacalcet. |
| `baseline_comorbidity_profile` | string | Enum: `low_cci`, `moderate_cci`, `high_cci` | Summary of relevant comorbidities including diabetes, hypertension, cerebrovascular disease, and Charlson comorbidity index category calculated before the start of the follow-up period. |

## Extracted Symbolic Rules & Evidence Provenance

- **`single_test_insufficient_for_treatment_decision`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = single_test_insufficient_for_decision`
  - _Section:_ 1. Introduction
  > "They suggested that treatment should not be decided based on the results of a single test but should be determined based on results of regular measurements."
- **`single_test_blocks_binder_selection_verdict`** (`CONSTRAINT`, priority `30`) → `phosphate_binder_recommendation = deferred_pending_repeat_measurements`
  - _Section:_ 1. Introduction
  > "They suggested that treatment should not be decided based on the results of a single test but should be determined based on results of regular measurements."
- **`single_test_blocks_vdra_cinacalcet_selection_verdict`** (`CONSTRAINT`, priority `30`) → `vdra_cinacalcet_recommendation = deferred_pending_repeat_measurements`
  - _Section:_ 1. Introduction
  > "They suggested that treatment should not be decided based on the results of a single test but should be determined based on results of regular measurements."
- **`kdigo_limit_calcium_binder_ckd_stages_3a_to_5`** (`NORMATIVE`, priority `18`) → `phosphate_binder_recommendation = prefer_noncalcium_containing_binder`
  - _Section:_ 1. Introduction
  > "Based on these results, the 2017 KDIGO guidelines recommended limiting the use of calcium-containing phosphate binders to control hyperphosphatemia in all adult patients at CKD stages 3a to 5 [3, 7]."
- **`kdigo_limit_calcium_binder_ckd_stage_4`** (`NORMATIVE`, priority `18`) → `phosphate_binder_recommendation = prefer_noncalcium_containing_binder`
  - _Section:_ 1. Introduction
  > "Based on these results, the 2017 KDIGO guidelines recommended limiting the use of calcium-containing phosphate binders to control hyperphosphatemia in all adult patients at CKD stages 3a to 5 [3, 7]."
- **`kdigo_limit_calcium_binder_ckd_stage_5`** (`NORMATIVE`, priority `18`) → `phosphate_binder_recommendation = prefer_noncalcium_containing_binder`
  - _Section:_ 1. Introduction
  > "Based on these results, the 2017 KDIGO guidelines recommended limiting the use of calcium-containing phosphate binders to control hyperphosphatemia in all adult patients at CKD stages 3a to 5 [3, 7]."
- **`treatment_strategy_requires_multi_marker_assessment`** (`INFERENCE`, priority `20`) → `biochemical_control_status = multi_marker_assessment_required`
  - _Section:_ 1. Introduction
  > "The guidelines also recommended that CKD-MBD treatment strategies should be determined based on calcium, phosphate, and PTH concentrations in patients with CKD stages 3a to 5."
- **`correlated_markers_require_tailored_strategy`** (`INFERENCE`, priority `20`) → `biochemical_control_status = tailored_individualized_strategy_needed`
  - _Section:_ 1. Introduction
  > "As a result of analyzing a large cohort of dialysis patients, alcium, phosphate and PTH concentrations correlate and influence each other, so a treatment strategy tailored to each patient is needed [8]."
- **`noncalcium_binder_survival_benefit_pre_dialysis`** (`NORMATIVE`, priority `17`) → `phosphate_binder_recommendation = noncalcium_binder_survival_benefit`
  - _Section:_ 1. Introduction
  > "A randomized controlled study in 2012 showed that when noncalcium-containing phosphate binders were administered to patients before dialysis, survival benefits were found compared to calcium-containing phosphate binders [5]."
- **`noncalcium_binder_reduces_arrhythmia_cv_death_hemodialysis`** (`NORMATIVE`, priority `17`) → `phosphate_binder_recommendation = noncalcium_binder_reduces_cv_death_risk`
  - _Section:_ 1. Introduction
  > "In addition, in a study conducted on hemodialysis patients, the risk of death from arrhythmia and cardiovascular disease was significantly lower in patients taking noncalcium-containing phosphate binders than in patients using calcium-containing binders [6]."
- **`ckd_mbd_syndrome_constituent_criteria`** (`AXIOM`, priority `28`) → `diagnostic_verdict = ckd_confirmed`
  - _Section:_ 1. Introduction
  > "Vascular calcifications, biochemical abnormalities, and bone abnormalities constitute the CKD-MBD syndrome."
- **`vdra_not_routine_for_abnormal_pth_alone`** (`NORMATIVE`, priority `16`) → `vdra_cinacalcet_recommendation = vdra_not_routine_consider_cinacalcet`
  - _Section:_ 1. Introduction
  > "Due to concerns about hypercalcemia and oversuppression parathyroid hormone (PTH), a synthetic vitamin D analogue (paricalcitol), a noncalcium-containing phosphate binder (sevelamer), and a calcimimetic (cinacalcet) have entered the market since 1998, 1998, and 2004, respectively."
- **`no_ckd_mbd_indication_conservative_monitoring`** (`INFERENCE`, priority `10`) → `guideline_concordance_finding = no_pharmacologic_indication_conservative_monitoring`
  - _Section:_ 1. Introduction
  > "The primary goal of our study is to find out how well the current treatment pattern is consistent with the 2017 KDIGO guidelines."
- **`age_below_20_exclusion_constraint`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = age_below_20_excluded_from_study`
  - _Section:_ 2.1. Data Source and Study Population
  > "Subjects were limited to those with age greater than or equal to 20 years."
- **`age_below_20_blocks_staging_verdict`** (`CONSTRAINT`, priority `30`) → `diagnostic_verdict = excluded_age_under_20`
  - _Section:_ 2.1. Data Source and Study Population
  > "Subjects were limited to those with age greater than or equal to 20 years."
- **`missing_egfr_near_index_date_exclusion`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = no_egfr_measurement_near_index_date`
  - _Section:_ 2.1. Data Source and Study Population
  > "we only include patients having the first diagnosis of CKD with at least one measurement of eGFR between 30 days before and 30 days after the index date"
- **`missing_egfr_blocks_staging_verdict`** (`CONSTRAINT`, priority `30`) → `ckd_stage_classification = excluded_no_egfr_for_staging`
  - _Section:_ 2.1. Data Source and Study Population
  > "we only include patients having the first diagnosis of CKD with at least one measurement of eGFR between 30 days before and 30 days after the index date"
- **`ckd_diagnosis_icd10_confirmation`** (`AXIOM`, priority `28`) → `diagnostic_verdict = ckd_confirmed`
  - _Section:_ 2.1. Data Source and Study Population
  > "The study populations included subjects initially diagnosed as CKD with any SNOMED clinical terms that matched to N18.0, N18.1, N18.2, N18.3, N18.4, N18.5, N18.9, N19, Z49, Z94.0, or Z99.2 of the ICD-10 code"
- **`egfr_mdrd_stage_5_classification`** (`COMPUTE`, priority `24`) → `ckd_stage_classification = stage_5_or_eskd`
  - _Section:_ 2.1. Data Source and Study Population
  > "The eGFR was calculated using the modification of diet in the renal disease equation [17]."
- **`egfr_mdrd_stage_4_classification`** (`COMPUTE`, priority `24`) → `ckd_stage_classification = stage_4`
  - _Section:_ 2.1. Data Source and Study Population
  > "The eGFR was calculated using the modification of diet in the renal disease equation [17]."
- **`egfr_mdrd_stage_3b_classification`** (`COMPUTE`, priority `24`) → `ckd_stage_classification = stage_3b`
  - _Section:_ 2.1. Data Source and Study Population
  > "The eGFR was calculated using the modification of diet in the renal disease equation [17]."
- **`egfr_mdrd_stage_3a_classification`** (`COMPUTE`, priority `24`) → `ckd_stage_classification = stage_3a`
  - _Section:_ 2.1. Data Source and Study Population
  > "The eGFR was calculated using the modification of diet in the renal disease equation [17]."
- **`egfr_normal_no_ckd_staging`** (`INFERENCE`, priority `20`) → `ckd_stage_classification = normal_or_mild_reduction_no_ckd_stage`
  - _Section:_ 2.1. Data Source and Study Population
  > "The eGFR was calculated using the modification of diet in the renal disease equation [17]."
- **`eskd_dialysis_subclassification`** (`AXIOM`, priority `27`) → `ckd_stage_classification = eskd_dialysis_subclassified`
  - _Section:_ 2.1. Data Source and Study Population
  > "In addition, end-stage kidney disease (ESKD) patients with dialysis were subclassified and further analyzed."
- **`ckd_mbd_medication_taxonomy_axiom`** (`AXIOM`, priority `28`) → `phosphate_binder_recommendation = calcium_containing_class_confirmed`
  - _Section:_ 2.3. CKD-MBD-Related Medications
  > "CKD-MBD-related medications were categorized as calcium-containing phosphate binder (calcium carbonate and calcium acetate), noncalcium-containing phosphate binder (sevelamer and lanthanum), aluminium hydroxide, vitamin D receptor activator (VDRA), and cinacalcet."
- **`noncalcium_binder_taxonomy_axiom`** (`AXIOM`, priority `28`) → `phosphate_binder_recommendation = noncalcium_containing_class_confirmed`
  - _Section:_ 2.3. CKD-MBD-Related Medications
  > "CKD-MBD-related medications were categorized as calcium-containing phosphate binder (calcium carbonate and calcium acetate), noncalcium-containing phosphate binder (sevelamer and lanthanum), aluminium hydroxide, vitamin D receptor activator (VDRA), and cinacalcet."
- **`aluminium_hydroxide_deprecated_constraint`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = aluminium_hydroxide_deprecated_discontinue`
  - _Section:_ 2.3. CKD-MBD-Related Medications
  > "CKD-MBD-related medications were categorized as calcium-containing phosphate binder (calcium carbonate and calcium acetate), noncalcium-containing phosphate binder (sevelamer and lanthanum), aluminium hydroxide, vitamin D receptor activator (VDRA), and cinacalcet."
- **`aluminium_hydroxide_blocks_binder_selection`** (`CONSTRAINT`, priority `30`) → `phosphate_binder_recommendation = blocked_aluminium_hydroxide_deprecated`
  - _Section:_ 2.3. CKD-MBD-Related Medications
  > "CKD-MBD-related medications were categorized as calcium-containing phosphate binder (calcium carbonate and calcium acetate), noncalcium-containing phosphate binder (sevelamer and lanthanum), aluminium hydroxide, vitamin D receptor activator (VDRA), and cinacalcet."
- **`treatment_pathway_triggered_by_any_ckd_mbd_med`** (`REACTIVE`, priority `22`) → `therapy_initiated = true`
  - _Section:_ 2.4. Open-Source Treatment Pathway
  > "If one CKD patient has at least one CKD-MBD-related medication, this patient is included in the group of persons with the treatment pathway."
- **`no_treatment_pathway_conservative_monitoring`** (`INFERENCE`, priority `10`) → `therapy_initiated = false`
  - _Section:_ 2.4. Open-Source Treatment Pathway
  > "Conversely, the other CKD patient has no CKD-MBD-related medications; this patient is included in the group of persons without the treatment pathway."
- **`observation_period_fixed_365_days`** (`AXIOM`, priority `26`) → `serologic_target_attainment = standard_365_day_observation_window`
  - _Section:_ 2.1. Data Source and Study Population
  > "new patients were categorized year to year from 2008 to 2019 with a fixed observation period of 365 days"
- **`cci_comorbidity_baseline_characterization`** (`AXIOM`, priority `25`) → `guideline_concordance_finding = cci_baseline_comorbidity_recorded`
  - _Section:_ 2.2. Characterization for Study Population
  > "the Charlson comorbidity index (CCI) was calculated based on the underlying disease, including myocardial infarction, congestive heart failure, peripheral vascular disease, cerebrovascular disease, dementia, chronic pulmonary disease, connective tissue disease, peptic ulcer, mild liver disease, diabetes with and without complications, paraplegia or hemiplegia, renal disease, any or metastatic cancer, moderate or severe liver disease, and acquired immune deficiency syndrome before the start of the follow-up period"
- **`corrected_calcium_formula_when_albumin_below_4`** (`EQUATION`, priority `23`) → `biochemical_control_status = corrected_calcium_computation_triggered`
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "Corrected calcium was calculated with albumin as Equation (1) when the albumin level was less than 4.0 g/dL."
- **`serum_calcium_target_range_kdigo_2017`** (`COMPUTE`, priority `22`) → `biochemical_control_status = serum_calcium_within_kdigo_target`
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "Target ranges for this study were as follows: calcium, 8.6 to 10.2 mg/dL"
- **`serum_phosphate_target_range_kdigo_2017`** (`COMPUTE`, priority `22`) → `biochemical_control_status = serum_phosphate_within_kdigo_target`
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "serum phosphate, 2.5 to 4.5 mg/dL"
- **`intact_pth_target_range_kdigo_2017`** (`COMPUTE`, priority `22`) → `biochemical_control_status = intact_pth_within_kdigo_target`
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "iPTH, 130 to 600 pg/mL. These were recommended by the 2017 CKD-MBD KDIGO guidelines and a multicentre study in Korea"
- **`final_lab_values_extracted_for_ckd_stage_5`** (`INFERENCE`, priority `20`) → `biochemical_control_status = final_lab_values_extracted_for_staging`
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "Final laboratory values of calcium, phosphate, albumin, and iPTH within the follow-up period for CKD stage 5 patients were extracted."
- **`statistical_significance_threshold_p_005`** (`AXIOM`, priority `26`) → `guideline_concordance_finding = trend_significance_threshold_p_lt_005`
  - _Section:_ 2.6. Analytical and Statistical Methods
  > "The p value < 0.05 was considered statistically significant."
- **`ckd_mbd_prescription_decline_yearly_all_hospitals`** (`REACTIVE`, priority `21`) → `guideline_concordance_finding = ckd_mbd_prescription_declined_yearly_all_hospitals`
  - _Section:_ 3.2. Yearly CKD-MBD Medication Prescription Pattern in CKD Patients from Three Different Hospitals
  > "Although proportions of CKD-MBD medication prescriptions were different among the three hospitals, these proportions decreased yearly (all p for trend <0.05)."
- **`calcium_binder_pct_decreased_dramatically_2008_2019`** (`NORMATIVE`, priority `17`) → `phosphate_binder_recommendation = calcium_binder_use_declining_significantly`
  - _Section:_ 3.2. Yearly CKD-MBD Medication Prescription Pattern in CKD Patients from Three Different Hospitals
  > "the percentage of calcium-containing phosphate binder decreased dramatically from 2008 to 2019 (all p for tend <0.05)"
- **`noncalcium_binder_pct_increased_from_2018`** (`NORMATIVE`, priority `17`) → `phosphate_binder_recommendation = noncalcium_binder_use_increasing_gradually`
  - _Section:_ 3.2. Yearly CKD-MBD Medication Prescription Pattern in CKD Patients from Three Different Hospitals
  > "while the percentage for noncalcium-containing phosphate binder increased gradually from 2018"
- **`vdra_use_increased_annually_all_settings`** (`NORMATIVE`, priority `17`) → `vdra_cinacalcet_recommendation = vdra_use_increasing_annually_observed`
  - _Section:_ 3.2. Yearly CKD-MBD Medication Prescription Pattern in CKD Patients from Three Different Hospitals
  > "The use of aluminum hydroxide disappeared steadily while the use of VDRA increased annually (all p for trend < 0.05)."
- **`ckd_mbd_prescription_declined_by_ckd_stage`** (`REACTIVE`, priority `21`) → `guideline_concordance_finding = prescription_declined_28pct_stage_3`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "Proportions of CKD-MBD medication prescriptions decreased yearly regardless of CKD stage (all p for trend <0.05). In particular, reduced fractions of prescriptions from 2008 to 2019 were as follows: 28% for CKD stage 3"
- **`ckd_mbd_prescription_declined_stage_4`** (`REACTIVE`, priority `21`) → `guideline_concordance_finding = prescription_declined_17pct_stage_4`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "reduced fractions of prescriptions from 2008 to 2019 were as follows: 28% for CKD stage 3, 17% for CKD stage 4, and 14% for CKD stage 5"
- **`ckd_mbd_prescription_declined_stage_5`** (`REACTIVE`, priority `21`) → `guideline_concordance_finding = prescription_declined_14pct_stage_5`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "reduced fractions of prescriptions from 2008 to 2019 were as follows: 28% for CKD stage 3, 17% for CKD stage 4, and 14% for CKD stage 5"
- **`calcium_binder_stage_3_near_zero_2019`** (`NORMATIVE`, priority `17`) → `phosphate_binder_recommendation = calcium_binder_stage_3_minimal_use_2019`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "For CKD stage 3, the percentage of calcium-containing phosphate binder was 1.4% in 2019."
- **`calcium_binder_stages_4_5_trend_nonsignificant`** (`NORMATIVE`, priority `16`) → `phosphate_binder_recommendation = calcium_binder_decline_nonsignificant_stages_4_5`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "For CKD stages 4 and 5, percentages of calcium-containing phosphate binder tended to decrease over time but were statically nonsignificant (p for trend = 0.50 and 0.08, respectively)."
- **`vdra_increase_confirmed_ckd_stage_5`** (`NORMATIVE`, priority `17`) → `vdra_cinacalcet_recommendation = vdra_use_increased_significantly_stage_5`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "The use of aluminum hydroxide disappeared while the use of VDRA increased over time for those with CKD stage 5 (all p for trend < 0.05)."
- **`eskd_dialysis_prescription_decreased_2008_2019`** (`REACTIVE`, priority `21`) → `serologic_target_attainment = eskd_dialysis_prescription_decreased_over_time`
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "The proportion for CKD-MBD medication in ESKD patients with dialysis also decreased from 2008 to 2019."
- **`baseline_comorbidity_differences_across_hospitals`** (`INFERENCE`, priority `20`) → `guideline_concordance_finding = baseline_comorbidity_differs_across_hospitals`
  - _Section:_ 3.1. Baseline Characteristics of Subjects
  > "Overall, there were significant differences in baseline characteristics from three different hospitals except for sex."
- **`no_biochemical_target_assessment_non_stage5`** (`INFERENCE`, priority `10`) → `biochemical_control_status = lab_extraction_not_specified_for_non_stage5`
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "Final laboratory values of calcium, phosphate, albumin, and iPTH within the follow-up period for CKD stage 5 patients were extracted."
- **`proc_ckd_stage5_biochemical_assessment`** (`PROCEDURAL`, priority `22`)
  - _Section:_ 2.5. Calcium, Phosphate, and Parathyroid Hormone
  > "Final laboratory values of calcium, phosphate, albumin, and iPTH within the follow-up period for CKD stage 5 patients were extracted. Corrected calcium was calculated with albumin as Equation (1) when the albumin level was less than 4.0 g/dL. Target ranges for this study were as follows: calcium, 8.6 to 10.2 mg/dL; serum phosphate, 2.5 to 4.5 mg/dL; and iPTH, 130 to 600 pg/mL."
- **`proc_ckd_stage_prescription_pattern_evaluation`** (`PROCEDURAL`, priority `21`)
  - _Section:_ 3.3. Yearly CKD-MBD Medication Prescription Pattern for CKD Patients according to CKD Stage
  > "Proportions of CKD-MBD medication prescriptions decreased yearly regardless of CKD stage (all p for trend <0.05). In particular, reduced fractions of prescriptions from 2008 to 2019 were as follows: 28% for CKD stage 3, 17% for CKD stage 4, and 14% for CKD stage 5."
- **`noncalcium_binder_first_prescription_shift_2019`** (`NORMATIVE`, priority `17`) → `phosphate_binder_recommendation = noncalcium_binder_preferred_as_first_line`
  - _Section:_ 3.4. Treatment Pathway for CKD-MBD Medication according to CKD Stage
  > "In particular, the prescription of the noncalcium-containing phosphate binder appeared as a secondary or tertiary prescription in 2008 but appeared increasingly as the first prescription in 2019."
- **`cap_product_mean_range_ckd_stage5_hospital_a`** (`COMPUTE`, priority `22`) → `biochemical_control_status = ca_p_product_mean_32_to_35_mg2_dl2`
  - _Section:_ 3.5. CKD-MBD-Related Serologic Markers of CKD Stage 5 Patients in Hospital A
  > "Mean values of calcium×phosphate product were 32.3 to 34.8 mg/dL (standard deviation (SD) 5.7 to 7.0)."
- **`ipth_mean_range_ckd_stage5_hospital_a`** (`COMPUTE`, priority `22`) → `biochemical_control_status = ipth_mean_119_to_198_pg_ml`
  - _Section:_ 3.5. CKD-MBD-Related Serologic Markers of CKD Stage 5 Patients in Hospital A
  > "Mean values of iPTH were 119.1 to 198.3 pg/mL (SD 72.5 to 295.2)."
- **`target_attainment_proportion_stable_no_significant_change`** (`REACTIVE`, priority `21`) → `serologic_target_attainment = target_attainment_proportion_stable_44_to_48_pct`
  - _Section:_ 3.5. CKD-MBD-Related Serologic Markers of CKD Stage 5 Patients in Hospital A
  > "The proportion of the population within the target value ranged from 44.0% to 48.1%, showing no significant change from 2008 to 2019 (p for trend > 0.05)."
- **`phosphate_restriction_diet_kdigo_endorsed`** (`NORMATIVE`, priority `17`) → `management_pathway = phosphate_restriction_diet_recommended`
  - _Section:_ 4. Discussion (Part 1/2)
  > "Despite some limitations, the KDIGO 2017 phosphate restriction diet is useful for treating hyperphosphatemia."
- **`nhi_coverage_noncalcium_binder_eskd_only`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = nhi_noncalcium_binder_not_covered_non_eskd`
  - _Section:_ 4. Discussion (Part 1/2)
  > "For CKD-BMD prescription, although the NIH covers the use of noncalcium-containing phosphate binder to only ESKD patients as shown in the results of this study, the proportion of those using noncalcium-containing phosphate binder is gradually increasing at all CKD stages."
- **`nhi_noncalcium_binder_coverage_limit_blocks_recommendation`** (`CONSTRAINT`, priority `30`) → `phosphate_binder_recommendation = noncalcium_binder_nhi_coverage_limited_eskd_only`
  - _Section:_ 4. Discussion (Part 1/2)
  > "In 2018, the NIH relaxed the insurance coverage for noncalcium-containing phosphate binder. However, it still limited the treatment target to ESKD patients."
- **`aluminium_hydroxide_osteomalacia_encephalopathy_rationale`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = aluminium_hydroxide_osteomalacia_encephalopathy_risk`
  - _Section:_ 4. Discussion (Part 1/2)
  > "Long-term use of aluminum hydroxide is known to be associated with side effects such as osteomalacia and encephalopathy caused by aluminum."
- **`early_detection_inflates_denominator_no_treatment_needed`** (`INFERENCE`, priority `20`) → `guideline_concordance_finding = early_screening_includes_patients_not_needing_mbd_tx`
  - _Section:_ 4. Discussion (Part 1/2)
  > "About 15% of newly increased patients with CKD were treated at tertiary university hospitals [25]. Among them, the patients who did not need CKD-MBD treatment were included, which might have led to our study results."
- **`evidence_based_medicine_reduced_unnecessary_prescriptions`** (`NORMATIVE`, priority `16`) → `guideline_concordance_finding = unnecessary_ckd_mbd_prescriptions_reduced_post_guideline`
  - _Section:_ 4. Discussion (Part 1/2)
  > "Third, in 2009 and 2017, the KDIGO CKD-MBD guideline was published [3, 4]. It was thought that the use of unnecessary prescription for CKD-MBD was reduced through evidence-based medicine."
- **`physicians_follow_kdigo_despite_insurance_constraints`** (`NORMATIVE`, priority `16`) → `guideline_concordance_finding = physicians_follow_kdigo_over_insurance_limits`
  - _Section:_ 4. Discussion (Part 1/2)
  > "This seems to be the result of physicians choosing medications according to the 2017 KDIGO CKD-MBD guidelines even if insurance issues are taken into account."
- **`serologic_markers_within_target_despite_prescription_changes`** (`INFERENCE`, priority `20`) → `serologic_target_attainment = mean_markers_within_target_despite_rx_changes`
  - _Section:_ 4. Discussion (Part 1/2)
  > "Despite these changes in prescription patterns, mean values of CKD-MBD-related serologic markers were within their target ranges and the proportion of the population within these target values was not significantly changed."
- **`no_treatment_pathway_when_no_ckd_mbd_med_prescribed`** (`INFERENCE`, priority `10`) → `phosphate_binder_recommendation = no_binder_indicated_conservative_monitoring`
  - _Section:_ 4. Discussion (Part 1/2)
  > "Among them, the patients who did not need CKD-MBD treatment were included, which might have led to our study results."
- **`proc_ckd_stage5_serologic_marker_pipeline`** (`PROCEDURAL`, priority `22`)
  - _Section:_ 3.5. CKD-MBD-Related Serologic Markers of CKD Stage 5 Patients in Hospital A
  > "To evaluate the effect of mutational trends of CKD-MBD medication, values of calcium, phosphate, calcium×phosphate, and iPTH in CKD stage 5 patients were investigated in hospital A."
- **`proc_longitudinal_serologic_trend_monitoring`** (`PROCEDURAL`, priority `21`)
  - _Section:_ 3.5. CKD-MBD-Related Serologic Markers of CKD Stage 5 Patients in Hospital A
  > "The proportion of the population within the target value ranged from 44.0% to 48.1%, showing no significant change from 2008 to 2019 (p for trend > 0.05)."
- **`pth_elevation_compensatory_hyperphosphatemia_response`** (`INFERENCE`, priority `20`) → `biochemical_control_status = pth_elevated_compensatory_to_hyperphosphatemia`
  - _Section:_ 4. Discussion (Part 2/2)
  > "PTH elevation may represent a compensatory response to hyperphosphatemia and increasing bone resistance to PTH."
- **`vdra_increased_hypercalcemia_risk_no_cv_benefit`** (`NORMATIVE`, priority `16`) → `vdra_cinacalcet_recommendation = vdra_hypercalcemia_risk_no_cv_endpoint_benefit`
  - _Section:_ 4. Discussion (Part 2/2)
  > "Moreover, in two past randomized trials of VDRA in CKD patients, the use of VDRA showed a decrease in PTH but no change in cardiovascular end points with an increased risk of hypercalcemia [29, 30]."
- **`no_sig_diff_composite_cv_events_ca_vs_nonca_binder`** (`NORMATIVE`, priority `16`) → `phosphate_binder_recommendation = no_sig_cv_difference_ca_vs_nonca_binder_recent_evidence`
  - _Section:_ 4. Discussion (Part 2/2)
  > "However, several studies have recently shown no significant difference in composite cardiovascular events between the use of calcium-containing phosphate binder and noncalcium-containing phosphate binder [33, 34]."
- **`noncalcium_binder_cost_20_to_30_times_higher`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = noncalcium_binder_cost_barrier_nhi_individual_burden`
  - _Section:_ 4. Discussion (Part 2/2)
  > "In terms of medical costs, a noncalcium-containing phosphate binder costs nearly 20–30 times more than a calcium-containing phosphate binder, which is a significant burden on both the NIH and individual patients."
- **`egfr_decline_rate_asian_ckd_small_stage_change_one_year`** (`INFERENCE`, priority `20`) → `ckd_stage_classification = stage_stable_within_one_year_observation_window`
  - _Section:_ 4. Discussion (Part 2/2)
  > "However, according to a 10-year observational study of Asian CKD patients in the past, the rate of eGFR decline in the participants was 0.36 mL/min/1.73 m2/year on average [35]. The number of patients whose CKD stage has changed over the course of one year is thought to be small."
- **`fig4_serum_calcium_target_range_stage5`** (`COMPUTE`, priority `22`) → `biochemical_control_status = serum_calcium_within_fig4_target_8_4_to_9_6`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "Figure 4: CKD-MBD-related serologic markers in patients with CKD at stage 5. Target levels: calcium, 8.4 to 9.6 mg/dL; phosphate, 2.4 to 5.0 mg/dL; Ca×P product, <55 mg2/dL2; and iPTH, 100 to 300 pg/mL."
- **`fig4_serum_phosphate_target_range_stage5`** (`COMPUTE`, priority `22`) → `biochemical_control_status = serum_phosphate_within_fig4_target_2_4_to_5_0`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "Figure 4: CKD-MBD-related serologic markers in patients with CKD at stage 5. Target levels: calcium, 8.4 to 9.6 mg/dL; phosphate, 2.4 to 5.0 mg/dL; Ca×P product, <55 mg2/dL2; and iPTH, 100 to 300 pg/mL."
- **`fig4_ca_p_product_target_below_55_stage5`** (`COMPUTE`, priority `22`) → `biochemical_control_status = ca_p_product_at_target_below_55_fig4`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "Figure 4: CKD-MBD-related serologic markers in patients with CKD at stage 5. Target levels: calcium, 8.4 to 9.6 mg/dL; phosphate, 2.4 to 5.0 mg/dL; Ca×P product, <55 mg2/dL2; and iPTH, 100 to 300 pg/mL."
- **`fig4_ipth_target_range_100_to_300_stage5`** (`COMPUTE`, priority `22`) → `biochemical_control_status = ipth_within_fig4_target_100_to_300`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "Figure 4: CKD-MBD-related serologic markers in patients with CKD at stage 5. Target levels: calcium, 8.4 to 9.6 mg/dL; phosphate, 2.4 to 5.0 mg/dL; Ca×P product, <55 mg2/dL2; and iPTH, 100 to 300 pg/mL."
- **`fig4_targets_apply_only_ckd_stage5`** (`CONSTRAINT`, priority `30`) → `biochemical_control_status = fig4_operational_targets_not_applicable_non_stage5`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "Figure 4: CKD-MBD-related serologic markers in patients with CKD at stage 5."

## Composite Entity Decompositions

- **Calcium-Containing Phosphate Binder Class Ingredients (calcium_containing_phosphate_binder)** (`1 class`)
  - **Calcium Carbonate** (`calcium_carbonate`): 1 ingredient
  - **Calcium Acetate** (`calcium_acetate`): 1 ingredient
- **Non-Calcium-Containing Phosphate Binder Class Ingredients (noncalcium_containing_phosphate_binder)** (`1 class`)
  - **Sevelamer** (`sevelamer`): 1 ingredient
  - **Lanthanum** (`lanthanum`): 1 ingredient

## Ontology, Taxonomies & Grounded Concepts

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical:nephrology:ckd_mineral_bone_disorder`** (parent: `medical:nephrology`) — Sub-specialty focused on diagnosis and management of mineral and bone disorder complications arising from chronic kidney disease, including phosphate binder therapy, VDRA, and calcimimetic use guided by KDIGO guidelines.
- **`medical/renal/chronic_kidney_disease`** (parent: `medical`) · `schema:MedicalEntity` — Specialty concerned with diagnosis and management of chronic kidney disease including CKD-MBD complications.
- **`medical/endocrine/mineral_and_bone_disorder`** (parent: `medical`) · `schema:MedicalEntity` — Specialty addressing mineral and bone disorders including CKD-MBD, hyperparathyroidism, and phosphate/calcium metabolism.
- **`medical/pharmacy_specialty/drug_therapy_monitoring`** (parent: `medical`) · `schema:MedicalEntity` — Pharmacy specialty focused on longitudinal monitoring of drug therapy patterns and prescription concordance with clinical guidelines.

### Grounded Entities (Top 25 of 71)

| Entity ID | Label | Broader (`skos:broader`) | Verified External Codes / Links |
| --- | --- | --- | --- |
| `ckd_mbd_syndrome` | Chronic Kidney Disease-Mineral and Bone Disorder | `chronic_kidney_disease` | `mesh:D012080`, `mesh:D007674`, `wd:Q1054718`, `wd:Q4941567` |
| `chronic_kidney_disease` | Chronic Kidney Disease | — | `mesh:D051436`, `mesh:D007674`, `wd:Q1054718` |
| `calcium_containing_phosphate_binder` | Calcium-Containing Phosphate Binder | — | `wd:Q23767` |
| `noncalcium_containing_phosphate_binder` | Non-Calcium-Containing Phosphate Binder | — | `wd:Q904153` |
| `aluminium_hydroxide` | Aluminium Hydroxide | `calcium_containing_phosphate_binder` | — |
| `vitamin_d_receptor_activator` | Vitamin D Receptor Activator | — | `mesh:D018167`, `wd:Q29835492` |
| `cinacalcet` | Cinacalcet | — | `mesh:D000069449`, `atc:H05BX01`, `wd:Q193978` |
| `ckd_mbd_medication_prescription` | CKD-MBD Medication Prescription | — | — |
| `serologic_marker_target_range` | Serologic Marker Target Range | — | — |
| `sevelamer` | Sevelamer | `noncalcium_containing_phosphate_binder` | `wd:Q904153` |
| `paricalcitol` | Paricalcitol | `vitamin_d_receptor_activator` | `wd:Q155746` |
| `calcitriol` | Calcitriol | `vitamin_d_receptor_activator` | `wd:Q139195` |
| `kdigo_guidelines` | KDIGO CKD-MBD Clinical Practice Guidelines | — | `mesh:D017410` |
| `parathyroid_hyperplasia_entity` | Parathyroid Hyperplasia | — | `wd:Q55780120` |
| `vascular_calcification_entity` | Vascular Calcification | — | `mesh:D061205`, `wd:Q54911504` |
| `cardiovascular_disease_ckd_context` | Cardiovascular Disease in CKD Context | — | — |
| `common_data_model` | Common Data Model | — | `mesh:D057286` |
| `calcium_carbonate` | Calcium Carbonate | `calcium_containing_phosphate_binder` | `wd:Q23767` |
| `calcium_acetate` | Calcium Acetate | `calcium_containing_phosphate_binder` | `wd:Q409251` |
| `lanthanum` | Lanthanum Carbonate | `noncalcium_containing_phosphate_binder` | `wd:Q421317` |
| `omop_cdm` | Observational Medical Outcomes Partnership Common Data Model | — | — |
| `ohdsi_network` | Observational Health Data Sciences and Informatics Network | — | — |
| `atlas_program` | ATLAS Program | — | — |
| `charlson_comorbidity_index` | Charlson Comorbidity Index | — | — |
| `snomed` | Standard Nomenclature of Medicine | — | — |

## Module Files

| File | Role |
| --- | --- |
| [`ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.knowledgemodule.ypipe`](./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.rules.ypipe`](./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.rules.ypipe) | Prioritized symbolic rules with verbatim source quotes (`kind: KnowledgeModuleRules`) |
| [`ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.triples.ypipe`](./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.triples.ypipe) | RDF4J-validated SKOS/Schema.org ontology entities & `CoreRelation` mappings (`kind: KnowledgeModuleTriples`) |
| [`structureddetails.md`](./structureddetails.md) | Structured human-readable index table of identifiers (PMID/DOI), domains, keywords, thresholds, diagnoses & direct `.rules.ypipe` links |
| [`ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.provenance.ypipe`](./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.provenance.ypipe) | Machine-readable licensing, citation & multi-source acquisition provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim SPDX / custom license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Acquisition Sources

- **Required Source Attribution:** Sungdam Han, Minkook Son, Byungjin Choi et al.. Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model. BioMed Research International (2022). DOI: 10.1155/2021/5504873. License: CC-BY-4.0
- **Source Institutions:** [Ajou University](https://ror.org/03tzb2h73) (Suwon, Gyeonggi-do, South Korea) · [Gwangju Institute of Science and Technology](https://ror.org/024kbgz78) (Gwangju, South Korea) · [Hallym University](https://ror.org/03sbhge02) (Chuncheon, Gangwon-do, South Korea) · [Kangdong Sacred Heart Hospital](https://ror.org/05mx1gf76) (Seoul, South Korea) · [Wonkwang University Hospital](https://ror.org/0183m5185) (Iksan, Jeollabuk-do, South Korea) · [Wonkwang University](https://ror.org/006776986) (Iksan, Jeollabuk-do, South Korea)
- **Study Location:** Suwon, Gyeonggi-do, South Korea
- **Origin Study Language:** `en`
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.provenance.ypipe`](./ckd-mbd-medication-trends-ohdsi-cdm-ef5013ea5d.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the original source(s). No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by the original authors, medical societies, standards bodies, or publishers is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Automated neuro-symbolic clinical symbolization provided "AS IS" without warranty of any kind; may contain extraction, formula, or threshold errors. Never use for patient diagnosis or treatment without independent verification against the primary clinical guideline by a qualified, licensed clinician.
- **Governance & Review Status:** `draft`
- **Software / Spec Versions:** OMOP CDM v5.3, R 4.1.0
- **Jurisdiction:** South Korea
- **Automated Extraction Provenance:** YPipe KnowledgeModule Extractor `v2.0.0` — model `qwen4-35b-a3b` (provider: `alibaba-cloud`)

### Acquisition Sources

- **NCBI PubMed E-utilities** (`bibliographic_metadata_and_abstract`): https://pubmed.ncbi.nlm.nih.gov/34853790/
- **NCBI PubMed Central (JATS XML)** (`full_text_jats`): https://pmc.ncbi.nlm.nih.gov/articles/PMC8629641/
- **OpenAlex Works API** (`citation_and_license_enrichment`): https://openalex.org/W3216594505

## Frequently Asked Questions

### What are the KDIGO 2017 target ranges for serum calcium, phosphate, and iPTH used in this CKD-MBD study?

The study defines target ranges as serum calcium 8.6–10.2 mg/dL, serum phosphate 2.5–4.5 mg/dL, and iPTH 130–600 pg/mL, based on the 2017 KDIGO CKD-MBD guidelines and a Korean multicentre study. Figure 4 reports slightly different operational targets: calcium 8.4–9.6 mg/dL, phosphate 2.4–5.0 mg/dL, Ca×P product <55 mg²/dL², and iPTH 100–300 pg/mL.

### How is corrected calcium calculated when albumin is below 4.0 g/dL?

Corrected calcium = serum_calcium + 0.8 × (4.0 − serum_albumin), applied when serum albumin is less than 4.0 g/dL.

### Why was aluminium hydroxide use discontinued in CKD-MBD management?

Aluminium hydroxide was deprecated due to risks of aluminum-related osteomalacia and encephalopathy from long-term use. Its prescription steadily decreased and disappeared entirely by the end of the study period across all hospitals and CKD stages.

### What inclusion criteria defined the CKD study population?

Patients must be ≥20 years old, have an initial CKD diagnosis (ICD-10 N18.0–N18.9, N19, Z49, Z94.0, or Z99.2), and have at least one eGFR measurement within 30 days before or after the index date. Patients without any eGFR measurement near the index date were excluded from CKD-stage subclassification analyses.

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `knowledge graph reasoning` · `Characterization of Medication Trends for Chronic Kidney Disease: Mineral and Bone Disorder Treatment Using Electronic Health Record-Based Common Data Model` · `medical/renal/chronic kidney disease` · `research article` · `PMID 34853790` · `10.1155/2021/5504873` · `CKD-MBD` · `phosphate binder` · `vitamin D receptor activator` · `cinacalcet` · `parathyroid hormone` · `serum calcium` · `serum phosphate` · `eGFR` · `OMOP CDM` · `KDIGO guidelines` · `prescription trends` · `corrected calcium` · `egfr` · `serum albumin` · `intact pth` · `diagnostic verdict` · `ckd stage classification` · `biochemical control status` · `clinical exclusion alert`
