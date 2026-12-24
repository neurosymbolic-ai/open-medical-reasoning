<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 10bbc6ca-4306-30d5-b22a-595a2aa75559 | SPDX-FileCopyrightText: 2025 Phillip Staibano, Michael Au, Han Zhang et al.. Intraoperative parathyroid hormone monitoring criteria in secondary and tertiary hyperparathyroidism: A systematic review. Current Problems in Surgery (2025). DOI: 10.1016/j.cpsurg.2025.101934. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Phillip Staibano, Michael Au, Han Zhang et al.. Intraoperative parathyroid hormone monitoring criteria in secondary and tertiary hyperparathyroidism: A systematic review. Current Problems in Surgery (2025). DOI: 10.1016/j.cpsurg.2025.101934. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.provenance.ypipe -->

# Structured Details & Threshold Index — Intraoperative parathyroid hormone monitoring criteria in secondary and tertiary hyperparathyroidism: A systematic review

**KnowledgeModuleID:** `10bbc6ca-4306-30d5-b22a-595a2aa75559`

## 1. Guideline & Study Index Table

| Guideline / Study | Domains | Keywords | PMID / ID | DOI | Clinical & Domain Thresholds | Executable Rules & Artifacts |
| --- | --- | --- | --- | --- | --- | --- |
| **Intraoperative parathyroid hormone monitoring criteria in secondary and tertiary hyperparathyroidism: A systematic review** (Current Problems in Surgery 2025) | `medical/endocrine/parathyroid_disorders`, `medical/surgical/parathyroid_surgery` | `intraoperative parathyroid hormone`, `secondary hyperparathyroidism`, `tertiary hyperparathyroidism`, `parathyroidectomy`, `PTH monitoring`, `percentage drop criterion`, `Miami criterion`, `cure rate` | PMID: [41354499](https://pubmed.ncbi.nlm.nih.gov/41354499/) | [10.1016/j.cpsurg.2025.101934](https://doi.org/10.1016/j.cpsurg.2025.101934) | pth_percentage_drop (%): Formula: ((preoperative_pth - post_excision_pth_10min) / preoperative_pth) * 100; below_threshold: [0.0, 50.0), meets_threshold: [50.0, 100.0) | [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe) · [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.knowledgemodule.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.knowledgemodule.ypipe) · [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.triples.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.triples.ypipe) · [`./README.md`](./README.md) |

## 2. Structured Diagnoses & Clinical Classifications

| Target / Diagnosis | Role | Criteria & Threshold Summary | Key Parameters | Ontology Codes |
| --- | --- | --- | --- | --- |
| **Secondary Hyperparathyroidism** (`secondary_hyperparathyroidism`) | `primary` | Compensatory parathyroid hyperplasia typically driven by chronic kidney disease, characterized by elevated PTH with normal or low calcium; surgical indication when medically refractory. | `preoperative_pth` | — |
| **Tertiary Hyperparathyroidism** (`tertiary_hyperparathyroidism`) | `primary` | Autonomous parathyroid hyperfunction persisting after correction of the stimulus (e.g., post-renal transplant), characterized by elevated PTH with hypercalcemia. | `preoperative_pth` | — |

## 3. Clinical Thresholds, Parameter Ranges & Formulas

| Parameter | Type & Unit | Half-Open Ranges / Enum / Formula | Explicit Rule Cutoffs | Description |
| --- | --- | --- | --- | --- |
| `preoperative_pth` | number (pg/mL) | — | — | Preoperative intact parathyroid hormone level measured prior to surgery, serving as the baseline for intraoperative decline calculations. |
| `post_excision_pth_10min` | number (pg/mL) | — | — | Intact PTH level measured 10 minutes after parathyroid gland excision, used to assess adequacy of resection via percentage-drop criteria. |
| `pth_percentage_drop` | number (%) | Formula: `((preoperative_pth - post_excision_pth_10min) / preoperative_pth) * 100`; `below_threshold`: [0.0, 50.0), `meets_threshold`: [50.0, 100.0) | inRange meets_threshold; inRange below_threshold; >= 50; < 50 | Percentage decline in PTH from the highest pre-excision or pre-incision baseline to the 10-minute post-excision measurement. |

## 4. Executable Symbolic Rules Index ([`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe))

| Rule ID | Modality | Priority | IF Conditions / Thresholds | THEN Conclusion | Source Section | Rules File |
| --- | --- | --- | --- | --- | --- | --- |
| `compute_pth_percentage_drop` | `COMPUTE` | `20` | — | — | title | [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe) |
| `biochemical_cure_meets_50pct_drop` | `INFERENCE` | `20` | pth_percentage_drop in meets_threshold | `biochemical_cure_status = cured` | title | [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe) |
| `biochemical_cure_fails_50pct_drop` | `INFERENCE` | `20` | pth_percentage_drop in below_threshold | `biochemical_cure_status = not_cured` | title | [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe) |
| `pth_drop_interpretation_meets_threshold` | `INFERENCE` | `20` | pth_percentage_drop >= 50 | `pth_drop_interpretation = meets_threshold` | title | [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe) |
| `pth_drop_interpretation_below_threshold` | `INFERENCE` | `20` | pth_percentage_drop < 50 | `pth_drop_interpretation = below_threshold` | title | [`./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe`](./io-pth-monitoring-secondary-tertiary-hpt-4dd347107c.rules.ypipe) |

