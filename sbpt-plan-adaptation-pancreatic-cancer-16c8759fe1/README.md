<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: cc80c030-7114-3ed1-864b-21540a400c79 | SPDX-FileCopyrightText: 2026 Yuto Matsuo, Yusuke Uchinami, Norio Katoh et al.. Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer. Journal of Applied Clinical Medical Physics (2026). DOI: 10.1002/acm2.70644. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Yuto Matsuo, Yusuke Uchinami, Norio Katoh et al.. Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer. Journal of Applied Clinical Medical Physics (2026). DOI: 10.1002/acm2.70644. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.provenance.ypipe -->

# Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.knowledgemodule.ypipe) [![Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1/) [![Download YPipe Free for macOS, Windows, and Linux](https://img.shields.io/badge/Download_YPipe-macOS_%C2%B7_Win_%C2%B7_Linux-C7123A?style=for-the-badge&logo=download&logoColor=white)](https://ypipe.com/download)

This repository directory contains the machine-verifiable **neuro-symbolic AI** symbolization of **Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer** (_Journal of Applied Clinical Medical Physics_, 2026, PMID: [42206597](https://pubmed.ncbi.nlm.nih.gov/42206597/), DOI: [10.1002/acm2.70644](https://doi.org/10.1002/acm2.70644)), packaged as an executable KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models with deterministic symbolic rules, half-open parameter ranges, algebraic formulas, and RDF/SKOS ontology triples so domain thresholds execute with zero arithmetic or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published literature, guidelines, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain symbolization errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on this module for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified, licensed professional. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

**KnowledgeModuleID:** `cc80c030-7114-3ed1-864b-21540a400c79` · **Slug:** `sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1` · **Domain:** `medical/radiation_oncology/proton_beam_therapy` · **Document Type:** `research_article` · **PMID:** [42206597](https://pubmed.ncbi.nlm.nih.gov/42206597/) · **DOI:** [10.1002/acm2.70644](https://doi.org/10.1002/acm2.70644) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `auto_reviewed` · **Extracted:** `2026-12-31T19:06:54.953144914Z` (v2.0.0)

- **Domains:** `medical/radiation_oncology/proton_beam_therapy` · `medical/oncologic/pancreatic_cancer` · `medical/medical_physics/treatment_planning`
- **Domain Classifications:** **schemaOrg:** `https://schema.org/Oncologic` · **mesh:** `http://id.nlm.nih.gov/mesh/D010190`, `http://id.nlm.nih.gov/mesh/D011880`, `http://id.nlm.nih.gov/mesh/D016634`, `http://id.nlm.nih.gov/mesh/D058958`
- **Keywords:** `stereotactic body proton therapy` · `plan adaptation` · `daily dose evaluation` · `pancreatic cancer` · `D90 of CTV_EVAL` · `D50 of GTV` · `V38 of OAR_PRV` · `organs at risk` · `tumor control probability` · `normal tissue complication probability` · `Lyman-Kutcher-Burman model` · `robust optimization` · `daily CT` · `deformable image registration`

> SBPT plan adaptation for pancreatic cancer: adapt when D50 of GTV < 38 Gy(RBE) or V38 of any OAR_PRV > 0.5 cc; daily adaptation improved target coverage and TCP.

Retrospective planning study of 10 pancreatic cancer patients previously treated with X-ray SBRT, in which simulated stereotactic body proton therapy (two posterior oblique beams at 150 degrees and 210 degrees, robust optimization) was re-planned fraction-by-fraction using daily CT-based dose evaluation (DDE). Adaptation was triggered when D50 of GTV fell below 38 Gy(RBE) (95% of the 40 Gy(RBE) prescription) or when V38 of any OAR_PRV exceeded 0.5 cc; non-adaptation (NA) and daily adaptation (DA) were compared on dose-volume metrics, DIR-accumulated dose, TCP and LKB-model NTCP. Adaptation was required in 21 of 50 fractions (42%, mean 2.1 per patient), DA significantly improved target coverage and TCP, and OAR doses were maintained or reduced with no significant NTCP difference.

## Run & Reproduce Locally

This neuro-symbolic AI study and its underlying knowledge module are indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1/)** to inspect the hosted study overview, neuro-symbolic reasoning trace, and benchmark reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending data to external cloud APIs.
- **Download YPipe (Free Community Edition):** Install **[YPipe for macOS, Windows, or Linux](https://ypipe.com/download)** to evaluate inputs 100% locally.
- **Connect Claude, ChatGPT, Cursor & AI Agents (MCP):** Inspect `knowledgemodule: "sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1"` via **[YPipe MCP Server (`https://ypipe.com/mcp`)](https://ypipe.com/mcp/)** (`ypipe_inspect_module`), and upgrade your `"ypipe"` MCP URL in-place to `http://127.0.0.1:12000/mcp` once YPipe is running locally for full deterministic `ypipe_evaluate` execution.

### Verification Summary

- **Verification Gate:** **VERIFIED** (`44/44` simulation tests passed · `2072` ontology triples · `135` symbolic rules)

## Neuro-Symbolic AI Execution in YPipe

This retrospective planning study quantifies when fraction-specific plan adaptation is required in five-fraction stereotactic body proton therapy (SBPT) for pancreatic cancer, using daily CT-based dose evaluation (DDE) with rigid and deformable image registration and forward dose calculation. Deterministic triggers are D50(GTV) >= 38 Gy(RBE) (95% of the 40 Gy(RBE) prescription) and V38(OAR_PRV) < 0.5 cc, with planning objectives D90(CTV_EVAL) >= 40 Gy(RBE), D2(CTV_EVAL) 48-50 Gy(RBE), and V33 < 0.5 cc for stomach, duodenum, small and large bowel. Daily adaptation was required in 21 of 50 fractions (mean 2.1 adaptations per patient), significantly improved target coverage and TCP, and produced no significant NTCP increase for any GI organ at risk.

Unlike prompt-only RAG pipelines that approximate numeric cutoffs and multi-condition exclusions with token probabilities, **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Neural Perception (`800M–32B` Local Models):** Extracts structured parameter values and canonical entity synonyms from unstructured notes, documents, or conversation turns.
2. **Deterministic Symbolic Reasoning (`YPipe Manifold Engine`):** Evaluates deterministic formulas, half-open `[min, max)` parameter ranges, RDF/SKOS class hierarchies (`.triples.ypipe`), and prioritized `CoreRule` logic (`.rules.ypipe`) with verbatim `[module/ruleId]` evidence provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Runs locally or on-premise inside **YAgent** conversational agents and **SmartPipes** visual workflows with full **GDPR** and **EU AI Act** data sovereignty — zero sensitive data leaves your infrastructure.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - uri: "./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1/sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.knowledgemodule.ypipe"
      version: "latest"
```

Download **[YPipe Free (macOS, Windows, Linux)](https://ypipe.com/download)** or connect your AI assistant via the **[YPipe MCP Server](https://ypipe.com/mcp/)** (`https://ypipe.com/mcp` → local `http://127.0.0.1:12000/mcp`).

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.knowledgemodule.ypipe` loaded to test deterministic rule firing and verbatim source citations:

### 1. Run daily dose evaluation triggers for the current fraction

```text
Using the daily CT dose evaluation, check whether D50 of GTV is >= 38 Gy(RBE) (95% of the 40 Gy(RBE) prescription) and whether V38 of every OAR_PRV is < 0.5 cc, and state whether adaptive replanning is required.
```

### 2. Assess target coverage against SBPT planning objectives

```text
Evaluate D90 of CTV_EVAL against the 40 Gy(RBE) objective (acceptable fallback 36 to <40 Gy(RBE)), D2 of CTV_EVAL against 48-50 Gy(RBE), and D99 of CTV against 33 Gy(RBE) (acceptable fallback 30 to <33 Gy(RBE)).
```

### 3. Check gastrointestinal OAR and PRV dose-volume constraints

```text
For stomach, duodenum, small bowel, and large bowel (and their 5-mm PRVs), determine whether V33 and V38 are each < 0.5 cc and flag any constraint breach, including the stomach_PRV overlap exception.
```

### 4. Compute TCP and LKB NTCP for the course

```text
Compute tumor control probability from D90 of CTV_EVAL (alpha/beta 10 Gy, three-fraction equivalent) and normal tissue complication probability for each GI organ at risk with the Lyman-Kutcher-Burman model (alpha/beta 4 Gy, tabulated TD50, m, n) from DIR-accumulated dose.
```

### 5. Estimate the required adaptation frequency

```text
Estimate how many of the five fractions require adaptive replanning for this patient, benchmarked against the observed 42% adaptation rate (21 of 50 fractions, mean 2.1 adaptations per patient).
```

## Parameters, Ranges & Deterministic Formulas

| Parameter | Type & Unit | Ranges / Enum / Formula | Description |
| --- | --- | --- | --- |
| `patient_age` | number (years) | `younger_adult`: [0.0, 65.0), `older_adult`: [65.0, 120.0), `below_cohort_range`: [0.0, 51.0), `within_cohort_range`: [51.0, 90.0), `above_cohort_range`: [90.0, 120.0) | Age of the pancreatic cancer patient at the time of the planning study (cohort range [51, 90) years, median 78.5 years). |
| `tumor_location` | string | Enum: `head`, `body`, `body_tail`, `tail` | Anatomic subsite of the pancreatic tumor as recorded in the patient characteristics table. |
| `gtv_volume_cc` | number (cc) | `small`: [0.0, 5.0), `intermediate`: [5.0, 10.0), `large`: [10.0, 50.0), `large_volume`: [10.0, 20.0), `very_large_volume`: [20.0, 60.0), `below_observed_range`: [0.0, 1.0), `within_observed_range`: [1.0, 15.1), `above_observed_range`: [15.1, 200.0) | Gross tumor volume contoured on plain CT with reference to contrast-enhanced CT and positron emission tomography images (cohort range [1.0, 15.1) cc). |
| `ctv_volume_cc` | number (cc) | Formula: `ctv_volume_cc = gtv_volume_cc + tvi_volume_cc`; `small`: [0.0, 5.0), `intermediate`: [5.0, 10.0), `large`: [10.0, 50.0), `large_volume`: [10.0, 20.0), `very_large_volume`: [20.0, 60.0), `below_observed_range`: [0.0, 1.8), `within_observed_range`: [1.8, 18.7), `above_observed_range`: [18.7, 300.0) | Clinical target volume defined as GTV plus tumor-vessel interface (major vessels within 5 mm of the GTV) (cohort range [1.8, 18.7) cc). |
| `prior_xray_sbrt` | boolean | — | Whether the patient previously underwent X-ray stereotactic body radiation therapy for pancreatic cancer, providing the CT dataset reused for proton plan simulation. |
| `fiducial_marker_implanted` | boolean | — | Whether fiducial markers were implanted near the tumor before treatment planning CT imaging, as required by the institutional real-time tumor tracking workflow. |
| `respiratory_gating_tracking` | boolean | — | Whether gating irradiation with real-time tumor tracking is employed to preserve dose uniformity despite respiratory motion and to avoid unnecessary excess dose to surrounding normal tissue. |
| `daily_ct_available` | boolean | — | Whether daily CT (dCT) images were acquired on the treatment day in a dedicated CT room, enabling rigid and deformable registration and forward dose calculation for daily dose evaluation. |
| `number_of_fractions` | number (count) | `single_fraction`: [1.0, 2.0), `hypofractionated_course`: [2.0, 6.0), `hypofractionated`: [1.0, 6.0), `conventional`: [6.0, 40.0), `partial_course`: [1.0, 5.0), `hypo_fractionated_course`: [5.0, 10.0), `conventional_fractionation`: [10.0, 40.0), `below_prescribed`: [0.0, 5.0), `prescribed`: [5.0, 6.0), `above_prescribed`: [6.0, 20.0), `above_prescribed_course`: [6.0, 30.0) | Number of prescribed fractions in the simulated SBPT course (five fractions per patient; 50 fractions across 10 patients). |
| `fraction_ordinal` | number (count) | `first_fraction`: [1.0, 2.0), `intermediate_fraction`: [2.0, 5.0), `final_fraction`: [5.0, 6.0) | Ordinal treatment day on which daily dose evaluation is performed and the initial plan or adaptive plan is selected; the first fraction uses the initial plan, later fractions use the latest delivered candidate plan. |
| `prescribed_dose_gy_rbe` | number (Gy(RBE)) | `subprescription`: [0.0, 40.0), `prescribed`: [40.0, 60.0), `above_prescription`: [60.0, 120.0), `escalated_prescription`: [40.0, 120.0), `meets_prescription`: [40.0, 100.0) | Prescribed dose defined as D90 of at least 40 Gy(RBE) to CTV_EVAL, delivered in five fractions. |
| `rbe_value` | number (ratio) | `photon_reference`: [0.0, 1.0), `proton_default`: [1.0, 1.1), `low`: [0.0, 1.1), `assumed`: [1.1, 2.0), `elevated_rbe_assumption`: [1.2, 3.0), `standard`: [1.1, 1.2), `elevated`: [1.2, 2.0) | Relative biological effectiveness assumed for proton beams when expressing the prescribed dose and dose-volume constraints in Gy(RBE). |
| `coverage_percent` | number (%) | `hot_spot_percentile`: [0.0, 10.0), `median_percentile`: [10.0, 50.0), `near_total_coverage_percentile`: [50.0, 99.0), `total_coverage_percentile`: [99.0, 100.0) | Percent of the target volume covered by the reported minimum dose in a D-x dose-volume metric (90 for D90 of CTV_EVAL, 99 for D99 of CTV, 50 for D50 of GTV, 2 for D2 of CTV_EVAL). |
| `minimum_dose_gy_rbe` | number (Gy(RBE)) | `very_low_dose`: [0.0, 30.0), `constraint_range_dose`: [30.0, 50.0), `high_dose`: [50.0, 120.0) | Minimum RBE-weighted dose covering the specified coverage_percent of a target or organ volume, as read from the dose-volume histogram of the evaluated plan. |
| `d90_ctv_eval_gy_rbe` | number (Gy(RBE)) | Formula: `d90_ctv_eval_gy_rbe = minimum_dose_gy_rbe * coverage_percent / 90.0`; `unacceptable`: [0.0, 36.0), `objective_met`: [40.0, 100.0), `meets_prescription`: [40.0, 60.0), `above_prescription`: [50.0, 80.0), `acceptable`: [36.0, 40.0) | Minimum dose covering 90% of the CTV_EVAL volume (CTV excluding the GI tract plus a 5-mm margin); planning objective >= 40 Gy(RBE) with an acceptable range of 36-<40 Gy(RBE). |
| `d2_ctv_eval_gy_rbe` | number (Gy(RBE)) | Formula: `d2_ctv_eval_gy_rbe = minimum_dose_gy_rbe * coverage_percent / 2.0`; `below_range`: [0.0, 48.0), `within_range`: [48.0, 50.0), `above_range`: [50.0, 80.0), `above_target_band`: [50.0, 100.0) | Minimum dose covering 2% of the CTV_EVAL volume, constrained to [48, 50) Gy(RBE) in the SBPT simulation objectives to limit hot spots. |
| `d99_ctv_gy_rbe` | number (Gy(RBE)) | Formula: `d99_ctv_gy_rbe = minimum_dose_gy_rbe * coverage_percent / 99.0`; `meets_objective`: [33.0, 60.0), `objective_met`: [33.0, 45.0), `above_objective`: [45.0, 80.0), `unacceptable`: [0.0, 30.0), `acceptable`: [30.0, 33.0), `meets_criterion`: [33.0, 100.0) | Minimum dose covering 99% of the CTV volume; objective D99 > 33 Gy(RBE), with an acceptable range of 30 to < 33 Gy(RBE) when target and GI OAR constraints cannot both be met. |
| `d50_gtv_gy_rbe` | number (Gy(RBE)) | Formula: `d50_gtv_gy_rbe = minimum_dose_gy_rbe * coverage_percent / 50.0`; `adequate`: [38.0, 60.0), `trigger_margin_band`: [38.0, 40.0), `objective_met`: [40.0, 50.0), `above_objective`: [50.0, 80.0), `underdosed`: [0.0, 38.0), `target_adequate`: [38.0, 100.0), `meets_planning_criterion`: [40.0, 100.0) | Minimum dose covering 50% of the GTV volume, selected as the daily adaptation trigger metric because it is less sensitive to inter-fractional GI organ displacement than D90 of CTV_EVAL; trigger threshold 38 Gy(RBE) (95% of the 40 Gy(RBE) prescription). |
| `d50_gtv_trigger_threshold_gy_rbe` | number (Gy(RBE)) | Formula: `d50_gtv_trigger_threshold_gy_rbe = 0.95 * prescribed_dose_gy_rbe`; `below_prescription_fraction`: [0.0, 38.0), `trigger_threshold`: [38.0, 60.0) | Adaptive replanning trigger threshold for D50 of GTV, defined as 95% of the 40 Gy(RBE) prescription (38 Gy(RBE)); adaptation is required when the evaluated D50 of GTV falls below this threshold. |
| `dose_threshold_gy_rbe` | number (Gy(RBE)) | `v33_threshold_band`: [0.0, 33.0), `v38_threshold_band`: [33.0, 38.0), `above_prescription_threshold`: [38.0, 120.0) | RBE-weighted dose threshold used to define a dose-volume constraint metric: 33 Gy(RBE) for V33 of a gastrointestinal organ at risk and 38 Gy(RBE) for V38 of a planning at-risk volume. |
| `oar_volume_cc` | number (cc) | `small_oar_volume`: [0.0, 50.0), `large_oar_volume`: [50.0, 500.0) | Volume of the evaluated gastrointestinal organ at risk or of its planning at-risk volume, used as the denominator for dose-volume constraint metrics such as V33 and V38. |
| `v33_oar_cc` | number (cc) | Formula: `v33_oar_cc = oar_volume_cc * dose_threshold_gy_rbe / 33.0`; `compliant`: [0.0, 0.5), `breach`: [0.5, 50.0), `severe_breach`: [5.0, 50.0) | Volume of the gastrointestinal organ at risk receiving more than 33 Gy(RBE); the OAR dose-volume constraint referenced generically as 'OARs constraints' in the abstract. |
| `v38_oar_prv_cc` | number (cc) | Formula: `v38_oar_prv_cc = oar_volume_cc * dose_threshold_gy_rbe / 38.0`; `compliant`: [0.0, 0.5), `breach`: [0.5, 50.0), `severe_breach`: [5.0, 50.0) | Volume of each planning at-risk volume receiving more than 38 Gy(RBE), constrained to less than 0.5 cc; this is the OAR criterion used to trigger adaptive replanning. |
| `d0_5_oar_gy_rbe` | number (Gy(RBE)) | `low_point_dose`: [0.0, 33.0), `intermediate_point_dose`: [33.0, 38.0), `high_point_dose`: [38.0, 80.0), `low`: [0.0, 38.0), `elevated`: [38.0, 100.0) | Maximum dose delivered to a 0.5 cc volume within the organ of interest, calculated to evaluate organ-at-risk doses in more detail. |
| `evaluated_oar` | string | Enum: `stomach`, `duodenum`, `small_bowel`, `large_bowel`, `stoduo`, `stomach_prv` | Gastrointestinal organ at risk under dose evaluation; the abstract emphasizes that OAR doses, particularly the GI tract, were reduced with daily adaptation. |
| `prv_margin_mm` | number (mm) | `no_prv_margin`: [0.0, 0.1), `minimal_prv_margin`: [0.1, 3.0), `recommended_prv_margin`: [3.0, 5.0), `extended_prv_margin`: [5.0, 15.0), `excessive_beyond_reported_range`: [15.0, 20.0) | Planning at-risk volume margin added around each GI organ at risk to provide dosimetric robustness against intra-fractional motion (5 mm applied in this study; [3, 5) mm reported during online adaptive radiation therapy). Ranges form a single disjoint partition of the margin domain: margins below 3 mm are insufficient for intra-fractional GI motion, [3, 5) mm is the recommended/reported range used here, and larger expansions are increasingly excessive. |
| `setup_error_mm` | number (mm) | `protocol_setup_error`: [5.0, 8.0), `excessive_setup_error`: [8.0, 20.0), `low`: [0.0, 5.0), `worst_case`: [5.0, 10.0), `high`: [10.0, 30.0), `exceeds_modeled_scenario`: [5.0, 20.0) | Setup error scenario incorporated into the worst-case robust optimization of the proton plan for CTV_EVAL. |
| `range_uncertainty_percent` | number (%) | `low`: [0.0, 3.5), `standard`: [3.5, 5.0), `high`: [5.0, 15.0) | Plus or minus range uncertainty associated with patient stopping power ratio estimation included in the worst-case robust optimization scenario. |
| `adaptation_events_per_patient` | number (count) | `none`: [0.0, 1.0), `occasional`: [1.0, 3.0), `frequent`: [3.0, 6.0) | Number of adaptive replanning events executed for one patient across the five-fraction course; the source concludes an average of 2.1 per patient is the appropriately frequent adaptation level. |
| `tvi_volume_cc` | number (cc) | `minimal_interface`: [0.0, 1.0), `moderate_interface`: [1.0, 5.0), `extensive_interface`: [5.0, 30.0) | Tumor-vessel interface volume, defined as the major vessels within 5 mm of the gross tumor volume, added to the GTV to form the clinical target volume. |
| `tvi_margin_mm` | number (mm) | `no_interface_margin`: [0.0, 5.0), `protocol_margin`: [5.0, 10.0), `extended_margin`: [10.0, 30.0) | Radial distance from the gross tumor volume within which major vessels are considered part of the tumor-vessel interface. |
| `ctv_eval_margin_mm` | number (mm) | `no_margin`: [0.0, 5.0), `protocol_margin`: [5.0, 10.0), `extended_margin`: [10.0, 30.0) | Isotropic margin added to the gastrointestinal-tract-free clinical target volume to construct CTV_EVAL for robust optimization. |
| `fasting_duration_h` | number (h) | `insufficient_fast`: [0.0, 6.0), `protocol_fast`: [6.0, 12.0), `prolonged_fast`: [12.0, 48.0) | Minimum pre-scan fasting period required before planning CT acquisition to standardize gastrointestinal gas pattern and organ position. |
| `marker_position_deviation_mm` | number (mm) | `within_two_slices`: [0.0, 4.0), `beyond_two_slices`: [4.0, 20.0) | Cranio-caudal deviation of the fiducial marker position relative to bone structure between breath-hold planning CT and the exhalation phase of the 4DCT; must be within two slices (approximately 4 mm) to validate the planning workflow. |
| `beam_angle_deg` | number (degrees) | `anterior_beam`: [0.0, 120.0), `posterior_oblique_beam`: [120.0, 240.0), `opposing_beam`: [240.0, 360.0), `anterior_sector`: [0.0, 90.0), `right_oblique_posterior`: [90.0, 180.0), `left_oblique_posterior`: [180.0, 270.0), `posterior_sector`: [270.0, 360.0) | Oblique posterior proton beam angle selected for multi-field optimization; 150 and 210 degrees were used to minimize changes in water equivalent thickness along the beam path. |
| `alpha_beta_tcp_gy` | number (Gy) | `low`: [0.0, 10.0), `tumor_standard`: [10.0, 20.0) | Linear-quadratic alpha/beta ratio used to convert accumulated doses to a three-fraction equivalent before logistic tumor control probability modeling. |
| `alpha_beta_ntcp_gy` | number (Gy) | `low`: [0.0, 4.0), `late_tissue_standard`: [4.0, 10.0) | Linear-quadratic alpha/beta ratio used to convert cumulative physical dose into an equivalent dose in 2 Gy(RBE) per fraction for gastrointestinal organs at risk (stomach, duodenum, small bowel, stoduo). |
| `tcp_tcd50_gy` | number (Gy) | `low`: [0.0, 50.0), `typical`: [50.0, 200.0) | Tumor control dose required when the tumor control probability equals 50%, used in the logistic TCP formula together with the prescription dose and slope parameter g50. |
| `tcp_slope_g50` | number (dimensionless) | `low`: [0.0, 1.0), `typical`: [1.0, 10.0) | Slope parameter of the logistic tumor control probability model applied to the three-fraction equivalent dose. |
| `lkb_td50_gy_rbe` | number (Gy(RBE)) | `low_td50`: [0.0, 60.0), `intermediate_td50`: [60.0, 200.0), `high_td50`: [200.0, 400.0), `below_lowest_td50`: [0.0, 52.5), `low_td50_range`: [52.5, 65.0), `mid_td50_range`: [65.0, 180.0), `high_td50_range`: [180.0, 299.1), `above_highest_td50`: [299.1, 400.0) | Lyman-Kutcher-Burman TD50 for the evaluated gastrointestinal organ at risk: the dose that produces a 50% complication probability assuming uniform distribution across the organ (tabulated values 52.5-299.1 Gy(RBE)). |
| `cumulative_physical_dose_gy_rbe` | number (Gy(RBE)) | `low_cumulative_dose`: [0.0, 40.0), `mid_cumulative_dose`: [40.0, 80.0), `high_cumulative_dose`: [80.0, 400.0) | Cumulative RBE-weighted physical dose accumulated across all fractions for the evaluated gastrointestinal organ at risk, obtained from deformable-image-registration-based dose accumulation before linear-quadratic conversion. |
| `d_i` | number (Gy(RBE)) | `low_dose_bin`: [0.0, 33.0), `constraint_dose_bin`: [33.0, 38.0), `high_dose_bin`: [38.0, 120.0) | Individual dose bin D_i of the organ dose-volume histogram, used both as the per-bin dose in the linear-quadratic EQD2 conversion and as the bin dose in the generalized equivalent uniform dose summation. |
| `eqd2_gy_rbe` | number (Gy(RBE)) | Formula: `eqd2_gy_rbe = cumulative_physical_dose_gy_rbe * (d_i + alpha_beta_ntcp_gy) / (2.0 + alpha_beta_ntcp_gy)`; `low`: [0.0, 40.0), `intermediate`: [40.0, 80.0), `high`: [80.0, 400.0) | Equivalent dose in 2 Gy(RBE) per fraction obtained by linear-quadratic conversion of the cumulative physical dose to each gastrointestinal organ at risk before NTCP calculation. |
| `v_i` | number (ratio) | `small_volume_fraction`: [0.0, 0.2), `moderate_volume_fraction`: [0.2, 0.6), `dominant_volume_fraction`: [0.6, 1.0) | Partial volume fraction v_i of the organ at risk receiving dose bin D_i in the dose-volume histogram, used as the weighting term of the generalized equivalent uniform dose summation. |
| `g_eud_gy_rbe` | number (Gy(RBE)) | Formula: `g_eud_gy_rbe = (v_i * d_i ^ (1.0 / lkb_volume_parameter_n)) ^ lkb_volume_parameter_n`; `low`: [0.0, 40.0), `intermediate`: [40.0, 80.0), `high`: [80.0, 400.0) | Generalized equivalent uniform dose computed from dose-volume histogram bins; the uniform dose producing the same complication probability as the actual dose distribution. |
| `gamma_pass_rate_percent` | number (%) | `below_acceptance`: [0.0, 99.0), `acceptable`: [99.0, 100.0) | Agreement between dose distributions calculated with the in-house daily dose evaluation tool and the treatment planning system, verified by 3D gamma analysis within a 1 mm/1% tolerance. |
| `dice_similarity_coefficient` | number (ratio) | `unacceptable_for_dose_accumulation`: [0.0, 0.89), `acceptable_for_dose_accumulation`: [0.89, 1.0) | Overlap similarity metric used as the acceptability threshold for intensity-based deformable image registration in dose accumulation; values above approximately 0.89 are considered acceptable for accumulated dose calculation. |
| `dir_algorithm` | string | Enum: `intensity_based`, `contour_based`, `hybrid_based` | Deformable image registration algorithm class used for ROI transfer and dose accumulation; intensity-based registration was used in this study, while contour-based and hybrid methods generally provide higher accuracy in the abdomen. |
| `ct_acquisition_condition` | string | Enum: `breath_hold_end_exhalation`, `free_breathing_gated`, `four_dimensional_ct` | Breathing/acquisition condition of the planning and daily CT datasets used for planning and daily dose evaluation; breath-hold end-exhalation CT was used rather than 4DCT. |
| `adaptive_workflow_mode` | string | Enum: `offline`, `online` | Scheduling mode of adaptive replanning relative to the treatment session; an offline daily adaptive strategy was assumed here, while online adaptive proton therapy is not available on commercial machines. |
| `water_equivalent_thickness_change` | number (mm) | `robust_low_variation`: [0.0, 5.0), `high_variation_requiring_replanning`: [5.0, 50.0) | Magnitude of change in water equivalent thickness along the proton beam path across fractions; minimized by selecting posterior oblique beam angles because of the steep dose fall-off beyond the tumor distal edge. |
| `offline_replanning_workload_hours` | number (h) | `minimal`: [0.0, 2.0), `moderate`: [2.0, 7.0), `reported_offline_replanning_burden`: [7.0, 24.0) | Additional clinician planning work required for offline adaptive replanning, reported as approximately 7 h, without prolonging the patient's treatment time on the treatment day. |
| `lkb_parameter_set` | string | Enum: `stomach_wall_pan`, `stomach_wall_burman`, `duodenum_pan`, `duodenum_holyoake`, `small_bowel_loops_burman`, `stoduo_pan` | Selected Lyman-Kutcher-Burman parameter set from Table 3, identifying the gastrointestinal organ at risk and the literature source supplying TD50, m, and n. |
| `lkb_slope_m` | number (dimensionless) | `steep_response`: [0.0, 0.35), `moderate_response`: [0.35, 0.5), `shallow_response`: [0.5, 1.0) | Slope parameter m of the Lyman-Kutcher-Burman dose-response curve (Table 3 values 0.07-0.51). |
| `lkb_volume_parameter_n` | number (dimensionless) | `serial_like`: [0.0, 0.1), `parallel_like`: [0.1, 0.25), `volume_dominant`: [0.25, 1.0) | Volume-effect parameter n of the Lyman-Kutcher-Burman model, indicating whether the tissue behaves as parallel or serial (Table 3 values 0.07-0.21). |
| `lkb_endpoint` | string | Enum: `gastric_bleed`, `ulceration_perforation`, `grade_3_or_higher_gi_toxicity`, `obstruction_perforation` | Clinical complication endpoint modeled by the selected Lyman-Kutcher-Burman parameter set, as listed in Table 3 and abbreviated in the Figure 7 legend (U/P, G3 >= GI tox, O/P). |

## Extracted Symbolic Rules & Evidence Provenance

- **`cohort_prior_sbrt_planning_premise`** (`AXIOM`, priority `28`) → `sbpt_planning_verdict = sbpt_planning_eligible` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "This retrospective planning study included 10 patients previously treated with X‐ray stereotactic body radiation therapy for pancreatic cancer."
- **`exclude_age_outside_cohort_range`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = excluded_outside_cohort_age` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / Patient characteristics
  > "Eligible patients aged 51–90 years (median, 78.5 years), comprising 8 males and 2 females."
- **`alert_age_outside_cohort_range`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = age_outside_cohort_range` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / Patient characteristics
  > "Eligible patients aged 51–90 years (median, 78.5 years), comprising 8 males and 2 females."
- **`exclude_missing_fiducial_marker`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = ineligible_disqualified` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / Patient characteristics
  > "Patients underwent fiducial marker implantation near the tumor before treatment planning computed tomography (CT) imaging."
- **`alert_missing_fiducial_marker`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = fiducial_marker_workflow_missing` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / Patient characteristics
  > "Patients underwent fiducial marker implantation near the tumor before treatment planning computed tomography (CT) imaging."
- **`exclude_marker_deviation_beyond_two_slices`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = ineligible_disqualified` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / CT data acquisition
  > "Experienced radiation oncologists reviewed the pCT images to verify that the marker position relative to the bone structure in the cranio‐caudal direction was within two slices (approximately 4 mm) compared with that in the exhalation phase of the 4DCT."
- **`exclude_daily_ct_unavailable`** (`CONSTRAINT`, priority `30`) → `adaptation_verdict = adaptation_evaluation_blocked` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "In this study, all simulation plans were generated assuming SBPT employing a commercial treatment planning system, VQA (Hitachi, Ltd., Japan), commissioned for the PROBEAT‐RT system (Hitachi, Ltd., Japan)."
- **`alert_daily_ct_unavailable`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = daily_ct_unavailable` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / Daily dose evaluation (DDE) and plan adaptation strategy
  > "Registration between the pCT and dCT was required to perform DDE."
- **`exclude_online_proton_adaptation`** (`CONSTRAINT`, priority `30`) → `management_pathway = online_proton_adaptation_out_of_scope` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Discussion
  > "Online adaptive proton therapy remains not available on commercial machines; however, its implementation is technically feasible, as similar systems have already been realized in X‐ray therapy, including Ethos (Varian Medical Systems, Palo Alto, CA), and MR‐guided radiation therapy platforms, including Unity (Elekta, Stockholm, Sweden)."
- **`compute_d90_ctv_eval_prescription_objective`** (`COMPUTE`, priority `25`) → `target_coverage_verdict = prescription_objective_met` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "The prescribed dose was D90 ≥ 40 Gy(RBE) to the CTV_EVAL (the CTV excluding the gastrointestinal [GI] tract plus a 5‐mm margin), delivered in five fractions."
- **`compute_d90_ctv_eval_acceptable_fallback`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = acceptable_fallback_coverage` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 2: Dose constraints for SBPT simulation
  > "CTV_EVAL | D90 ≥ 40 Gy(RBE) | 36 Gy(RBE)≤ D90 < 40 Gy(RBE)"
- **`exclude_d90_ctv_eval_unacceptable_underdosage`** (`CONSTRAINT`, priority `30`) → `target_coverage_verdict = unacceptable_underdosage` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 2: Dose constraints for SBPT simulation
  > "CTV_EVAL | D90 ≥ 40 Gy(RBE) | 36 Gy(RBE)≤ D90 < 40 Gy(RBE)"
- **`compute_d99_ctv_acceptable_fallback`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = acceptable_fallback_coverage` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / SBPT planning simulation
  > "In such cases, an acceptable CTV coverage range of 30 Gy(RBE) ≤ D99 < 33 Gy(RBE) was defined, and optimization was performed to achieve the highest possible target coverage within this range while maintaining the OAR dose constraints."
- **`compute_v33_oar_constraint_satisfied`** (`COMPUTE`, priority `24`) → `oar_constraint_verdict = oar_constraint_satisfied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / SBPT planning simulation
  > "Dose constraints for OARs were based on the report by Oars et al., specifying that the volume receiving more than 33 Gy(RBE) (V33) for the stomach, duodenum, small bowel, and large bowel should be less than 0.5 cc."
- **`compute_v38_prv_constraint_satisfied`** (`COMPUTE`, priority `24`) → `oar_constraint_verdict = oar_constraint_satisfied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / SBPT planning simulation
  > "The volume receiving more than 38 Gy(RBE) (V38) should be less than 0.5 cc for each PRV (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`exclude_v38_prv_constraint_breach`** (`CONSTRAINT`, priority `30`) → `oar_constraint_verdict = oar_constraint_breached` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / SBPT planning simulation
  > "The volume receiving more than 38 Gy(RBE) (V38) should be less than 0.5 cc for each PRV (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`alert_stomach_prv_overlap_exception`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = stomach_prv_overlap_exception` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Discussion
  > "The constraint for the stomach_PRV could not be satisfied with DA in patient 3 because of its overlap with the GTV (Figure S1), making it challenging to meet the constraint while maintaining adequate target coverage."
- **`compute_initial_plan_adequate`** (`COMPUTE`, priority `24`) → `adaptation_verdict = initial_plan_adequate` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "An adaptive plan (AP) was generated and applied to subsequent fractions if target coverage or organs at‐risk (OARs) constraints were not met; otherwise, the initial plan (IP) was employed."
- **`finding_target_underdosage_trigger`** (`INFERENCE`, priority `22`) → `adaptation_trigger_finding = gtv_d50_underdosage_trigger` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results / Daily dose evaluation
  > "Overall, among the 21 adapted fractions, 4.8% (1 fraction) were triggered by D50 underdosage for GTV, 85.7% (18 fractions) by OAR constraint violations, and 9.5% (2 fractions) by both criteria."
- **`finding_oar_constraint_trigger`** (`INFERENCE`, priority `22`) → `adaptation_trigger_finding = oar_prv_constraint_violation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results / Daily dose evaluation
  > "Overall, among the 21 adapted fractions, 4.8% (1 fraction) were triggered by D50 underdosage for GTV, 85.7% (18 fractions) by OAR constraint violations, and 9.5% (2 fractions) by both criteria."
- **`finding_dual_criterion_trigger`** (`INFERENCE`, priority `22`) → `adaptation_trigger_finding = dual_target_and_oar_trigger` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results / Daily dose evaluation
  > "Overall, among the 21 adapted fractions, 4.8% (1 fraction) were triggered by D50 underdosage for GTV, 85.7% (18 fractions) by OAR constraint violations, and 9.5% (2 fractions) by both criteria."
- **`route_adaptive_plan_generation`** (`NORMATIVE`, priority `22`) → `management_pathway = daily_adaptation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "An adaptive plan (AP) was generated and applied to subsequent fractions if target coverage or organs at‐risk (OARs) constraints were not met; otherwise, the initial plan (IP) was employed."
- **`no_adaptation_initial_plan_delivered`** (`NORMATIVE`, priority `10`) → `management_pathway = non_adaptation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "An adaptive plan (AP) was generated and applied to subsequent fractions if target coverage or organs at‐risk (OARs) constraints were not met; otherwise, the initial plan (IP) was employed."
- **`recommend_adaptation_frequency_two_point_one`** (`NORMATIVE`, priority `18`) → `adaptation_frequency_recommendation = 2.1` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results
  > "Across 50 fractions, plan adaptation was necessary in 21 fractions (42%), with a mean of 2.1 adaptations per patient."
- **`compute_tcp_from_d90_ctv_eval`** (`COMPUTE`, priority `24`) → `tcp_percent = 85.0`
  - _Section:_ Results / TCP-NTCP models
  > "The median (minimum–maximum range) of TCP for CTV_EVAL was 83.8% (81.2%–85.9%) for NA and 85.0% (82.2%–88.0%) for DA."
- **`compare_da_improves_target_coverage`** (`INFERENCE`, priority `20`) → `therapy_recommendation = daily_adaptation_recommended`
  - _Section:_ Results
  > "In the accumulated dose, DA led to a significantly higher D90 of CTV_EVAL (p < 0.05), whereas doses to the OARs demonstrated no significant differences between strategies."
- **`compare_da_tcp_improvement_no_ntcp_increase`** (`INFERENCE`, priority `20`) → `tcp_percent = 85.0`
  - _Section:_ Results
  > "TCP was significantly improved with DA, whereas NTCP demonstrated no significant differences for any OARs."
- **`recommend_dde_guided_plan_adaptation`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = dde_guided_plan_adaptation`
  - _Section:_ Conclusions
  > "This study indicated that performing DDE on daily CT images and applying plan adaptation could help maintain or improve target dose coverage while reducing doses to the OARs."
- **`proc_daily_dose_evaluation_sequence`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "Daily dose evaluation (DDE) was performed using five daily CT (dCT) images per patient. An adaptive plan (AP) was generated and applied to subsequent fractions if target coverage or organs at‐risk (OARs) constraints were not met; otherwise, the initial plan (IP) was employed."
- **`proc_adaptive_plan_generation_routing`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods
  > "An adaptive plan (AP) was generated and applied to subsequent fractions if target coverage or organs at‐risk (OARs) constraints were not met; otherwise, the initial plan (IP) was employed."
- **`proc_na_da_strategy_comparison`** (`PROCEDURAL`, priority `14`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Methods / Results
  > "Non‐adaptation (NA) and daily adaptation (DA) strategies were compared in terms of dose‐volume metrics, accumulated doses, tumor control probability (TCP), and normal tissue complication probability (NTCP)."
- **`alert_fiducial_marker_missing`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = fiducial_marker_not_implanted` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Patient characteristics
  > "Patients underwent fiducial marker implantation near the tumor before treatment planning computed tomography (CT) imaging."
- **`exclude_missing_fiducial_marker_c3`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = ineligible_workflow_prerequisite_missing` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Patient characteristics
  > "Patients underwent fiducial marker implantation near the tumor before treatment planning computed tomography (CT) imaging."
- **`alert_real_time_gating_absent`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = real_time_tracking_gating_absent` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Patient characteristics
  > "Gating irradiation with real time tumor tracking is employed at our hospital to mitigate the reduction of dose uniformity due to respiratory motion and prevent unnecessary excess dose to surrounding normal tissues."
- **`exclude_gating_tracking_absent`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = ineligible_motion_management_missing`
  - _Section:_ Patient characteristics
  > "Gating irradiation with real time tumor tracking is employed at our hospital to mitigate the reduction of dose uniformity due to respiratory motion and prevent unnecessary excess dose to surrounding normal tissues."
- **`alert_marker_deviation_beyond_two_slices`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = marker_deviation_exceeds_two_slices` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ CT data acquisition
  > "Experienced radiation oncologists reviewed the pCT images to verify that the marker position relative to the bone structure in the cranio‐caudal direction was within two slices (approximately 4 mm) compared with that in the exhalation phase of the 4DCT."
- **`exclude_marker_deviation_beyond_two_slices_c3`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = excluded_planning_workflow_invalid` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ CT data acquisition
  > "Experienced radiation oncologists reviewed the pCT images to verify that the marker position relative to the bone structure in the cranio‐caudal direction was within two slices (approximately 4 mm) compared with that in the exhalation phase of the 4DCT."
- **`alert_insufficient_prescan_fast`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = prescan_fast_below_six_hours` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ CT data acquisition
  > "After a minimum 6‐h fast, patients were immobilized with a vacuum cushion, and both plain and contrast‐enhanced CT scans with a 2‐mm slice thickness were obtained during breath‐hold at end‐exhalation and utilized as pCT images."
- **`exclude_insufficient_prescan_fast`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = excluded_protocol_fast_inadequate`
  - _Section:_ CT data acquisition
  > "After a minimum 6‐h fast, patients were immobilized with a vacuum cushion, and both plain and contrast‐enhanced CT scans with a 2‐mm slice thickness were obtained during breath‐hold at end‐exhalation and utilized as pCT images."
- **`alert_ct_condition_not_breath_hold`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = planning_ct_not_breath_hold`
  - _Section:_ CT data acquisition
  > "After a minimum 6‐h fast, patients were immobilized with a vacuum cushion, and both plain and contrast‐enhanced CT scans with a 2‐mm slice thickness were obtained during breath‐hold at end‐exhalation and utilized as pCT images."
- **`eligible_adult_sbpt_planning_candidate`** (`INFERENCE`, priority `29`) → `sbpt_planning_verdict = eligible_for_sbpt_planning`
  - _Section:_ Patient characteristics
  > "This retrospective planning study included 10 patients who underwent X‐ray SBRT for pancreatic cancer at Hokkaido University Hospital from September 2020 to June 2022."
- **`axiom_ctv_defined_as_gtv_plus_tvi`** (`AXIOM`, priority `28`) → `sbpt_planning_verdict = ctv_gtv_plus_tumor_vessel_interface` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Volume delineation of target and OARs
  > "Major vessels within 5 mm of the GTV refer to the tumor‐vessel interface (TVI), and the clinical target volume (CTV) was defined as the combination of the GTV and TVI."
- **`axiom_ctv_eval_gi_excluded_plus_margin`** (`AXIOM`, priority `28`) → `target_coverage_verdict = ctv_eval_gi_excluded_plus_margin` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Volume delineation of target and OARs
  > "CTV_EVAL refers to the CTV excluding the GI tract plus a 5‐mm margin, to address the potential conflict between CTV coverage and OAR dose constraints when the CTV and GI tract are in proximity."
- **`axiom_gi_tracts_defined_as_oars`** (`AXIOM`, priority `27`) → `oar_constraint_verdict = gi_tract_defined_as_oar` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Volume delineation of target and OARs
  > "GI tracts (stomach, duodenum, small bowel, and large bowel) were defined as OARs, and a 5‐mm planning at‐risk volume (PRV) margin was added to each OAR (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`normative_apply_five_mm_prv_margin`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = apply_five_mm_prv_margin` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Volume delineation of target and OARs
  > "GI tracts (stomach, duodenum, small bowel, and large bowel) were defined as OARs, and a 5‐mm planning at‐risk volume (PRV) margin was added to each OAR (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`compute_robust_optimization_worst_case`** (`COMPUTE`, priority `24`) → `sbpt_planning_verdict = robust_optimization_worst_case_applied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "Consistent with our clinical protocol, we performed robust optimization for the CTV_EVAL utilizing a worst‐case scenario that considered a 5‐mm setup error and a ± 3.5% range uncertainty associated with patient stopping power ratio estimation."
- **`compute_posterior_oblique_beam_selection`** (`COMPUTE`, priority `22`) → `sbpt_planning_verdict = posterior_oblique_beams_selected`
  - _Section:_ SBPT planning simulation
  > "Two oblique beam angles—150° and 210°—were used 18 , 19 and optimized with multi‐field optimization for CTV_EVAL."
- **`compute_prescription_rbe_assumption`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = prescription_forty_gy_rbe_five_fractions` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "The dose prescription was D90 (minimum dose covering 90% of the volume) of at least 40 Gy(relative biological effectiveness [RBE]) for the CTV_EVAL in five fractions, assuming an RBE of 1.1."
- **`target_coverage_objective_satisfied`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = coverage_objective_satisfied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "The dose prescription was D90 (minimum dose covering 90% of the volume) of at least 40 Gy(relative biological effectiveness [RBE]) for the CTV_EVAL in five fractions, assuming an RBE of 1.1."
- **`target_coverage_acceptable_fallback_applied`** (`COMPUTE`, priority `23`) → `target_coverage_verdict = acceptable_fallback_coverage`
  - _Section:_ SBPT planning simulation
  > "In such cases, an acceptable CTV coverage range of 30 Gy(RBE) ≤ D99 < 33 Gy(RBE) was defined, and optimization was performed to achieve the highest possible target coverage within this range while maintaining the OAR dose constraints."
- **`target_coverage_objective_unachievable`** (`COMPUTE`, priority `23`) → `target_coverage_verdict = coverage_objective_unachievable`
  - _Section:_ SBPT planning simulation
  > "Predefined acceptable criteria were applied when the prescribed planning objectives could not be simultaneously satisfied due to anatomical proximity between the target and adjacent GI OARs."
- **`alert_v33_constraint_breach`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = oar_v33_constraint_breach` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "Dose constraints for OARs were based on the report by Oars et al., 17 specifying that the volume receiving more than 33 Gy(RBE) (V33) for the stomach, duodenum, small bowel, and large bowel should be less than 0.5 cc."
- **`exclude_v33_constraint_breach`** (`CONSTRAINT`, priority `30`) → `oar_constraint_verdict = oar_constraint_breached` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "Dose constraints for OARs were based on the report by Oars et al., 17 specifying that the volume receiving more than 33 Gy(RBE) (V33) for the stomach, duodenum, small bowel, and large bowel should be less than 0.5 cc."
- **`alert_v38_prv_constraint_breach`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = prv_v38_constraint_breach` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "The volume receiving more than 38 Gy(RBE) (V38) should be less than 0.5 cc for each PRV (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`exclude_v38_prv_constraint_breach_c3`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = oar_prv_constraint_breached` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "The volume receiving more than 38 Gy(RBE) (V38) should be less than 0.5 cc for each PRV (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`oar_constraint_adherence_confirmed`** (`INFERENCE`, priority `21`) → `oar_constraint_verdict = oar_constraints_satisfied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "Dose constraints for OARs were based on the report by Oars et al., 17 specifying that the volume receiving more than 33 Gy(RBE) (V33) for the stomach, duodenum, small bowel, and large bowel should be less than 0.5 cc."
- **`normative_oar_constraints_highest_priority`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = oar_constraints_highest_priority` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SBPT planning simulation
  > "The dose constraints for OARs were given the highest priority during plan optimization."
- **`alert_daily_ct_unavailable_c3`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = daily_ct_not_acquired`
  - _Section:_ SBPT planning simulation
  > "In this study, all simulation plans were generated assuming SBPT employing a commercial treatment planning system, VQA (Hitachi, Ltd., Japan), commissioned for the PROBEAT‐RT system (Hitachi, Ltd., Japan)."
- **`exclude_online_adaptive_proton_unavailable`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = online_proton_out_of_scope`
  - _Section:_ DISCUSSION (Turn 1 full text)
  > "Online adaptive proton therapy remains not available on commercial machines; however, its implementation is technically feasible, as similar systems have already been realized in X‐ray therapy, including Ethos (Varian Medical Systems, Palo Alto, CA), and MR‐guided radiation therapy platforms, including Unity (Elekta, Stockholm, Sweden)."
- **`no_adaptation_pathway_without_dde`** (`NORMATIVE`, priority `16`) → `therapy_recommendation = perform_daily_dose_evaluation`
  - _Section:_ SBPT planning simulation
  > "Experienced radiation oncologists approved the generated plan, defined as the initial plan (IP)."
- **`proc_execute_planning_ct_acquisition_and_marker_verification`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Patient characteristics / CT data acquisition
  > "After a minimum 6‐h fast, patients were immobilized with a vacuum cushion, and both plain and contrast‐enhanced CT scans with a 2‐mm slice thickness were obtained during breath‐hold at end‐exhalation and utilized as pCT images. However, treatment beams were delivered with respiratory gating at the end‐exhalation phase under free‐breathing conditions; thus, confirming that the marker position at end‐exhalation did not significantly deviate between breath‐hold and natural exhalation was essential. Therefore, four‐dimensional CT (4DCT) employing a real time position management system (Varian Medical Systems, Palo Alto, CA) was concurrently performed. Experienced radiation oncologists reviewed the pCT images to verify that the marker position relative to the bone structure in the cranio‐caudal direction was within two slices (approximately 4 mm) compared with that in the exhalation phase of the 4DCT."
- **`proc_execute_sbpt_planning_simulation_and_initial_plan_approval`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Volume delineation of target and OARs / SBPT planning simulation
  > "Major vessels within 5 mm of the GTV refer to the tumor‐vessel interface (TVI), and the clinical target volume (CTV) was defined as the combination of the GTV and TVI. 17 CTV_EVAL refers to the CTV excluding the GI tract plus a 5‐mm margin, to address the potential conflict between CTV coverage and OAR dose constraints when the CTV and GI tract are in proximity. GI tracts (stomach, duodenum, small bowel, and large bowel) were defined as OARs, and a 5‐mm planning at‐risk volume (PRV) margin was added to each OAR (stomach_PRV, duodenum_PRV, small bowel_PRV, and large bowel_PRV)."
- **`daily_ct_prerequisite_missing`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = adaptation_blocked_no_daily_ct` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "Registration between the pCT and dCT was required to perform DDE."
- **`daily_ct_missing_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = daily_ct_unavailable_dde_blocked` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "DDE was performed on daily CT (dCT) images acquired in a dedicated CT room separate from the proton treatment room."
- **`in_house_dde_tool_gamma_validation`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = excluded_dde_tool_unvalidated` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The 3D gamma analysis revealed that dose distributions calculated with the in‐house tool and VQA demonstrated over 99% agreement within a 1 mm/1% tolerance."
- **`in_house_dde_tool_gamma_validated`** (`INFERENCE`, priority `20`) → `sbpt_planning_verdict = dde_dose_calculation_validated` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "This tool employs the same calculation algorithm as the VQA used for treatment planning."
- **`oar_prv_v38_constraint_breach`** (`CONSTRAINT`, priority `30`) → `adaptation_verdict = adaptation_required` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The criterion for OARs was that the V38 (the volume receiving more than 38 Gy[RBE]) of each OAR_PRV should be less than 0.5 cc."
- **`oar_prv_v38_breach_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = oar_prv_v38_constraint_breach` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The criterion for OARs was that the V38 (the volume receiving more than 38 Gy[RBE]) of each OAR_PRV should be less than 0.5 cc."
- **`oar_prv_v38_constraint_satisfied`** (`INFERENCE`, priority `20`) → `oar_constraint_verdict = oar_prv_constraint_satisfied` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The criterion for OARs was that the V38 (the volume receiving more than 38 Gy[RBE]) of each OAR_PRV should be less than 0.5 cc."
- **`gtv_d50_underdosage_trigger`** (`CONSTRAINT`, priority `30`) → `adaptation_verdict = adaptation_required` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The criterion for the target was that the minimum dose covering 50% of the volume (D50) of the GTV should be 38 Gy(RBE) or higher."
- **`gtv_d50_underdosage_trigger_finding`** (`CONSTRAINT`, priority `30`) → `adaptation_trigger_finding = gtv_d50_underdosage` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results of DDE and plan adaptation
  > "Overall, among the 21 adapted fractions, 4.8% (1 fraction) were triggered by D50 underdosage for GTV, 85.7% (18 fractions) by OAR constraint violations, and 9.5% (2 fractions) by both criteria."
- **`oar_constraint_violation_trigger_finding`** (`CONSTRAINT`, priority `30`) → `adaptation_trigger_finding = oar_prv_constraint_violation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results of DDE and plan adaptation
  > "Overall, among the 21 adapted fractions, 4.8% (1 fraction) were triggered by D50 underdosage for GTV, 85.7% (18 fractions) by OAR constraint violations, and 9.5% (2 fractions) by both criteria."
- **`dual_criteria_trigger_finding`** (`CONSTRAINT`, priority `30`) → `adaptation_trigger_finding = both_criteria_violation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Results of DDE and plan adaptation
  > "Overall, among the 21 adapted fractions, 4.8% (1 fraction) were triggered by D50 underdosage for GTV, 85.7% (18 fractions) by OAR constraint violations, and 9.5% (2 fractions) by both criteria."
- **`adaptive_plan_generation_directive`** (`NORMATIVE`, priority `20`) → `management_pathway = daily_adaptation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The IP is delivered if all criteria are satisfied; otherwise, an adaptive plan (AP) is generated and delivered."
- **`initial_plan_delivery_when_criteria_met`** (`NORMATIVE`, priority `20`) → `management_pathway = initial_plan_delivery` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The IP is delivered if all criteria are satisfied; otherwise, an adaptive plan (AP) is generated and delivered."
- **`initial_plan_adequate_no_adaptation`** (`INFERENCE`, priority `20`) → `adaptation_verdict = initial_plan_adequate` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "On the first treatment day, DDE is performed using the IP to assess whether it meets the adaptation criteria described above."
- **`first_fraction_dde_with_initial_plan`** (`REACTIVE`, priority `22`) → `therapy_recommendation = evaluate_initial_plan_first_fraction` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "On the first treatment day, DDE is performed using the IP to assess whether it meets the adaptation criteria described above."
- **`carry_forward_latest_delivered_plan`** (`REACTIVE`, priority `22`) → `therapy_recommendation = evaluate_latest_delivered_plan` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "DDE is performed using the candidate plan from the second fraction onward, and the need for adaptation is evaluated similarly."
- **`adaptation_course_horizon_five_fractions`** (`REACTIVE`, priority `22`) → `adaptation_frequency_recommendation = 2.1`
  - _Section:_ Results of DDE and plan adaptation
  > "The average number of plan adaptations was 2.1; 0 in 2 cases, 1 in 3 cases, 3 in 3 cases, 4 in 1 case, and 5 in 1 case."
- **`adaptation_required_majority_fraction_burden`** (`INFERENCE`, priority `20`) → `adaptation_frequency_recommendation = 2.1`
  - _Section:_ Results of DDE and plan adaptation
  > "Based on DDE, plan adaptation was required in 21 out of 50 fractions."
- **`target_d90_objective_met`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = target_coverage_objective_met` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of D90 of CTV_EVAL for NA and DA were 39.5 (34.7–42.2) Gy(RBE) and 41.1 (34.7–45.6) Gy(RBE), respectively."
- **`target_d90_acceptable_fallback`** (`COMPUTE`, priority `24`) → `adaptation_trigger_finding = target_coverage_acceptable_fallback` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of D90 of CTV_EVAL for NA and DA were 38.0 (29.7–41.8) Gy(RBE) and 40.4 (29.7–45.3) Gy(RBE), 32.9 (17.1–38.1) Gy(RBE), and 35.0 (17.1–42.6) Gy(RBE) for D99 of CTV, respectively."
- **`target_d90_unacceptable_underdosage`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = target_coverage_unacceptable_underdosage` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of D90 of CTV_EVAL for NA and DA were 38.0 (29.7–41.8) Gy(RBE) and 40.4 (29.7–45.3) Gy(RBE), 32.9 (17.1–38.1) Gy(RBE), and 35.0 (17.1–42.6) Gy(RBE) for D99 of CTV, respectively."
- **`target_d99_ctv_objective_met`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = ctv_d99_objective_met` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of D90 of CTV_EVAL for NA and DA were 38.0 (29.7–41.8) Gy(RBE) and 40.4 (29.7–45.3) Gy(RBE), 32.9 (17.1–38.1) Gy(RBE), and 35.0 (17.1–42.6) Gy(RBE) for D99 of CTV, respectively."
- **`target_d99_ctv_acceptable_fallback`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = ctv_d99_acceptable_fallback` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of D90 of CTV_EVAL for NA and DA were 38.0 (29.7–41.8) Gy(RBE) and 40.4 (29.7–45.3) Gy(RBE), 32.9 (17.1–38.1) Gy(RBE), and 35.0 (17.1–42.6) Gy(RBE) for D99 of CTV, respectively."
- **`target_d2_hot_spot_window_breach`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = ctv_eval_d2_above_objective_window`
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "Figures 5 and 6 illustrate the comparison of the DVH metrics in target and OARs between NA and DA."
- **`v33_oar_constraint_breach`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = oar_v33_constraint_breached` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The criterion for OARs was that the V38 (the volume receiving more than 38 Gy[RBE]) of each OAR_PRV should be less than 0.5 cc."
- **`tcp_from_d90_adaptive_arm`** (`COMPUTE`, priority `24`) → `tcp_percent = 85.0`
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of TCP for CTV_EVAL was 83.8% (81.2%–85.9%) for NA and 85.0% (82.2%–88.0%) for DA."
- **`tcp_from_d90_non_adaptive_arm`** (`COMPUTE`, priority `24`) → `tcp_percent = 83.8`
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "The median (minimum–maximum range) of TCP for CTV_EVAL was 83.8% (81.2%–85.9%) for NA and 85.0% (82.2%–88.0%) for DA."
- **`ntcp_lkb_equivalent_dose_conversion`** (`COMPUTE`, priority `24`) → `ntcp_percent = no_significant_ntcp_difference`
  - _Section:_ TCP/NTCP models
  > "Before the NTCP calculation, the LQ model with α/β of 4 (for the stomach, duodenum, small bowel, and stomach–duodenum [stoduo]) was used to convert the cumulative physical dose into an equivalent dose in 2 Gy(RBE) per fraction (EQD2)."
- **`adaptive_strategy_dosimetric_superiority`** (`INFERENCE`, priority `20`) → `therapy_recommendation = daily_adaptation_improves_coverage`
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values
  > "Further, the target dose was significantly improved with DA for the accumulated dose (p < 0.05)."
- **`no_adaptation_fallthrough_conservative`** (`NORMATIVE`, priority `10`) → `management_pathway = non_adaptation_ip_delivery`
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "Conversely, the strategy of delivering the IP on all treatment days without DDE was defined as a non‐adaptation (NA) method."
- **`proc_daily_dose_evaluation_adaptation_dag`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The DA strategy simulated in this study is summarized as follows. On the first treatment day, DDE is performed using the IP to assess whether it meets the adaptation criteria described above. The IP is delivered if all criteria are satisfied; otherwise, an adaptive plan (AP) is generated and delivered. The latest delivered plan is then carried forward as the candidate plan for the next treatment day. DDE is performed using the candidate plan from the second fraction onward, and the need for adaptation is evaluated similarly. This process is repeated until the fifth fraction."
- **`proc_adaptive_strategy_efficacy_evaluation`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Evaluation of the efficacy of the adaptive strategy / Results of DDE and plan adaptation
  > "This study investigated the number of treatment fractions, in which AP was applied among the five fractions for each of the 10 patients, to evaluate the efficacy of the proposed adaptive strategy. Further, accumulation based on DIR was performed for all five fractions with reference to pCT images, and doses to the target and OARs were compared between the NA and DA strategies."
- **`proc_tcp_ntcp_computation_dag`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TCP/NTCP models
  > "To calculate TCP, we referred to the paper by Mahadevan et al., converting doses to a three-fraction equivalent using the linear-quadratic (LQ) model with α/β of 10 Gy. Logistic modeling via maximum likelihood parameter fitting of the resulting three-fraction equivalent doses was then performed employing the following TCP formula"
- **`proc_compare_na_vs_da_arms`** (`PROCEDURAL`, priority `14`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Comparison of the DVH metrics and TCP/NTCP values / Statistical analysis
  > "Wilcoxon signed-rank tests were conducted to analyze significant differences in the DVH metrics of the target and OARs, and between the DA and NA groups in TCP/NTCP values, with a significance p-value of 0.05."
- **`robust_plan_required_for_daily_anatomy`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = robust_plan_required` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "However, proton beams demonstrate a steep dose fall off, particularly beyond the distal edge of the tumor; thus, a treatment plan that is robust against daily anatomical variations needs to be created."
- **`posterior_oblique_beams_minimize_wet_change`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = select_posterior_oblique_beams` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Therefore, beam angles of 150° and 210° were selected in this study to minimize changes in water equivalent thickness along the beam path."
- **`small_prv_margin_justified`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = apply_small_prv_margin`
  - _Section:_ DISCUSSION
  > "The CT datasets in this study were not acquired in a treatment room; thus, applying a 5‑mm PRV margin is considered reasonable."
- **`stomach_prv_overlap_acceptable_exception`** (`CONSTRAINT`, priority `30`) → `oar_constraint_verdict = clinically_acceptable_exception` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "However, as the dose to the stomach itself satisfied the constraint with DA, the radiation oncologist deemed the plan clinically acceptable."
- **`stomach_prv_overlap_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = stomach_prv_overlap_acceptable` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "The constraint for the stomach_PRV could not be satisfied with DA in patient 3 because of its overlap with the GTV (Figure S1), making it challenging to meet the constraint while maintaining adequate target coverage."
- **`prv_breach_unacceptable_when_oar_breached`** (`CONSTRAINT`, priority `30`) → `oar_constraint_verdict = constraint_breach_unacceptable`
  - _Section:_ DISCUSSION
  > "However, except for one case (Patient 3), they remained within the tolerance limits."
- **`prv_breach_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = prv_constraint_breached`
  - _Section:_ DISCUSSION
  > "However, except for one case (Patient 3), they remained within the tolerance limits."
- **`intensity_dir_acceptable_dice_threshold`** (`COMPUTE`, priority `24`) → `therapy_recommendation = intensity_dir_acceptable`
  - _Section:_ DISCUSSION
  > "However, the intensity‑based DIR has been acceptable for dose accumulation when the Dice similarity coefficient exceeds approximately 0.89."
- **`dir_accuracy_insufficient_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = dir_accuracy_insufficient`
  - _Section:_ DISCUSSION
  > "Second, the accuracy of DIR may affect the results of accumulated dose calculations."
- **`online_adaptive_proton_unavailable`** (`CONSTRAINT`, priority `30`) → `sbpt_planning_verdict = online_adaptive_unavailable` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Online adaptive proton therapy remains not available on commercial machines; however, its implementation is technically feasible, as similar systems have already been realized in X‑ray therapy, including Ethos (Varian Medical Systems, Palo Alto, CA), and MR‑guided radiation therapy platforms, including Unity (Elekta, Stockholm, Sweden)."
- **`offline_replanning_workload_acceptable`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = offline_adaptive_workflow_acceptable`
  - _Section:_ DISCUSSION
  > "Glide–Hurst et al. reported that replanning in offline adaptive workflow may require several hours of additional planning work (approximately 7 h), although this process does not prolong the patient's treatment time on the treatment day."
- **`daily_adaptation_recommended`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = daily_adaptation_recommended`
  - _Section:_ DISCUSSION
  > "Even with this limited sample size, our findings indicate that a daily adaptive strategy for SBPT in pancreatic cancer may be effective, particularly in mitigating GI toxicities and improving tumor control outcomes."
- **`daily_adaptation_pathway_routing`** (`NORMATIVE`, priority `17`) → `management_pathway = daily_adaptation`
  - _Section:_ DISCUSSION
  > "This study assumed an offline daily adaptive strategy, although online adaptive therapy would be preferable to consider anatomical changes."
- **`no_adaptation_benefit_unsupported`** (`NORMATIVE`, priority `10`) → `therapy_recommendation = adaptation_benefit_unsupported`
  - _Section:_ DISCUSSION
  > "The results indicate that DDE using dCT images and replanning as necessary reduces the dose to surrounding OARs while maintaining or increasing doses to the target (Figure 5)."
- **`proc_offline_daily_adaptive_replanning_workflow`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "The results indicate that DDE using dCT images and replanning as necessary reduces the dose to surrounding OARs while maintaining or increasing doses to the target (Figure 5)."
- **`proc_accumulated_dose_biological_evaluation_workflow`** (`PROCEDURAL`, priority `11`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ DISCUSSION
  > "Second, the accuracy of DIR may affect the results of accumulated dose calculations."
- **`dde_plan_adaptation_therapy_recommendation`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = daily_ct_dde_plan_adaptation`
  - _Section:_ CONCLUSIONS
  > "This study indicated that performing DDE on daily CT images and applying plan adaptation could help maintain or improve target dose coverage while reducing doses to the OARs."
- **`ctv_eval_d90_objective_met`** (`COMPUTE`, priority `24`) → `adaptation_trigger_finding = ctv_eval_d90_objective_met` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 2: Dose constraints for SBPT simulation
  > "| CTV_EVAL | D90 ≥ 40 Gy(RBE) | 36 Gy(RBE)≤ D90 < 40 Gy(RBE) |"
- **`ctv_eval_d90_acceptable_fallback`** (`COMPUTE`, priority `24`) → `adaptation_trigger_finding = ctv_eval_d90_acceptable_fallback` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 2: Dose constraints for SBPT simulation
  > "| CTV_EVAL | D90 ≥ 40 Gy(RBE) | 36 Gy(RBE)≤ D90 < 40 Gy(RBE) |"
- **`ctv_eval_d2_within_objective_band`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = ctv_eval_d2_within_objective_band` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 2: Dose constraints for SBPT simulation
  > "|  | 48 Gy(RBE)≤ D2 ≤ 50 Gy(RBE) | N/A |"
- **`gtv_d50_planning_criterion_met`** (`COMPUTE`, priority `24`) → `target_coverage_verdict = gtv_d50_planning_criterion_met` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 2: Dose constraints for SBPT simulation
  > "| GTV | D50 ≥ 40 Gy(RBE) | D2 ≥ 40 Gy(RBE) |"
- **`gi_oar_v33_constraint_breach_alert`** (`CONSTRAINT`, priority `30`) → `clinical_exclusion_alert = gi_oar_v33_constraint_breach` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 2: Dose constraints for SBPT simulation
  > "| Stomach | V33 <0.5 cc | N/A |"
- **`initial_plan_adequate_fallthrough`** (`INFERENCE`, priority `10`) → `adaptation_verdict = initial_plan_adequate` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions
  > "FIGURE 1: Overview of daily dose evaluation and plan adaptation."
- **`adaptation_trigger_gtv_d50_underdosage`** (`INFERENCE`, priority `20`) → `adaptation_trigger_finding = gtv_d50_underdosage` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ CONCLUSIONS
  > "Plan adaptation was required in more than 40% of fractions (21 out of 50) based on DDE, with an average of 2.1 adaptations per patient, in the 10 cases of SBPT for pancreatic cancer included in this study."
- **`adaptation_trigger_oar_constraint_violation`** (`INFERENCE`, priority `20`) → `adaptation_trigger_finding = oar_constraint_violation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions
  > "The black dashed line represents the criteria for OARs and each OAR_PRV."
- **`adaptation_trigger_combined_criteria_breach`** (`INFERENCE`, priority `20`) → `adaptation_trigger_finding = combined_criteria_breach` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions
  > "The red dashed line represents the criteria for D2 of CTV_EVAL, the orange dashed line for D90 of CTV_EVAL and D50 of GTV, and the purple dashed line for D99 of CTV for the target."
- **`adaptation_required_routes_daily_adaptation_pathway`** (`NORMATIVE`, priority `20`) → `management_pathway = daily_adaptation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions
  > "FIGURE 3: Delivered plan for each fraction in the simulation of daily adaptation."
- **`lkb_stomach_wall_pan_endpoint_axiom`** (`AXIOM`, priority `26`) → `ntcp_percent = gastric_bleed_endpoint_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "| Stomach wall (Pan et al.) 26 | 62 | 0.30 | 0.07 | Gastric bleed |"
- **`lkb_stomach_wall_burman_endpoint_axiom`** (`AXIOM`, priority `26`) → `ntcp_percent = ulceration_perforation_endpoint_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "| Stomach wall (Burman et al.) 25 | 65 | 0.14 | 0.15 | Ulceration/Perforation |"
- **`lkb_duodenum_pan_endpoint_axiom`** (`AXIOM`, priority `26`) → `ntcp_percent = gastric_bleed_endpoint_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "| Duodenum (Pan et al.) 26 | 180 | 0.49 | 0.12 | Gastric bleed |"
- **`lkb_duodenum_holyoake_endpoint_axiom`** (`AXIOM`, priority `26`) → `ntcp_percent = grade_3_or_higher_gi_toxicity_endpoint_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "| Duodenum (Holyoake et al.) 27 | 299.1 | 0.51 | 0.193 | Grade ≥3 GI toxicity |"
- **`lkb_small_bowel_loops_burman_endpoint_axiom`** (`AXIOM`, priority `26`) → `ntcp_percent = obstruction_perforation_endpoint_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "| Small bowel loops (Burman et al.) 25 | 55 | 0.16 | 0.15 | Obstruction/Perforation |"
- **`lkb_stoduo_pan_endpoint_axiom`** (`AXIOM`, priority `26`) → `ntcp_percent = gastric_bleed_endpoint_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "| StoDuo (Pan et al.) 26 | 52.5 | 0.35 | 0.21 | Gastric bleed |"
- **`tcp_alpha_beta_tumor_model_parameter`** (`COMPUTE`, priority `23`) → `tcp_percent = lq_three_fraction_equivalent_model` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies
  > "TABLE 3: LKB model parameters used in the biological evaluation of the NA and DA strategies."
- **`tcp_median_daily_adaptation_arm`** (`INFERENCE`, priority `20`) → `tcp_percent = 85.0`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "FIGURE 7: Comparison of tumor control probability (TCP) and normal tissue complication probability (NTCP) values between NA (blue) and DA (red) for accumulated dose (N = 10)."
- **`tcp_median_non_adaptation_arm`** (`INFERENCE`, priority `20`) → `tcp_percent = 83.8`
  - _Section:_ Extracted Figure & Algorithm Captions
  > "FIGURE 7: Comparison of tumor control probability (TCP) and normal tissue complication probability (NTCP) values between NA (blue) and DA (red) for accumulated dose (N = 10)."
- **`cohort_eligibility_envelope_rule`** (`INFERENCE`, priority `20`) → `sbpt_planning_verdict = within_cohort_planning_envelope`
  - _Section:_ TABLE 1: Patients’ characteristics
  > "| 10 | 76 | M | Head | 15.1 | 18.7 |"
- **`proc_dde_then_adaptation_workflow`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ CONCLUSIONS / CONFLICT OF INTEREST STATEMENT / Extracted Figure & Algorithm Captions
  > "This study indicated that performing DDE on daily CT images and applying plan adaptation could help maintain or improve target dose coverage while reducing doses to the OARs."
- **`initial_plan_delivery_gated_on_adaptation_verdict`** (`NORMATIVE`, priority `21`) → `management_pathway = initial_plan_delivery` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Daily dose evaluation (DDE) and plan adaptation strategy
  > "The IP is delivered if all criteria are satisfied; otherwise, an adaptive plan (AP) is generated and delivered."

## Ontology, Taxonomies & Grounded Concepts

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical:radiation_oncology:proton_beam_therapy`** (parent: `medical:radiation_oncology`) · `schema:MedicalSpecialty` — Sub-specialty using proton beams and their Bragg peak depth-dose characteristic, with robust optimization for setup error and range uncertainty.
- **`medical:oncologic/pancreatic_cancer`** (parent: `medical`) · `schema:MedicalSpecialty` — Oncologic subspecialty addressing pancreatic malignancy, whose anatomical proximity to radiosensitive gastrointestinal organs constrains dose delivery.
- **`medical:medical_physics/treatment_planning`** (parent: `medical`) · `schema:MedicalEntity` — Physics of radiotherapy treatment planning, including robust optimization, daily dose evaluation, and adaptive replanning workflows.
- **`medical:proton_beam_therapy`** (parent: `medical`) · `schema:TherapeuticProcedure` — Proton delivery techniques including stereotactic body proton therapy with posterior oblique beams and real-time image guidance for moving tumors.
- **`medical:radiation_oncology`** (parent: `medical`) · `schema:MedicalSpecialty` — Specialty delivering fractionated photon and proton radiation for malignancy, including stereotactic body regimens and adaptive replanning workflows.
- **`medical:medical_physics/radiobiological_modeling`** (parent: `medical:medical_physics/treatment_planning`) · `schema:DefinedTerm` — Radiobiological outcome modeling using linear-quadratic dose conversion and the Lyman-Kutcher-Burman complication probability model.
- **`medical:medical_physics`** (parent: `medical`) · `schema:MedicalSpecialty` — Physics discipline covering dose calculation, dose-volume histogram metrics, relative biological effectiveness, and radiobiological modeling such as the Lyman-Kutcher-Burman model.
- **`medical:medical_physics:image_registration`** (parent: `medical:medical_physics`) · `schema:ImagingTest` — Sub-domain of deformable and rigid image registration, registration accuracy metrics, and DIR-based dose warping.
- **`medical:oncologic`** (parent: `medical`) · `schema:MedicalSpecialty` — Oncology domain covering pancreatic malignancy, target volume definition, and tumor control endpoints.

### Grounded Entities (Top 25 of 128)

| Entity ID | Label | Broader (`skos:broader`) | Verified External Codes / Links |
| --- | --- | --- | --- |
| `stereotactic_body_proton_therapy` | Stereotactic body proton therapy | `proton_beam_therapy` | `mesh:D061766`, `mesh:D016634`, `wd:Q507667` |
| `pancreatic_cancer` | Pancreatic cancer | — | `mesh:D010190`, `wd:Q212961` |
| `ctv_eval` | CTV_EVAL | `clinical_target_volume` | — |
| `gastrointestinal_organ_at_risk` | Gastrointestinal organ at risk | `organ_at_risk` | `mesh:D058958` |
| `daily_dose_evaluation` | Daily dose evaluation | `radiation_treatment_planning` | `wd:Q117454295` |
| `initial_plan` | Initial plan | `radiation_treatment_plan` | `mesh:D011880` |
| `adaptive_plan` | Adaptive plan | `plan_adaptation` | — |
| `non_adaptation_strategy` | Non-adaptation strategy | `adaptive_radiotherapy_workflow` | — |
| `daily_adaptation_strategy` | Daily adaptation strategy | `plan_adaptation` | — |
| `tumor_control_probability` | Tumor control probability | `radiobiological_outcome_metric` | `mesh:D011379` |
| `normal_tissue_complication_probability` | Normal tissue complication probability | `radiobiological_outcome_metric` | `mesh:D058958` |
| `robust_optimization` | Robust optimization | `radiation_treatment_planning` | `mesh:D011880` |
| `relative_biological_effectiveness` | Relative biological effectiveness | — | — |
| `radiotherapy_treatment_planning` | Radiotherapy treatment planning | — | `mesh:D011880`, `wd:Q830637` |
| `gross_tumor_volume` | Gross tumor volume | `clinical_target_volume` | `mesh:D010190` |
| `planning_at_risk_volume` | Planning at-risk volume | `organ_at_risk` | `mesh:D058958` |
| `lyman_kutcher_burman_model` | Lyman-Kutcher-Burman model | `biological_response_model` | — |
| `daily_ct_image` | Daily CT image | `x_ray_computed_tomography` | `mesh:D014057` |
| `adaptation_trigger_finding` | Adaptation trigger finding | `adaptive_radiotherapy_workflow` | — |
| `adaptation_frequency_recommendation` | Adaptation frequency recommendation | `adaptive_radiotherapy_workflow` | — |
| `adaptation_verdict` | Daily dose evaluation verdict | `adaptive_radiotherapy_workflow` | — |
| `management_pathway` | Adaptive management pathway | `adaptive_radiotherapy_workflow` | — |
| `plan_adaptation` | Plan adaptation | `radiation_treatment_planning` | `mesh:D011880` |
| `proton_therapy` | Proton therapy | — | `mesh:D061766`, `sctid:169314007`, `wd:Q507667` |
| `target_dose_coverage` | Target dose coverage | — | — |

## Module Files

| File | Role |
| --- | --- |
| [`sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.knowledgemodule.ypipe`](./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.rules.ypipe`](./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.rules.ypipe) | Prioritized symbolic rules with verbatim source quotes (`kind: KnowledgeModuleRules`) |
| [`sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.triples.ypipe`](./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.triples.ypipe) | RDF4J-validated SKOS/Schema.org ontology entities & `CoreRelation` mappings (`kind: KnowledgeModuleTriples`) |
| [`structureddetails.md`](./structureddetails.md) | Structured human-readable index table of identifiers (PMID/DOI), domains, keywords, thresholds, diagnoses & direct `.rules.ypipe` links |
| [`sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.provenance.ypipe`](./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.provenance.ypipe) | Machine-readable licensing, citation & multi-source acquisition provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim SPDX / custom license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Acquisition Sources

- **Required Source Attribution:** Yuto Matsuo, Yusuke Uchinami, Norio Katoh et al.. Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer. Journal of Applied Clinical Medical Physics (2026). DOI: 10.1002/acm2.70644. License: CC-BY-4.0
- **Source Institutions:** Hokkaido University Hospital (Japan)
- **Study Location:** Sapporo, Hokkaido, Japan
- **Origin Study Language:** `en`
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.provenance.ypipe`](./sbpt-plan-adaptation-pancreatic-cancer-16c8759fe1.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the original source(s). No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by the original authors, medical societies, standards bodies, or publishers is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Automated neuro-symbolic clinical symbolization provided "AS IS" without warranty of any kind; may contain extraction, formula, or threshold errors. Never use for patient diagnosis or treatment without independent verification against the primary clinical guideline by a qualified, licensed clinician.
- **Governance & Review Status:** `auto_reviewed`
- **Software / Spec Versions:** VQA (Hitachi, Ltd.), MIM Maestro, JMP PRO version 17.2
- **Automated Extraction Provenance:** YPipe KnowledgeModule Extractor `v2.0.0` — model `qwen4-35b-a3b` (provider: `alibaba-cloud`)

### Acquisition Sources

- **NCBI PubMed E-utilities** (`bibliographic_metadata_and_abstract`): https://pubmed.ncbi.nlm.nih.gov/42206597/
- **NCBI PubMed Central (JATS XML)** (`full_text_jats`): https://pmc.ncbi.nlm.nih.gov/articles/PMC13240328/
- **OpenAlex Works API** (`citation_and_license_enrichment`): https://openalex.org/W7162627943

## Frequently Asked Questions

### What dose criteria trigger plan adaptation during SBPT for pancreatic cancer?

Two criteria are evaluated on each daily CT: the target criterion that D50 of GTV be >= 38 Gy(RBE) (95% of the 40 Gy(RBE) prescription), and the OAR criterion that V38 of each OAR_PRV be < 0.5 cc. If either is violated, an adaptive plan is generated and delivered; otherwise the initial plan is delivered.

### How often was plan adaptation actually required in the study cohort?

Adaptation was required in 21 of 50 simulated fractions (42%), with a mean of 2.1 adaptations per patient (0 in 2 cases, 1 in 3, 3 in 3, 4 in 1, and 5 in 1). Of the 21 adapted fractions, 85.7% (18) were triggered by OAR constraint violations, 9.5% (2) by both criteria, and 4.8% (1) by GTV D50 underdosage.

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `knowledge graph reasoning` · `Evaluation of the efficacy of plan adaptation in stereotactic body proton therapy for pancreatic cancer` · `medical/radiation oncology/proton beam therapy` · `research article` · `PMID 42206597` · `10.1002/acm2.70644` · `stereotactic body proton therapy` · `plan adaptation` · `daily dose evaluation` · `pancreatic cancer` · `D90 of CTV_EVAL` · `D50 of GTV` · `V38 of OAR_PRV` · `organs at risk` · `tumor control probability` · `normal tissue complication probability` · `Lyman-Kutcher-Burman model` · `robust optimization` · `daily CT` · `deformable image registration` · `patient age` · `tumor location` · `gtv volume cc` · `ctv volume cc` · `prior xray sbrt` · `fiducial marker implanted` · `sbpt planning verdict` · `target coverage verdict` · `oar constraint verdict` · `adaptation verdict`
