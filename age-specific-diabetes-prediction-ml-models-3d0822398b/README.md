<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 9b25bcab-6b7e-3ad3-b252-abd1c2533ded | SPDX-FileCopyrightText: 2026 Shigehiro Karashima, Haruka Nishida, Yu Ishikawa et al.. Development and validation of Age-Specific algorithms for diabetes prediction. Endocrine (2026). DOI: 10.1007/s12020-025-04428-z. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Shigehiro Karashima, Haruka Nishida, Yu Ishikawa et al.. Development and validation of Age-Specific algorithms for diabetes prediction. Endocrine (2026). DOI: 10.1007/s12020-025-04428-z. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./age-specific-diabetes-prediction-ml-models-3d0822398b.provenance.ypipe -->

# Development and validation of age-specific algorithms for diabetes prediction — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Development and validation of age-specific algorithms for diabetes prediction locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/age-specific-diabetes-prediction-ml-models-3d0822398b/age-specific-diabetes-prediction-ml-models-3d0822398b.knowledgemodule.ypipe) [![Development and validation of age-specific algorithms for diabetes prediction — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/age-specific-diabetes-prediction-ml-models-3d0822398b/) [![Download YPipe Free for macOS, Windows, and Linux](https://img.shields.io/badge/Download_YPipe-macOS_%C2%B7_Win_%C2%B7_Linux-C7123A?style=for-the-badge&logo=download&logoColor=white)](https://ypipe.com/download)

This repository directory contains the machine-verifiable **neuro-symbolic AI** symbolization of **Development and validation of age-specific algorithms for diabetes prediction** (_Endocrine_, 2026, PMID: [40986258](https://pubmed.ncbi.nlm.nih.gov/40986258/), DOI: [10.1007/s12020-025-04428-z](https://doi.org/10.1007/s12020-025-04428-z)), packaged as an executable KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models with deterministic symbolic rules, half-open parameter ranges, algebraic formulas, and RDF/SKOS ontology triples so domain thresholds execute with zero arithmetic or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published literature, guidelines, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain symbolization errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on this module for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified, licensed professional. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

**KnowledgeModuleID:** `9b25bcab-6b7e-3ad3-b252-abd1c2533ded` · **Slug:** `age-specific-diabetes-prediction-ml-models-3d0822398b` · **Domain:** `medical/endocrine/diabetes_mellitus` · **Document Type:** `research_article` · **PMID:** [40986258](https://pubmed.ncbi.nlm.nih.gov/40986258/) · **DOI:** [10.1007/s12020-025-04428-z](https://doi.org/10.1007/s12020-025-04428-z) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `auto_reviewed` · **Extracted:** `2027-01-01T10:22:10.130458126Z` (v2.0.0)

- **Domains:** `medical/endocrine/diabetes_mellitus` · `medical/informatics/predictive_modeling` · `medical/public_health/epidemiology/screening` · `medical/preventive_medicine/health_checkup`
- **Domain Classifications:** **schemaOrg:** `https://schema.org/Endocrine`, `https://schema.org/PublicHealth` · **mesh:** `http://id.nlm.nih.gov/mesh/D003920`, `http://id.nlm.nih.gov/mesh/D000465`
- **Keywords:** `diabetes prediction` · `age-specific model` · `Light Gradient Boosting Machine` · `TabNet` · `variational autoencoder` · `isolation forest` · `class imbalance` · `HbA1c` · `fasting plasma glucose` · `external validation` · `area under the curve` · `health checkup screening`

> Age-specific ML diabetes prediction: LGBM AUC 0.911 in the 50s-60s, IF best in the 40s; all-age model wins 40s-60s externally, age-specific wins 70s and 80+.

Cross-sectional observational study of 489,073 Kanazawa City and 31,923 Hakui City health check-up participants aged 40 years and older, modeling diabetes mellitus (DM) onset within three years. Residents already diagnosed or treated for DM are excluded using verbatim criteria (HbA1c >= 6.5%, fasting blood glucose >= 126 mg/dL, self-reported diabetes history, or use of oral hypoglycemic agents, insulin, or GLP-1 agonists). Four algorithms - Light Gradient Boosting Machine (LGBM), TabNet, Variational Autoencoder (VAE), and Isolation Forest (IF) - were compared as all-age and age-specific models; LGBM reached AUC 0.911 (sensitivity 0.790, specificity 0.871) in the 50-59 group and AUC 0.911 (sensitivity 0.821, specificity 0.877) in the 60-69 group internally, while IF performed best in the 40s. External validation showed the all-age LGBM model had higher AUC in the 40s, 50s, and 60s, whereas age-specific LGBM models were superior in the 70s and >= 80 years.

## Run & Reproduce Locally

This neuro-symbolic AI study and its underlying knowledge module are indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/age-specific-diabetes-prediction-ml-models-3d0822398b/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Development and validation of age-specific algorithms for diabetes prediction on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/age-specific-diabetes-prediction-ml-models-3d0822398b/)** to inspect the hosted study overview, neuro-symbolic reasoning trace, and benchmark reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Development and validation of age-specific algorithms for diabetes prediction locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/age-specific-diabetes-prediction-ml-models-3d0822398b/age-specific-diabetes-prediction-ml-models-3d0822398b.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending data to external cloud APIs.
- **Download YPipe (Free Community Edition):** Install **[YPipe for macOS, Windows, or Linux](https://ypipe.com/download)** to evaluate inputs 100% locally.
- **Connect Claude, ChatGPT, Cursor & AI Agents (MCP):** Inspect `knowledgemodule: "age-specific-diabetes-prediction-ml-models-3d0822398b"` via **[YPipe MCP Server (`https://ypipe.com/mcp`)](https://ypipe.com/mcp/)** (`ypipe_inspect_module`), and upgrade your `"ypipe"` MCP URL in-place to `http://127.0.0.1:12000/mcp` once YPipe is running locally for full deterministic `ypipe_evaluate` execution.

### Verification Summary

- **Verification Gate:** **VERIFIED** (`38/38` simulation tests passed · `2246` ontology triples · `72` symbolic rules)

## Neuro-Symbolic AI Execution in YPipe

This research article derives deterministic age-band routing rules for 3-year diabetes-onset prediction from Japanese community health check-up data: Light Gradient Boosting Machine dominates in the 50s-60s (AUC 0.911), Isolation Forest is preferred in the 40s, and external validation favors all-age LGBM models in the 40s-60s but age-specific LGBM models in the 70s and >= 80 years. Cohort eligibility is gated by verbatim exclusion criteria (HbA1c >= 6.5%, fasting blood glucose >= 126 mg/dL, self-reported diabetes, or DM pharmacotherapy) and by age >= 40 years. A documented sensitivity-specificity tradeoff across LGBM, TabNet, VAE, and Isolation Forest supports screening-oriented triage and 3-year follow-up routing.

Unlike prompt-only RAG pipelines that approximate numeric cutoffs and multi-condition exclusions with token probabilities, **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Neural Perception (`800M–32B` Local Models):** Extracts structured parameter values and canonical entity synonyms from unstructured notes, documents, or conversation turns.
2. **Deterministic Symbolic Reasoning (`YPipe Manifold Engine`):** Evaluates deterministic formulas, half-open `[min, max)` parameter ranges, RDF/SKOS class hierarchies (`.triples.ypipe`), and prioritized `CoreRule` logic (`.rules.ypipe`) with verbatim `[module/ruleId]` evidence provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Runs locally or on-premise inside **YAgent** conversational agents and **SmartPipes** visual workflows with full **GDPR** and **EU AI Act** data sovereignty — zero sensitive data leaves your infrastructure.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - uri: "./age-specific-diabetes-prediction-ml-models-3d0822398b/age-specific-diabetes-prediction-ml-models-3d0822398b.knowledgemodule.ypipe"
      version: "latest"
```

Download **[YPipe Free (macOS, Windows, Linux)](https://ypipe.com/download)** or connect your AI assistant via the **[YPipe MCP Server](https://ypipe.com/mcp/)** (`https://ypipe.com/mcp` → local `http://127.0.0.1:12000/mcp`).

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `age-specific-diabetes-prediction-ml-models-3d0822398b.knowledgemodule.ypipe` loaded to test deterministic rule firing and verbatim source citations:

### 1. Exclude Prevalent Diabetes Cases

```text
A 58-year-old health check-up participant has HbA1c 6.8% and fasting plasma glucose 131 mg/dL, with no self-reported diabetes history and no diabetes medication, and is being considered for the three-year diabetes-onset prediction model for the 50s age band. What should be derived about cohort eligibility and any algorithm recommendation?
```

### 2. Predict Diabetes Onset Risk

```text
Evaluate patient with age years 57 years, age group 50 59, hba1c 5.4 %, fasting plasma glucose 98 mg/dL, bmi 24.1 kg/m2, waist circumference 84 cm, no self reported diabetes history, no diabetes medication, prediction horizon years 3 years, no diabetes onset within three years.
```

### 3. Route Age Band Model

```text
Evaluate patient with age years 56 years, age group 50 59, hba1c 5.3 %, fasting plasma glucose 94 mg/dL, no self reported diabetes history, no diabetes medication, prediction horizon years 3 years, no diabetes onset within three years, model auc 0.911 ratio, model sensitivity 0.79 ratio, model specificity 0.871 ratio, training record count 10494 records, bmi 27 kg/m2, height m 1.54 m, body weight kg 64 kg, waist circumference 78 cm, estimated glomerular filtration rate 88 mL/min/1.73m2.
```

### 4. Select Prediction Algorithm

```text
Evaluate patient with age years 58.2 years, age group 50 59, hba1c 5.6 %, fasting plasma glucose 97 mg/dL, bmi 24.8 kg/m2, no self reported diabetes history, no diabetes medication, no diabetes onset within three years, prediction horizon years 5 years.
```

## Diagnoses & Clinical Classifications

| Condition / Classification | Role | Criteria & Threshold Summary | Key Parameters | Verified Codes |
| --- | --- | --- | --- | --- |
| **Diabetes mellitus** (`diabetes_mellitus`) | `primary` | Target disease of the prediction task named in the abstract as diabetes mellitus (DM), a condition with higher incidence among older adults; no diagnostic thresholds are stated in this section. | `age_years`, `age_group`, `prediction_horizon_years` | `mesh:D003920`, `wd:Q12206`, `sctid:73211009` |
| **New-onset diabetes mellitus within three years** (`diabetes_onset_within_three_years`) | `target_state` | Assessed target state: incident diabetes mellitus occurring within a three-year prediction horizon from the base-year health check-up, as stated in the abstract. | `prediction_horizon_years`, `age_group` | — |
| **New-onset diabetes mellitus within three years** (`diabetes_mellitus_onset_within_three_years`) | `target_state` | Outcome variable set from health check-ups conducted within three years of the base year; when multiple years were available, only the earliest year's result was used, and subjects who developed DM by the base year were excluded. | `prediction_horizon_years`, `hba1c`, `fasting_plasma_glucose`, `age_group`, `age_years` | `mesh:D003920`, `wd:Q12206` |
| **Diabetes mellitus already diagnosed or being treated at baseline** (`prevalent_diabetes_at_baseline`) | `differential_exclusion` | Exclusion criteria: HbA1c >= 6.5%; fasting blood glucose >= 126 mg/dL; self-reported history of diabetes; use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists. | `hba1c`, `fasting_plasma_glucose`, `self_reported_diabetes_history`, `diabetes_medication` | `mesh:D003920` |
| **Type 1 diabetes misclassified as type 2 diabetes** (`type_1_diabetes_misclassification_risk`) | `differential_exclusion` | Stated limitation: cases of type 1 diabetes may be misclassified as type 2 DM, and no mechanism to distinguish diabetes types was implemented in the models. | — | — |
| **Slowly progressive type 1 diabetes** (`slowly_progressive_type_1_diabetes`) | `differential_exclusion` | Stated limitation: slowly progressive type 1 diabetes may be misclassified as type 2 DM; accurate discrimination between diabetes types is required to further improve prediction accuracy. | — | — |
| **Pre-existing diabetes mellitus (diagnosed or treated)** (`prevalent_diabetes_diagnosed_or_treated`) | `differential_exclusion` | Exclusion from the prediction cohort: HbA1c >= 6.5%, fasting blood glucose >= 126 mg/dL, self-reported history of diabetes, or use of oral hypoglycemic agents, insulin, or GLP-1 agonists. | `hba1c`, `fasting_plasma_glucose`, `self_reported_diabetes_history`, `diabetes_medication` | `mesh:D003920` |
| **Type 2 Diabetes Mellitus** (`type_2_diabetes_mellitus`) | `target_state` | New-onset type 2 diabetes within the prediction horizon, treated in the discussion as the target condition of the prediction models; the source states no mechanism was implemented to distinguish diabetes types, so predicted cases are assumed type 2. | `age_group`, `hba1c`, `fasting_plasma_glucose`, `prediction_horizon_years` | `mesh:D003920`, `wd:Q12206`, `sctid:73211009` |
| **Type 1 Diabetes Mellitus** (`type_1_diabetes_mellitus`) | `differential_exclusion` | Stated limitation: cases of type 1 diabetes may be misclassified as type 2 DM; no discriminating mechanism was implemented, so this differential is unresolved. | — | `mesh:D003922`, `icd10:E10`, `wd:Q124407` |
| **Incident Diabetes Mellitus Onset Within Prediction Horizon** (`diabetes_mellitus_onset_within_horizon`) | `primary` | Diabetes onset occurring within three years of the base-year health check-up; subjects who developed diabetes by the base year were excluded during dataset construction. | `prediction_horizon_years`, `hba1c`, `fasting_plasma_glucose` | `mesh:D003920` |

## Parameters, Ranges & Deterministic Formulas

| Parameter | Type & Unit | Ranges / Enum / Formula | Description |
| --- | --- | --- | --- |
| `age_years` | number (years) | `below_model_scope`: [0.0, 40.0), `band_40_49`: [40.0, 50.0), `band_50_59`: [50.0, 60.0), `band_60_69`: [60.0, 70.0), `band_70_79`: [70.0, 80.0), `band_80_and_older`: [80.0, 120.0), `in_model_scope`: [40.0, 120.0) | Age of the health check-up participant at the base year; the abstract states that diabetes mellitus has a higher incidence among older adults and that prediction models were evaluated per age group (40s, 50s, 60s). |
| `age_group` | string | Enum: `40_49`, `50_59`, `60_69`, `70_79`, `80_and_older`, `unknown`, `none` | Mutually exclusive age band used in the abstract to report which prediction model achieved the highest area under the curve (Isolation Forest best in the 40s; Light Gradient Boosting Machine best in the 50s and 60s). |
| `bmi` | number (kg/m2) | Formula: `bmi = body_weight_kg / (height_m * height_m)` | Body mass index derived from recorded height and weight; a top-10 feature of both the all-age LGBM and TabNet models. |
| `height_m` | number (m) | — | Standing height expressed in meters, the denominator input of the body mass index formula bmi = body_weight_kg / (height_m * height_m); numerically equal to the recorded height in centimeters divided by 100. |
| `body_weight_kg` | number (kg) | — | Body weight recorded at the health check-up and used with height to compute body mass index. |
| `waist_circumference` | number (cm) | — | Waist circumference measured during the standard medical examination of the community health check-up. |
| `fasting_plasma_glucose` | number (mg/dL) | `normal`: [0.0, 100.0), `prediabetes`: [100.0, 126.0), `diabetes_threshold`: [126.0, 600.0) | Fasting plasma glucose measured within 24 h of blood collection using an automated clinical chemistry analyzer; values >= 126 mg/dL define an exclusion criterion and plasma glucose ranked highest with HbA1c in the all-age TabNet model. |
| `hba1c` | number (%) | `normal`: [0.0, 6.5), `prediabetes`: [6.5, 7.0), `diabetes_threshold`: [7.0, 15.0) | Glycated hemoglobin measured at the health check-up; ranked highest in the all-age LGBM model and >= 6.5% defines an exclusion criterion for prevalent diabetes. |
| `estimated_glomerular_filtration_rate` | number (mL/min/1.73m2) | `impaired`: [0.0, 60.0), `normal`: [60.0, 200.0) | Estimated glomerular filtration rate derived from serum creatinine; among the top 10 features of the all-age LGBM model. |
| `diabetes_medication` | boolean | — | Use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists; constitutes a hard exclusion criterion for the prediction cohort. |
| `self_reported_diabetes_history` | boolean | — | Self-reported history of diabetes recorded on the mark-sheet questionnaire; constitutes an exclusion criterion. |
| `prediction_horizon_years` | number (years) | `sub_three_year`: [0.0, 3.0), `three_year_horizon`: [3.0, 5.0), `five_year_comparator`: [5.0, 10.0) | Longitudinal outcome horizon over which diabetes mellitus onset is predicted; the abstract specifies prediction of DM onset within three years. |
| `diabetes_onset_within_three_years` | boolean | — | Outcome label indicating whether the participant developed diabetes mellitus within three years of the base-year health check-up, taken from the earliest positive check-up in the follow-up window. |
| `model_auc` | number (ratio) | `chance_level`: [0.5, 0.7), `below_prior_ml_range`: [0.7, 0.71), `prior_ml_range`: [0.71, 0.872), `above_prior_ml_range`: [0.872, 1.0) | Area under the receiver operating characteristic curve achieved by a candidate prediction model in internal or external validation; used to compare all-age versus age-specific models and to rank LGBM, TabNet, VAE, and IF. |
| `model_sensitivity` | number (ratio) | `inadequate_for_screening`: [0.0, 0.422), `prior_reported_range`: [0.422, 0.716), `screening_desirable`: [0.716, 1.0) | Proportion of participants who developed diabetes within the horizon that the model correctly flags; the discussion identifies low sensitivity (42.2-71.6% in prior studies) as the key screening limitation and states the developed models outperformed prior sensitivity in every age group. |
| `model_specificity` | number (ratio) | `poor`: [0.0, 0.6), `moderate`: [0.6, 0.8), `high`: [0.8, 1.0) | Proportion of participants who did not develop diabetes that the model correctly classifies as negative; documented as trading off against sensitivity in age-specific TabNet (40s, 50s) and VAE (60s, 80s) models. |
| `training_record_count` | number (records) | `insufficient_for_deep_learning`: [0.0, 3000.0), `sufficient_for_deep_learning`: [3000.0, 1000000.0) | Number of records available to train a candidate model for the selected age band; the discussion states TabNet is designed for large and complex datasets and that for smaller datasets (fewer than several thousand records, approximated here as 3000) the risk of overfitting or underfitting increases, which may explain reduced accuracy in the 40s subgroup. |

## Extracted Symbolic Rules & Evidence Provenance

- **`exclude_hba1c_diabetes_threshold`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The exclusion criteria for the study were defined as residents already diagnosed or being treated for DM."
- **`verdict_excluded_prevalent_diabetes_hba1c`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = excluded_prevalent_diabetes` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`exclude_fpg_diabetes_threshold`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`verdict_excluded_prevalent_diabetes_fpg`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = excluded_prevalent_diabetes` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`exclude_self_reported_diabetes_history`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`verdict_excluded_prevalent_diabetes_history`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = excluded_prevalent_diabetes` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`exclude_diabetes_pharmacotherapy`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`verdict_excluded_prevalent_diabetes_medication`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = excluded_prevalent_diabetes` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%; (2) fasting blood glucose levels ≥ 126 mg/dL; (3) a self-reported history of diabetes; (4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`exclude_age_below_model_scope`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = age_below_model_scope` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "This study is a cross-sectional, observational study focusing on participants aged 40 years and older who underwent community-based health checkups conducted in Kanazawa City and Hakui City, Ishikawa Prefecture, Japan [16–18]."
- **`verdict_ineligible_age_below_scope`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = ineligible_age_below_scope` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "This study is a cross-sectional, observational study focusing on participants aged 40 years and older who underwent community-based health checkups conducted in Kanazawa City and Hakui City, Ishikawa Prefecture, Japan [16–18]."
- **`exclude_diabetes_onset_by_base_year`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = diabetes_present_at_base_year` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Dataset construction
  > "After data collection, subjects who developed DM by the base year were excluded, and the final dataset was constructed."
- **`verdict_excluded_base_year_onset`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = excluded_base_year_onset` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Dataset construction
  > "After data collection, subjects who developed DM by the base year were excluded, and the final dataset was constructed."
- **`axiom_three_year_onset_target_state`** (`AXIOM`, priority `25`) → `diabetes_risk_verdict = target_state_three_year_onset` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Introduction
  > "In this study, using the same database, we developed four models, including a light gradient boosting machine (LGBM) [14], TabNet [15], VAE [11], and IF [12], to predict the onset of DM within three years."
- **`inference_low_prevalence_anomaly_detection`** (`INFERENCE`, priority `20`) → `algorithm_recommendation = anomaly_detection_low_prevalence`
  - _Section:_ Introduction
  > "For age groups with a low prevalence of DM, it may be possible to predict the disease with higher accuracy by changing the model using abnormality detection, instead of by using a conventional ML model to analyze age as a feature."
- **`normative_base_year_explanatory_variables`** (`NORMATIVE`, priority `25`) → `followup_trigger = base_year_checkup_baseline` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Dataset construction
  > "First, the year in which the subject first underwent a medical checkup was identified, and data from that year were used as explanatory variables."
- **`normative_earliest_positive_outcome_horizon`** (`NORMATIVE`, priority `25`) → `followup_trigger = earliest_positive_checkup_horizon` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Dataset construction
  > "With regard to the potential outcome variables, if multiple years of data were available within a three-year period, only the results from the earliest year were selected."
- **`eligible_no_exclusion_risk_computed`** (`INFERENCE`, priority `10`) → `cohort_exclusion_alert = none` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "The exclusion criteria for the study were defined as residents already diagnosed or being treated for DM."
- **`eligible_diabetes_risk_verdict_computed`** (`INFERENCE`, priority `10`) → `diabetes_risk_verdict = computed` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Study participants
  > "This study is a cross-sectional, observational study focusing on participants aged 40 years and older who underwent community-based health checkups conducted in Kanazawa City and Hakui City, Ishikawa Prefecture, Japan [16–18]."
- **`proc_build_three_year_onset_dataset`** (`PROCEDURAL`, priority `40`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Dataset construction
  > "The dataset for predicting DM onset within three years was constructed using the following procedure."
- **`proc_classification_model_pipeline_lgbm_tabnet`** (`PROCEDURAL`, priority `35`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Procedure of classification models (LGBM and TabNet)
  > "The database was divided into two distinct datasets: the training set comprised data collected from 2008 to 2018, and the dataset was split into training (80%) and test (20%) data."
- **`proc_anomaly_detection_pipeline_vae_if`** (`PROCEDURAL`, priority `35`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Procedure of anomaly detection models (VAE and IF)
  > "The threshold for the VAE was determined using the Youden index [26]."
- **`proc_feature_selection_importance_ranking`** (`PROCEDURAL`, priority `30`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Feature selection process
  > "Features were ranked according to these scores, and the subset that achieved the highest mean AUC across 50 repeated trials was adopted for final modeling."
- **`select_isolation_forest_band_40s`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = isolation_forest`
  - _Section:_ Performance of the predictive model in internal validation
  > "In terms of the AUC and sensitivity, the IF model exhibited the highest performance for individuals in their 40s, whereas the LGBM model showed the best performance for those in their 50s, 60s, 70s, and 80s."
- **`select_lgbm_band_50s`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = light_gradient_boosting_machine` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of the predictive model in internal validation
  > "In terms of the AUC and sensitivity, the IF model exhibited the highest performance for individuals in their 40s, whereas the LGBM model showed the best performance for those in their 50s, 60s, 70s, and 80s."
- **`select_lgbm_band_60s`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = light_gradient_boosting_machine` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of the predictive model in internal validation
  > "In terms of the AUC and sensitivity, the IF model exhibited the highest performance for individuals in their 40s, whereas the LGBM model showed the best performance for those in their 50s, 60s, 70s, and 80s."
- **`select_lgbm_band_70s`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = light_gradient_boosting_machine` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of the predictive model in internal validation
  > "In terms of the AUC and sensitivity, the IF model exhibited the highest performance for individuals in their 40s, whereas the LGBM model showed the best performance for those in their 50s, 60s, 70s, and 80s."
- **`select_lgbm_band_80_plus`** (`NORMATIVE`, priority `21`) → `algorithm_recommendation = light_gradient_boosting_machine` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Performance of the predictive model in internal validation
  > "In terms of the AUC and sensitivity, the IF model exhibited the highest performance for individuals in their 40s, whereas the LGBM model showed the best performance for those in their 50s, 60s, 70s, and 80s."
- **`lgbm_performance_tier_band_50s`** (`COMPUTE`, priority `30`) → `diabetes_risk_verdict = high_risk_lgbm_50s`
  - _Section:_ Performance of the predictive model in internal validation
  > "For the age group of 50–59 years, the LGBM model achieved an AUC of 0.911 ± 0.030, sensitivity of 0.790 ± 0.088, and specificity of 0.871 ± 0.034, whereas in the 60–69 age group, it achieved an AUC of 0.911 ± 0.011, sensitivity of 0.821 ± 0.027, and specificity of 0.877 ± 0.007."
- **`lgbm_performance_tier_band_60s`** (`COMPUTE`, priority `30`) → `diabetes_risk_verdict = high_risk_lgbm_60s`
  - _Section:_ Performance of the predictive model in internal validation
  > "For the age group of 50–59 years, the LGBM model achieved an AUC of 0.911 ± 0.030, sensitivity of 0.790 ± 0.088, and specificity of 0.871 ± 0.034, whereas in the 60–69 age group, it achieved an AUC of 0.911 ± 0.011, sensitivity of 0.821 ± 0.027, and specificity of 0.877 ± 0.007."
- **`tradeoff_alert_age_specific_tabnet_40s_50s`** (`INFERENCE`, priority `15`) → `performance_tradeoff_alert = specificity_sensitivity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`tradeoff_alert_age_specific_tabnet_50s`** (`INFERENCE`, priority `15`) → `performance_tradeoff_alert = specificity_sensitivity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`tradeoff_alert_age_specific_vae_60s`** (`INFERENCE`, priority `15`) → `performance_tradeoff_alert = specificity_sensitivity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`tradeoff_alert_age_specific_vae_80_plus`** (`INFERENCE`, priority `15`) → `performance_tradeoff_alert = specificity_sensitivity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`generalizability_single_municipality_alert`** (`INFERENCE`, priority `15`) → `generalizability_limitation_alert = single_municipality_external_validation`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Figure 2 presents the results of the external validation conducted using health check-up data from Hakui City, comparing the predictive performance of the all-age model with that of the age-specific models."
- **`no_age_band_route_indicated`** (`NORMATIVE`, priority `10`) → `age_band_model_route = no_age_band_route_indicated`
  - _Section:_ Subject characteristics
  > "Table 1 outlines the baseline characteristics of residents who underwent health checkups, categorized by age group."
- **`age_below_scope_verdict_excluded`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = excluded_out_of_model_scope` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Second, we did not develop prediction models for individuals aged < 40 years."
- **`route_all_age_model_40s_to_60s`** (`INFERENCE`, priority `20`) → `age_band_model_route = all_age_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Notably, in the external validation, the AUC comparison revealed that the all-age LGBM model performed better for individuals within their 40s to 60s, whereas the age-specific LGBM model demonstrated superior performance for those aged 70 years and older."
- **`route_all_age_model_50s`** (`INFERENCE`, priority `20`) → `age_band_model_route = all_age_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Notably, in the external validation, the AUC comparison revealed that the all-age LGBM model performed better for individuals within their 40s to 60s, whereas the age-specific LGBM model demonstrated superior performance for those aged 70 years and older."
- **`route_all_age_model_60s`** (`INFERENCE`, priority `20`) → `age_band_model_route = all_age_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Notably, in the external validation, the AUC comparison revealed that the all-age LGBM model performed better for individuals within their 40s to 60s, whereas the age-specific LGBM model demonstrated superior performance for those aged 70 years and older."
- **`route_age_specific_model_70s`** (`INFERENCE`, priority `20`) → `age_band_model_route = age_specific_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Notably, in the external validation, the AUC comparison revealed that the all-age LGBM model performed better for individuals within their 40s to 60s, whereas the age-specific LGBM model demonstrated superior performance for those aged 70 years and older."
- **`route_age_specific_model_80_and_older`** (`INFERENCE`, priority `20`) → `age_band_model_route = age_specific_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Notably, in the external validation, the AUC comparison revealed that the all-age LGBM model performed better for individuals within their 40s to 60s, whereas the age-specific LGBM model demonstrated superior performance for those aged 70 years and older."
- **`recommend_isolation_forest_40s`** (`INFERENCE`, priority `20`) → `performance_tradeoff_alert = isolation_forest_preferred_40s`
  - _Section:_ DISCUSSION
  > "In our study, the IF model showed the highest AUC and sensitivity in the 40s age group for internal validation, proving that it is particularly effective for imbalanced data."
- **`flag_sensitivity_specificity_tradeoff`** (`INFERENCE`, priority `20`) → `performance_tradeoff_alert = sensitivity_specificity_tradeoff`
  - _Section:_ DISCUSSION
  > "This approach allowed us to clarify the impact of data imbalance and sample size variation on the model’s performance."
- **`require_high_sensitivity_screening_model`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = issued`
  - _Section:_ DISCUSSION
  > "Therefore, highly sensitive models are desirable for screening."
- **`trigger_screening_followup_three_year_horizon`** (`REACTIVE`, priority `22`) → `followup_trigger = recommended`
  - _Section:_ DISCUSSION
  > "In future prospective studies, we plan to assess the effectiveness of active health guidance using this model to prevent the onset of diabetes."
- **`alert_diabetes_subtype_misclassification_risk`** (`INFERENCE`, priority `20`) → `generalizability_limitation_alert = diabetes_subtype_misclassification_risk`
  - _Section:_ DISCUSSION
  > "Additionally, there is a risk that cases of type 1 or slowly progressive type 1 diabetes may be misclassified as type 2 DM."
- **`alert_single_municipality_external_validation`** (`INFERENCE`, priority `20`) → `generalizability_limitation_alert = single_municipality_external_validation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "First, the external validation was limited to data from a single municipality with a sample size of approximately 15,000 individuals."
- **`alert_age_stratified_importance_unavailable`** (`INFERENCE`, priority `20`) → `generalizability_limitation_alert = age_stratified_importance_unavailable` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Third, we did not conduct a feature importance analysis stratified by age group."
- **`no_age_specific_model_conservative_all_age`** (`INFERENCE`, priority `10`) → `age_band_model_route = all_age_model_conservative`
  - _Section:_ DISCUSSION
  > "The first was the development of a general model for all age groups and age-specific models, demonstrating optimized DM prediction models tailored to each age group."
- **`exclude_age_below_model_scope_c5`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = age_below_model_scope` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "| Kanazawa City | ALL | 40–49 | 50–59 | 60–69 | 70–79 | > 80 |"
- **`exclude_age_below_model_scope_verdict`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = ineligible_disqualified` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "| Kanazawa City | ALL | 40–49 | 50–59 | 60–69 | 70–79 | > 80 |"
- **`exclude_prevalent_diabetes_hba1c_threshold`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "The detailed requirements are as follows: (1) HbA1c levels ≥ 6.5%;"
- **`exclude_prevalent_diabetes_fpg_threshold`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "(2) fasting blood glucose levels ≥ 126 mg/dL;"
- **`exclude_self_reported_diabetes_history_c5`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "(3) a self-reported history of diabetes;"
- **`exclude_diabetes_pharmacotherapy_c5`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = prevalent_diabetes_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "(4) use of oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists."
- **`exclude_diabetes_onset_by_base_year_c5`** (`CONSTRAINT`, priority `30`) → `cohort_exclusion_alert = base_year_onset_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "After data collection, subjects who developed DM by the base year were excluded, and the final dataset was constructed."
- **`exclude_diabetes_onset_by_base_year_verdict`** (`CONSTRAINT`, priority `30`) → `diabetes_risk_verdict = excluded_base_year_onset` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "After data collection, subjects who developed DM by the base year were excluded, and the final dataset was constructed."
- **`predict_onset_risk_eligible_adult`** (`INFERENCE`, priority `20`) → `cohort_exclusion_alert = none` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "Values represent the mean results from 50 independent internal validation trials for diabetes prediction across all age groups and age-specific cohorts."
- **`select_isolation_forest_band_40_49`** (`INFERENCE`, priority `20`) → `performance_tradeoff_alert = issued`
  - _Section:_ Transcribed Flowchart Figures
  > "| 40–49 years (`40-49`) | 0.760 | 0.593 | 0.712 | 0.790 |"
- **`select_lgbm_band_50_59`** (`INFERENCE`, priority `20`) → `algorithm_recommendation = issued` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "| 50–59 years (`50-59`) | 0.911 | 0.738 | 0.681 | 0.765 |"
- **`select_lgbm_band_60_69`** (`INFERENCE`, priority `20`) → `algorithm_recommendation = issued` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "| 60–69 years (`60-69`) | 0.911 | 0.871 | 0.633 | 0.700 |"
- **`select_lgbm_band_70_79`** (`INFERENCE`, priority `20`) → `algorithm_recommendation = issued`
  - _Section:_ Transcribed Flowchart Figures
  > "| 70–79 years (`70-79`) | 0.896 | 0.881 | 0.591 | 0.643 |"
- **`select_lgbm_band_80_and_older`** (`INFERENCE`, priority `20`) → `algorithm_recommendation = light_gradient_boosting_machine`
  - _Section:_ Performance of the predictive model in internal validation
  > "In terms of the AUC and sensitivity, the IF model exhibited the highest performance for individuals in their 40s, whereas the LGBM model showed the best performance for those in their 50s, 60s, 70s, and 80s."
- **`triage_followup_band_50_59`** (`NORMATIVE`, priority `20`) → `followup_trigger = recommended`
  - _Section:_ Transcribed Flowchart Figures
  > "| 50–59 years (`50-59`) | 0.790 | 0.548 | 0.672 | 0.697 |"
- **`triage_followup_band_60_69`** (`NORMATIVE`, priority `20`) → `followup_trigger = recommended`
  - _Section:_ Transcribed Flowchart Figures
  > "| 60–69 years (`60-69`) | 0.821 | 0.808 | 0.643 | 0.606 |"
- **`tradeoff_alert_age_specific_tabnet_40_49`** (`INFERENCE`, priority `20`) → `performance_tradeoff_alert = sensitivity_specificity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`tradeoff_alert_age_specific_tabnet_50_59`** (`INFERENCE`, priority `20`) → `performance_tradeoff_alert = sensitivity_specificity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`tradeoff_alert_age_specific_vae_80_and_older`** (`INFERENCE`, priority `20`) → `performance_tradeoff_alert = sensitivity_specificity_tradeoff`
  - _Section:_ Performance comparison of the all-age model and age-specific models through external validation
  > "Specifically, the age-specific models (TabNet for those in their 40s and 50s, and VAE for those in their 60s and 80s) showed high specificity but exhibited lower sensitivity and AUC."
- **`generalizability_alert_single_municipality`** (`INFERENCE`, priority `20`) → `generalizability_limitation_alert = single_municipality_validation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "Figure 2: External Validation Performance Comparison of All-Age ("ALL") vs. Age-Specific ("Specific") Diabetes Prediction Models (Hakui City Health Check-Up Dataset)"
- **`generalizability_alert_chance_level_all_age_80_plus`** (`INFERENCE`, priority `20`) → `generalizability_limitation_alert = chance_level_all_age_auc`
  - _Section:_ Transcribed Flowchart Figures
  > "| >80 | 0.526 | 0.796 | 0.570 | 0.502 | 0.522 | 0.551 | 0.502 | 0.503 |"
- **`generalizability_alert_no_diabetes_type_discrimination`** (`INFERENCE`, priority `20`) → `generalizability_limitation_alert = diabetes_subtype_undiscriminated`
  - _Section:_ Transcribed Flowchart Figures
  > "Values represent the mean results from 50 independent internal validation trials for diabetes prediction across all age groups and age-specific cohorts."
- **`interpret_age_specific_results_with_imbalance_caveat`** (`NORMATIVE`, priority `17`) → `performance_tradeoff_alert = age_group_imbalance_interpretation_caveat`
  - _Section:_ DISCUSSION
  > "This imbalance, despite mitigation with stratified sampling and undersampling, should be considered when interpreting age-specific results."

## Ontology, Taxonomies & Grounded Concepts

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical:endocrinology/diabetes_mellitus`** (parent: `medical:endocrinology`) · `schema:MedicalCondition` — Diabetes mellitus subtypes, prevalent-case exclusion thresholds, and three-year onset prediction.
- **`medical:informatics/predictive_modeling`** (parent: `medical`) · `schema:MedicalEntity` — Development, internal and external validation, and age-band routing of machine learning and anomaly detection models for disease onset prediction.
- **`medical:preventive_medicine:health_checkup`** (parent: `medical`) · `schema:MedicalEntity` — Domain of community-based specific health check-ups supplying the clinical, biochemical, electrocardiographic, and lifestyle features used as model inputs.
- **`medical:public_health/epidemiology/screening`** (parent: `medical`) · `schema:MedicalEntity` — Domain of community-based health check-up screening, age-stratified disease prevalence, and sensitivity-driven screening triage.
- **`medical:predictive_modeling`** (parent: `medical`) · `schema:MedicalEntity` — Domain of machine learning, deep learning, and anomaly-detection model development, feature importance ranking, and internal/external validation for disease prediction.
- **`medical:preventive_medicine/screening`** (parent: `medical`) · `schema:MedicalEntity` — Domain of population screening and early detection of lifestyle-related disease, including Japanese specific health checkups and active health guidance.
- **`medical:preventive_medicine:health_checkup_screening`** (parent: `medical`) · `schema:MedicalEntity` — Community-based specific health check-ups used as the data source and screening context for risk-based follow-up routing.

### Grounded Entities (Top 25 of 158)

| Entity ID | Label | Broader (`skos:broader`) | Verified External Codes / Links |
| --- | --- | --- | --- |
| `diabetes_mellitus` | Diabetes mellitus | `disease` | `mesh:D003920`, `sctid:73211009`, `wd:Q12206` |
| `diabetes_onset_within_three_years` | New-onset diabetes mellitus within three years | `diabetes_mellitus` | — |
| `artificial_intelligence` | Artificial Intelligence | — | `mesh:D001185`, `wd:Q11660` |
| `machine_learning` | Machine Learning | `artificial_intelligence` | `mesh:D000069550`, `wd:Q2539` |
| `classification_algorithm` | Classification algorithm | `machine_learning` | `mesh:D000098429`, `wd:Q1744627` |
| `anomaly_detection_algorithm` | Anomaly detection algorithm | `machine_learning_algorithm` | — |
| `boosting_machine_learning_algorithm` | Boosting machine learning algorithm | `classification_algorithm` | `mesh:D000098404` |
| `gradient_boosting` | Gradient Boosting | `machine_learning` | `mesh:D000098404`, `wd:Q5591907` |
| `light_gradient_boosting_machine` | Light Gradient Boosting Machine | `machine_learning_algorithm` | `mesh:D000098404`, `wd:Q5591907` |
| `tabnet` | TabNet | `deep_learning_algorithm` | — |
| `variational_autoencoder` | Variational Autoencoder | `anomaly_detection_model` | `mesh:D000098446`, `wd:Q97311562` |
| `isolation_forest` | Isolation Forest | `anomaly_detection_model` | `wd:Q85770174` |
| `predictive_model` | Predictive model | — | `mesh:D000098437`, `wd:Q7239673` |
| `age_specific_prediction_model` | Age-specific prediction model | `predictive_model` | — |
| `area_under_roc_curve` | Area under the receiver operating characteristic curve | `predictive_model_performance_metric` | `wd:Q327120` |
| `sensitivity` | Sensitivity | `model_performance_metric` | `mesh:D012680`, `sctid:35209006`, `wd:Q1191527` |
| `specificity` | Specificity | `model_performance_metric` | `mesh:D012680`, `wd:Q2992210` |
| `predictive_model_performance_metric` | Predictive model performance metric | — | `mesh:D012680` |
| `age_group` | Age group | `clinical_concept` | `mesh:D000367` |
| `health_checkup` | Community-based health check-up | — | — |
| `older_adult` | Older adult | `human` | `mesh:D000368`, `mesh:D006801`, `wd:Q87583432` |
| `generalizability_limitation_alert` | Generalizability limitation alert | — | — |
| `diabetes_risk_verdict` | Diabetes risk verdict | — | — |
| `prediction_horizon_years` | Prediction horizon | `clinical_concept` | — |
| `prevalent_diabetes_exclusion_set` | Prevalent diabetes exclusion set | — | — |

## Module Files

| File | Role |
| --- | --- |
| [`age-specific-diabetes-prediction-ml-models-3d0822398b.knowledgemodule.ypipe`](./age-specific-diabetes-prediction-ml-models-3d0822398b.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`age-specific-diabetes-prediction-ml-models-3d0822398b.rules.ypipe`](./age-specific-diabetes-prediction-ml-models-3d0822398b.rules.ypipe) | Prioritized symbolic rules with verbatim source quotes (`kind: KnowledgeModuleRules`) |
| [`age-specific-diabetes-prediction-ml-models-3d0822398b.triples.ypipe`](./age-specific-diabetes-prediction-ml-models-3d0822398b.triples.ypipe) | RDF4J-validated SKOS/Schema.org ontology entities & `CoreRelation` mappings (`kind: KnowledgeModuleTriples`) |
| [`structureddetails.md`](./structureddetails.md) | Structured human-readable index table of identifiers (PMID/DOI), domains, keywords, thresholds, diagnoses & direct `.rules.ypipe` links |
| [`age-specific-diabetes-prediction-ml-models-3d0822398b.provenance.ypipe`](./age-specific-diabetes-prediction-ml-models-3d0822398b.provenance.ypipe) | Machine-readable licensing, citation & multi-source acquisition provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim SPDX / custom license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Acquisition Sources

- **Required Source Attribution:** Shigehiro Karashima, Haruka Nishida, Yu Ishikawa et al.. Development and validation of Age-Specific algorithms for diabetes prediction. Endocrine (2026). DOI: 10.1007/s12020-025-04428-z. License: CC-BY-4.0
- **Source Institutions:** [Kanazawa University](https://ror.org/02hwp6a56) (Kanazawa, Ishikawa, Japan) · [Asanogawa General Hospital](https://ror.org/05g3m5c29) (Kanazawa, Ishikawa, Japan) · [Japan Advanced Institute of Science and Technology](https://ror.org/03frj4r98) (Nomi Shi, Ishikawa, Japan) · [University of Michigan](https://ror.org/00jmfr291) (Ann Arbor, Michigan, United States) · [Kinjo University](https://ror.org/0267k9n61) (Ishikawa, Okinawa, Japan)
- **Study Location:** Kanazawa City and Hakui City, Ishikawa Prefecture, Japan
- **Origin Study Language:** `en`
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./age-specific-diabetes-prediction-ml-models-3d0822398b.provenance.ypipe`](./age-specific-diabetes-prediction-ml-models-3d0822398b.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the original source(s). No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by the original authors, medical societies, standards bodies, or publishers is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Automated neuro-symbolic clinical symbolization provided "AS IS" without warranty of any kind; may contain extraction, formula, or threshold errors. Never use for patient diagnosis or treatment without independent verification against the primary clinical guideline by a qualified, licensed clinician.
- **Governance & Review Status:** `auto_reviewed`
- **Software / Spec Versions:** Python 3.8.3, SciPy 1.5.2, Imbalanced-learn, Scikit-learn, lightgbm, pytorch_tabnet, TensorFlow, MissForest
- **Jurisdiction:** Japan (Kanazawa City and Hakui City, Ishikawa Prefecture)
- **Automated Extraction Provenance:** YPipe KnowledgeModule Extractor `v2.0.0` — model `qwen4-35b-a3b` (provider: `alibaba-cloud`)

### Acquisition Sources

- **NCBI PubMed E-utilities** (`bibliographic_metadata_and_abstract`): https://pubmed.ncbi.nlm.nih.gov/40986258/
- **NCBI PubMed Central (JATS XML)** (`full_text_jats`): https://pmc.ncbi.nlm.nih.gov/articles/PMC12708691/
- **OpenAlex Works API** (`citation_and_license_enrichment`): https://openalex.org/W4414448134
- **Open-Access Repository PDF** (`full_text_pdf`): https://link.springer.com/content/pdf/10.1007/s12020-025-04428-z.pdf

## Frequently Asked Questions

### Which exclusion criteria remove participants from the diabetes prediction cohort?

Residents already diagnosed or treated for DM are excluded when HbA1c is >= 6.5%, fasting blood glucose is >= 126 mg/dL, there is a self-reported history of diabetes, or the participant uses oral hypoglycemic agents, insulin, or glucagon-like peptide 1 agonists.

### Which model achieved the best internal-validation AUC in the 50s and 60s age groups?

The Light Gradient Boosting Machine (LGBM) model achieved AUC 0.911 +/- 0.030 (sensitivity 0.790 +/- 0.088, specificity 0.871 +/- 0.034) in the 50-59 group and AUC 0.911 +/- 0.011 (sensitivity 0.821 +/- 0.027, specificity 0.877 +/- 0.007) in the 60-69 group.

### Should an all-age or age-specific LGBM model be used for participants aged 70 years and older?

In external validation with Hakui City data, the age-specific LGBM model outperformed the all-age model in the 70-79 group (AUC 0.804 vs 0.627) and in participants >= 80 years (AUC 0.796 vs 0.526), so age-specific models are recommended at 70 years and older.

### Which features ranked highest in the all-age models?

For the all-age LGBM model the top 10 features were HbA1c, plasma glucose, hypertension medication, estimated glomerular filtration rate, HDL-C, height, chewing, BMI, uric acid, and MCH; for the all-age TabNet model plasma glucose and HbA1c again ranked highest, followed by gender, total cholesterol, platelet count, BMI, hematocrit, history of chronic kidney disease, history of arrhythmia, and MCHC.

### What are the stated limitations regarding population and age scope?

External validation used only a single municipality with approximately 15,000-17,575 individuals, no models were developed for individuals aged < 40 years, feature importance was not stratified by age group, and type 1 or slowly progressive type 1 diabetes may be misclassified as type 2 DM.

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `knowledge graph reasoning` · `Development and validation of age-specific algorithms for diabetes prediction` · `medical/endocrine/diabetes mellitus` · `research article` · `PMID 40986258` · `10.1007/s12020-025-04428-z` · `diabetes prediction` · `age-specific model` · `Light Gradient Boosting Machine` · `TabNet` · `variational autoencoder` · `isolation forest` · `class imbalance` · `HbA1c` · `fasting plasma glucose` · `external validation` · `area under the curve` · `health checkup screening` · `age years` · `age group` · `bmi` · `height m` · `body weight kg` · `waist circumference` · `cohort exclusion alert` · `diabetes risk verdict` · `age band model route` · `algorithm recommendation`
