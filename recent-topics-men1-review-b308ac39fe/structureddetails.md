<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 64410d14-ad75-3adf-914e-6770a4d89f7e | SPDX-FileCopyrightText: 2018 Stephen J Marx. Recent Topics Around Multiple Endocrine Neoplasia Type 1. The Journal of Clinical Endocrinology & Metabolism (2018). DOI: 10.1210/jc.2017-02340. License: US-GOV | SPDX-License-Identifier: US-GOV | Source Attribution: Stephen J Marx. Recent Topics Around Multiple Endocrine Neoplasia Type 1. The Journal of Clinical Endocrinology & Metabolism (2018). DOI: 10.1210/jc.2017-02340. License: US-GOV | License Details: Module: ./LICENSE, ./NOTICE, ./recent-topics-men1-review-b308ac39fe.provenance.ypipe -->

# Structured Details & Threshold Index — Recent Topics Around Multiple Endocrine Neoplasia Type 1

**KnowledgeModuleID:** `64410d14-ad75-3adf-914e-6770a4d89f7e`

## 1. Guideline & Study Index Table

| Guideline / Study | Domains | Keywords | PMID / ID | DOI | Clinical & Domain Thresholds | Executable Rules & Artifacts |
| --- | --- | --- | --- | --- | --- | --- |
| **Recent Topics Around Multiple Endocrine Neoplasia Type 1** (The Journal of Clinical Endocrinology & Metabolism 2018) | `medical/endocrine/neoplasia_syndromes`, `medical/genetic/mendelian_inheritance`, `medical/oncologic/neuroendocrine_tumors`, `medical/radiography/nuclear_medicine/molecular_imaging` | `multiple endocrine neoplasia type 1`, `MEN1`, `pancreatic neuroendocrine tumor`, `hyperparathyroidism`, `foregut neuroectodermal tumor`, `68Ga dotatate PET/CT`, `177Lu dotatate therapy`, `insulinoma` | PMID: [29897580](https://pubmed.ncbi.nlm.nih.gov/29897580/) | [10.1210/jc.2017-02340](https://doi.org/10.1210/jc.2017-02340) | pancreatic_net_size_cm (cm): small: [0.0, 2.0), large: [2.0, 100.0) \| serum_calcium (mg/dL): low: [0.0, 8.5), normal: [8.5, 10.2), elevated: [10.2, 25.0) \| men1_mutation_status: Enum: mutation_positive, mutation_negative \| gcm2_mutation_status: Enum: mutation_positive, mutation_negative | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) · [`./recent-topics-men1-review-b308ac39fe.knowledgemodule.ypipe`](./recent-topics-men1-review-b308ac39fe.knowledgemodule.ypipe) · [`./recent-topics-men1-review-b308ac39fe.triples.ypipe`](./recent-topics-men1-review-b308ac39fe.triples.ypipe) · [`./README.md`](./README.md) |

## 2. Structured Diagnoses & Clinical Classifications

| Target / Diagnosis | Role | Criteria & Threshold Summary | Key Parameters | Ontology Codes |
| --- | --- | --- | --- | --- |
| **Multiple Endocrine Neoplasia Type 1** (`men1_syndrome`) | `primary` | Autosomal dominant syndrome caused by germline MEN1 gene mutations characterized by parathyroid hyperplasia, pancreatic/duodenal neuroendocrine tumors, and pituitary adenomas; diagnosis confirmed by clinical criteria and/or MEN1 mutation detection. | `men1_mutation_status`, `serum_calcium` | — |
| **Pancreatic Neuroendocrine Tumor** (`pancreatic_net`) | `complication` | Neuroendocrine tumor of the pancreas occurring in MEN1; tumor size is one criterion used to determine surgical indication. | `pancreatic_net_size_cm` | — |
| **Primary Hyperparathyroidism in MEN1** (`primary_hyperparathyroidism_men1`) | `complication` | Parathyroid gland hyperplasia or adenoma leading to elevated PTH and serum calcium, typically the first and most penetrant manifestation of MEN1. | `serum_calcium` | — |
| **Insulinoma** (`insulinoma`) | `complication` | Insulin-secreting pancreatic neuroendocrine tumor; imaged using GLP-1 receptor scintigraphy in the context of MEN1. | — | — |
| **Familial Isolated Hyperparathyroidism** (`familial_isolated_hyperparathyroidism`) | `differential_exclusion` | Isolated primary hyperparathyroidism occurring in families without other MEN1 features; associated with MEN1 or GCM2 germline mutations. | `men1_mutation_status`, `gcm2_mutation_status` | — |

## 3. Clinical Thresholds, Parameter Ranges & Formulas

| Parameter | Type & Unit | Half-Open Ranges / Enum / Formula | Explicit Rule Cutoffs | Description |
| --- | --- | --- | --- | --- |
| `pancreatic_net_size_cm` | number (cm) | `small`: [0.0, 2.0), `large`: [2.0, 100.0) | >= 2.0; < 2.0; > 0 | Maximum diameter of pancreatic neuroendocrine tumor in centimeters; size is one criterion used to determine surgical indication in MEN1 patients. |
| `serum_calcium` | number (mg/dL) | `low`: [0.0, 8.5), `normal`: [8.5, 10.2), `elevated`: [10.2, 25.0) | > 0 | Serum total calcium concentration used to assess hyperparathyroidism in MEN1; normal range approximately [8.5, 10.2) mg/dL. |
| `men1_mutation_status` | string | Enum: `mutation_positive`, `mutation_negative` | == mutation_positive; == mutation_negative | Germline mutation status of the MEN1 gene determining whether a patient carries a pathogenic variant associated with MEN1 syndrome. |
| `gcm2_mutation_status` | string | Enum: `mutation_positive`, `mutation_negative` | == mutation_positive | Germline mutation status of the GCM2 gene, which has been identified in cases of familial isolated hyperparathyroidism. |

## 4. Executable Symbolic Rules Index ([`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe))

| Rule ID | Modality | Priority | IF Conditions / Thresholds | THEN Conclusion | Source Section | Rules File |
| --- | --- | --- | --- | --- | --- | --- |
| `pnet_size_surgical_criterion_large` | `INFERENCE` | `20` | pancreatic_net_size_cm >= 2.0 | `men1_topic_summary = Pancreatic NET size >= 2 cm is one criterion considered for surgical intervention in MEN1 patients.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `pnet_size_small_monitoring` | `INFERENCE` | `20` | pancreatic_net_size_cm < 2.0 | `men1_topic_summary = Pancreatic NET size < 2 cm may be managed with monitoring rather than immediate surgery; size is one criterion among several for surgical decision-making in MEN1.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `ga68_dotatate_pet_ct_imaging_indication` | `NORMATIVE` | `10` | pancreatic_net_size_cm > 0 | `men1_topic_summary = 68Ga dotatate PET/CT is recommended for pancreatic and duodenal neuroectodermal tumor imaging in MEN1 patients.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `glp1_receptor_scintigraphy_insulinoma` | `NORMATIVE` | `10` | serum_calcium > 0 | `men1_topic_summary = Glucagon-like peptide-1 (GLP-1) receptor scintigraphy is used for insulinoma detection in MEN1 patients.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `lu177_dotatate_therapy_option` | `NORMATIVE` | `10` | serum_calcium > 0 | `men1_topic_summary = 177Lu dotatate peptide receptor radionuclide therapy is a therapeutic option discussed for advanced or unresectable pancreatic NETs in MEN1.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `men1_mutation_fihr_diagnosis` | `INFERENCE` | `20` | men1_mutation_status == mutation_positive OR gcm2_mutation_status == mutation_positive | `men1_topic_summary = A patient with familial isolated hyperparathyroidism may carry either a MEN1 or GCM2 germline mutation; genetic testing for both genes should be considered in the differential diagnosis.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `biomarker_screening_foregut_tumors` | `PROCEDURAL` | `10` | serum_calcium > 0 | — | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `men1_mutation_positive_vs_negative_distinction` | `INFERENCE` | `20` | men1_mutation_status == mutation_positive OR men1_mutation_status == mutation_negative | `men1_topic_summary = MEN1 mutation-positive and mutation-negative cases represent clinically different phenotypes; genotype may influence disease expression and management approach.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |
| `minimally_invasive_surgery_pnet_option` | `NORMATIVE` | `10` | pancreatic_net_size_cm >= 2.0 | `men1_topic_summary = Minimally invasive surgery is a discussed surgical approach for pancreatic NETs in MEN1 when surgical criteria are met.` | Results | [`./recent-topics-men1-review-b308ac39fe.rules.ypipe`](./recent-topics-men1-review-b308ac39fe.rules.ypipe) |

