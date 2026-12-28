<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 3a888cef-fe64-3536-8b43-8d405abce553 | SPDX-FileCopyrightText: 2020 C M Thomas, S L Asa, S Ezzat et al.. Diagnosis and Pathologic Characteristics of Medullary Thyroid Carcinoma—Review of Current Guidelines. Current Oncology (2020). DOI: 10.3747/co.26.5539. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: C M Thomas, S L Asa, S Ezzat et al.. Diagnosis and Pathologic Characteristics of Medullary Thyroid Carcinoma—Review of Current Guidelines. Current Oncology (2020). DOI: 10.3747/co.26.5539. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.provenance.ypipe -->

# Structured Details & Threshold Index — Diagnosis and Pathologic Characteristics of Medullary Thyroid Carcinoma—Review of Current Guidelines

**KnowledgeModuleID:** `3a888cef-fe64-3536-8b43-8d405abce553`

## 1. Guideline & Study Index Table

| Guideline / Study | Domains | Keywords | PMID / ID | DOI | Clinical & Domain Thresholds | Executable Rules & Artifacts |
| --- | --- | --- | --- | --- | --- | --- |
| **Diagnosis and Pathologic Characteristics of Medullary Thyroid Carcinoma—Review of Current Guidelines** (Current Oncology 2020) | `medical/endocrine/thyroid_cancer`, `medical/genetic/multiple_endocrine_neoplasia`, `medical/pathology/neuroendocrine_tumors` | `medullary thyroid carcinoma`, `calcitonin`, `carcinoembryonic antigen`, `RET mutation`, `MEN type 2`, `fine-needle aspiration`, `pheochromocytoma`, `hyperparathyroidism` | PMID: [31708652](https://pubmed.ncbi.nlm.nih.gov/31708652/) | [10.3747/co.26.5539](https://doi.org/10.3747/co.26.5539) | serum_calcitonin (pg/mL): normal_or_low: [0.0, 500.0), elevated_imaging_indicated: [500.0, 100000.0); Enum: normal_or_low, elevated_imaging_indicated \| ret_mutation_status: Enum: positive, negative, pending | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) · [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.knowledgemodule.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.knowledgemodule.ypipe) · [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.triples.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.triples.ypipe) · [`./README.md`](./README.md) |

## 2. Structured Diagnoses & Clinical Classifications

| Target / Diagnosis | Role | Criteria & Threshold Summary | Key Parameters | Ontology Codes |
| --- | --- | --- | --- | --- |
| **Medullary Thyroid Carcinoma** (`medullary_thyroid_carcinoma`) | `primary` | Neuroendocrine tumor arising from parafollicular C cells; diagnosed by FNA of suspicious thyroid nodule with confirmatory elevated serum calcitonin; composed of solid nests of discohesive cells in fibrous stroma possibly containing amyloid. | `serum_calcitonin`, `fna_confirmed_mtc`, `suspicious_thyroid_nodule` | `mesh:D018278`, `mesh:D013964`, `mesh:D006801`, `mesh:D017410`, `mesh:D051096`, `mesh:C099282`, `mesh:D018095`, `mesh:D002272`, `mesh:D002116`, `mesh:D018276`, `wd:Q6807316`, `wd:Q13632630`, `openalex:T10329`, `wd:Q16399`, `wd:Q11190`, `wd:Q180071`, `wd:Q53829`, `wd:Q604075`, `wd:Q1553018`, `wd:Q315860` |
| **Sporadic Medullary Thyroid Carcinoma** (`sporadic_mtc`) | `subtype` | MTC occurring without germline RET mutation; not associated with MEN2 syndrome; negative RET mutation analysis. | `ret_mutation_status` | — |
| **Hereditary MTC as Part of MEN Type 2 Syndromes** (`hereditary_mtc_men2`) | `subtype` | MTC occurring in the context of multiple endocrine neoplasia type 2 syndromes; confirmed by positive RET mutation DNA analysis; requires screening for pheochromocytoma and hyperparathyroidism. | `ret_mutation_status` | — |
| **Pheochromocytoma Associated with MEN2** (`pheochromocytoma_associated`) | `complication` | Must be assessed in all patients with positive RET mutation to rule out concurrent pheochromocytoma before any surgical intervention. | `ret_mutation_status` | — |
| **Hyperparathyroidism Associated with MEN2** (`hyperparathyroidism_associated`) | `complication` | Must be assessed in all patients with positive RET mutation to rule out concurrent hyperparathyroidism. | `ret_mutation_status` | — |

## 3. Clinical Thresholds, Parameter Ranges & Formulas

| Parameter | Type & Unit | Half-Open Ranges / Enum / Formula | Explicit Rule Cutoffs | Description |
| --- | --- | --- | --- | --- |
| `suspicious_thyroid_nodule` | boolean | — | == true | Presence of a suspicious nodule identified on thyroid ultrasonography warranting further evaluation with fine-needle aspiration. |
| `fna_confirmed_mtc` | boolean | — | == true; != true | Fine-needle aspiration biopsy has confirmed the diagnosis of medullary thyroid carcinoma. |
| `serum_calcitonin` | number (pg/mL) | `normal_or_low`: [0.0, 500.0), `elevated_imaging_indicated`: [500.0, 100000.0); Enum: `normal_or_low`, `elevated_imaging_indicated` | > 500 | Baseline serum calcitonin level measured after MTC diagnosis; values greater than 500 pg/mL indicate need for further imaging studies to evaluate for metastatic disease. |
| `metastatic_disease_suspected` | boolean | — | == true | Clinical suspicion for metastatic disease based on physical examination, symptoms, or preliminary imaging findings. |
| `ret_mutation_status` | string | Enum: `positive`, `negative`, `pending` | == positive; == negative | Result of DNA analysis for RET proto-oncogene mutations; all MTC patients should undergo this testing to diagnose MEN type 2 syndromes. |

## 4. Executable Symbolic Rules Index ([`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe))

| Rule ID | Modality | Priority | IF Conditions / Thresholds | THEN Conclusion | Source Section | Rules File |
| --- | --- | --- | --- | --- | --- | --- |
| `fna_assessment_suspicious_nodule` | `NORMATIVE` | `10` | suspicious_thyroid_nodule == true | `baseline_labs_recommended = false` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `baseline_labs_after_fna_confirmed_mtc` | `NORMATIVE` | `10` | fna_confirmed_mtc == true | `baseline_labs_recommended = true` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `imaging_calcitonin_gt_500` | `INFERENCE` | `20` | fna_confirmed_mtc == true ; NOT (fna_confirmed_mtc != true) | `imaging_recommended = true` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `universal_ret_genetic_testing` | `NORMATIVE` | `10` | fna_confirmed_mtc == true | `genetic_testing_recommended = true` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `secondary_screening_positive_ret` | `NORMATIVE` | `10` | ret_mutation_status == positive | `secondary_screening_recommended = true` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `hereditary_mtc_classification_positive_ret` | `INFERENCE` | `20` | fna_confirmed_mtc == true AND ret_mutation_status == positive | `mtc_diagnosis_classification = hereditary_mtc_men2` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `sporadic_mtc_classification_negative_ret` | `INFERENCE` | `20` | fna_confirmed_mtc == true AND ret_mutation_status == negative | `mtc_diagnosis_classification = sporadic_mtc` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `no_secondary_screening_negative_ret` | `CONSTRAINT` | `30` | ret_mutation_status == negative | `secondary_screening_recommended = false` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |
| `no_imaging_low_calcitonin_no_metastatic_suspicion` | `CONSTRAINT` | `30` | fna_confirmed_mtc == true ; NOT (serum_calcitonin > 500, metastatic_disease_suspected == true) | `imaging_recommended = false` | Results | [`./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe`](./medullary-thyroid-carcinoma-diagnosis-guidelines-4674728637.rules.ypipe) |

