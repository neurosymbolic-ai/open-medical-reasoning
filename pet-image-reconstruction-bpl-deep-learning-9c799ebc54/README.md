<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 60e63daf-a792-351b-9233-0cd38d8c5810 | SPDX-FileCopyrightText: 2025 Kenta Miwa, Tensho Yamao, Fumio Hashimoto et al.. Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning. Annals of Nuclear Medicine (2025). DOI: 10.1007/s12149-025-02088-7. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Kenta Miwa, Tensho Yamao, Fumio Hashimoto et al.. Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning. Annals of Nuclear Medicine (2025). DOI: 10.1007/s12149-025-02088-7. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.provenance.ypipe -->

# Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/pet-image-reconstruction-bpl-deep-learning-9c799ebc54/pet-image-reconstruction-bpl-deep-learning-9c799ebc54.knowledgemodule.ypipe) [![Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/pet-image-reconstruction-bpl-deep-learning-9c799ebc54/) [![Download YPipe Free for macOS, Windows, and Linux](https://img.shields.io/badge/Download_YPipe-macOS_%C2%B7_Win_%C2%B7_Linux-C7123A?style=for-the-badge&logo=download&logoColor=white)](https://ypipe.com/download)

This repository directory contains the machine-verifiable **neuro-symbolic AI** symbolization of **Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning** (_Annals of Nuclear Medicine_, 2025, PMID: [40681770](https://pubmed.ncbi.nlm.nih.gov/40681770/), DOI: [10.1007/s12149-025-02088-7](https://doi.org/10.1007/s12149-025-02088-7)), packaged as an executable KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models with deterministic symbolic rules, half-open parameter ranges, algebraic formulas, and RDF/SKOS ontology triples so domain thresholds execute with zero arithmetic or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published literature, guidelines, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain symbolization errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on this module for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified, licensed professional. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

**KnowledgeModuleID:** `60e63daf-a792-351b-9233-0cd38d8c5810` · **Slug:** `pet-image-reconstruction-bpl-deep-learning-9c799ebc54` · **Domain:** `medical/radiology_and_imaging/nuclear_medicine` · **Document Type:** `research_article` · **PMID:** [40681770](https://pubmed.ncbi.nlm.nih.gov/40681770/) · **DOI:** [10.1007/s12149-025-02088-7](https://doi.org/10.1007/s12149-025-02088-7) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `auto_reviewed` · **Extracted:** `2027-01-01T19:02:58.790452407Z` (v2.0.0)

- **Domains:** `medical/radiology_and_imaging/nuclear_medicine` · `medical/radiology_and_imaging/positron_emission_tomography` · `medical/radiography/image_reconstruction` · `medical/oncologic/molecular_imaging`
- **Domain Classifications:** **mesh:** `Deep Learning`, `Positron-Emission Tomography (methods)`, `Humans`, `Bayes Theorem` · **openalex:** `Medical Imaging Techniques and Applications`, `Artificial intelligence`, `Image quality`, `Deep learning` · **schemaOrg:** `https://schema.org/Radiography`, `https://schema.org/Oncologic`
- **Keywords:** `Bayesian penalized likelihood reconstruction` · `Q.Clear BSREM` · `HYPER Iterative TVREM` · `relative difference penalty` · `penalization beta optimization` · `deep learning PET reconstruction` · `HYPER DPR hybrid reconstruction` · `Precision DL non-TOF` · `standardized uptake value` · `point spread function correction` · `time of flight` · `lesion detectability` · `dose and acquisition time reduction` · `Gibbs artifact`

> Review of PET reconstruction: Q.Clear/HYPER Iterative BPL beta and gamma settings, deep learning denoising, dose and scan-time cuts of 25-66%, SUV caveats.

Review of commercial Bayesian penalized likelihood (BPL) reconstruction (Q.Clear/BSREM with relative difference penalty, HYPER Iterative/TVREM) and deep learning-based reconstruction (SubtlePET, AiCE, HYPER DLR, Precision DL, and hybrid HYPER DPR) for human PET imaging. It defines the tunable reconstruction parameters (penalization beta, RDP gamma factor, PSF and TOF settings), reports tracer- and application-specific optimized beta values (150-4,000 for Q.Clear; 0-1, extended to 100 on newer United Imaging scanners, for HYPER Iterative), and documents dose or acquisition-time reductions of roughly 25-66% with maintained quantitative accuracy. Decision rules also flag artifact and comparability risks: Gibbs edge artifacts with PSF correction, blocky/patchy artifacts at gamma >= 5, altered SUVmax after deep learning post-processing, and Deauville or tumor-response classification discordance.

## Run & Reproduce Locally

This neuro-symbolic AI study and its underlying knowledge module are indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/pet-image-reconstruction-bpl-deep-learning-9c799ebc54/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/pet-image-reconstruction-bpl-deep-learning-9c799ebc54/)** to inspect the hosted study overview, neuro-symbolic reasoning trace, and benchmark reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/pet-image-reconstruction-bpl-deep-learning-9c799ebc54/pet-image-reconstruction-bpl-deep-learning-9c799ebc54.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending data to external cloud APIs.
- **Download YPipe (Free Community Edition):** Install **[YPipe for macOS, Windows, or Linux](https://ypipe.com/download)** to evaluate inputs 100% locally.
- **Connect Claude, ChatGPT, Cursor & AI Agents (MCP):** Inspect `knowledgemodule: "pet-image-reconstruction-bpl-deep-learning-9c799ebc54"` via **[YPipe MCP Server (`https://ypipe.com/mcp`)](https://ypipe.com/mcp/)** (`ypipe_inspect_module`), and upgrade your `"ypipe"` MCP URL in-place to `http://127.0.0.1:12000/mcp` once YPipe is running locally for full deterministic `ypipe_evaluate` execution.

### Verification Summary

- **Verification Gate:** **VERIFIED** (`73/73` simulation tests passed · `2134` ontology triples · `236` symbolic rules)

## Neuro-Symbolic AI Execution in YPipe

This review consolidates the mathematical and clinical basis of commercial Bayesian penalized likelihood PET reconstruction (Q.Clear/BSREM using a relative difference penalty with tunable beta and gamma, and HYPER Iterative/TVREM using a total variation penalty with beta 0-1 extended to 100 on newer scanners) and of deep learning-based reconstruction (post-processing SubtlePET, AiCE, HYPER DLR, Precision DL, and the hybrid in-loop HYPER DPR). Deterministic rules can encode tracer- and application-specific beta optimization from Table 1, gamma-factor artifact boundaries (default 2, blocky artifacts at >= 5, better quantitation at <= 1), PSF/TOF configuration, and dose or acquisition-time reduction targets of 25-66%, while emitting artifact and quantitative-comparability alerts for Deauville scoring, tumor response classification, and radiomics.

Unlike prompt-only RAG pipelines that approximate numeric cutoffs and multi-condition exclusions with token probabilities, **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Neural Perception (`800M–32B` Local Models):** Extracts structured parameter values and canonical entity synonyms from unstructured notes, documents, or conversation turns.
2. **Deterministic Symbolic Reasoning (`YPipe Manifold Engine`):** Evaluates deterministic formulas, half-open `[min, max)` parameter ranges, RDF/SKOS class hierarchies (`.triples.ypipe`), and prioritized `CoreRule` logic (`.rules.ypipe`) with verbatim `[module/ruleId]` evidence provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Runs locally or on-premise inside **YAgent** conversational agents and **SmartPipes** visual workflows with full **GDPR** and **EU AI Act** data sovereignty — zero sensitive data leaves your infrastructure.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - uri: "./pet-image-reconstruction-bpl-deep-learning-9c799ebc54/pet-image-reconstruction-bpl-deep-learning-9c799ebc54.knowledgemodule.ypipe"
      version: "latest"
```

Download **[YPipe Free (macOS, Windows, Linux)](https://ypipe.com/download)** or connect your AI assistant via the **[YPipe MCP Server](https://ypipe.com/mcp/)** (`https://ypipe.com/mcp` → local `http://127.0.0.1:12000/mcp`).

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `pet-image-reconstruction-bpl-deep-learning-9c799ebc54.knowledgemodule.ypipe` loaded to test deterministic rule firing and verbatim source citations:

### 1. Verify Reconstruction Protocol Readiness

```text
A nuclear medicine physicist reconstructs a NEMA body phantom on a United Imaging uMI 550 digital PET/CT using HYPER Iterative (TVREM). The phantom background activity concentration is 2.53 kBq/mL with a sphere-to-background activity ratio of 4:1, and 10 mm spheres are used for recovery and contrast assessment. Percent contrast QH,10mm, background variability N10mm, the QH,10mm/N10mm index, and recovery coefficients are measured across the beta sweep. No post-reconstruction smoothing filter is applied because noise control is performed inside the reconstruction loop. What penalization beta should be used, and is the configuration protocol-ready?
```

### 2. Classify Reconstruction Algorithm Performance

```text
A 31-year-old male with Hodgkin lymphoma (body weight 72 kg, BMI 24.1) undergoes whole-body 18F-FDG PET/CT on a United Imaging Healthcare uMI Panorama total-body-capable digital system. Emission data are reconstructed with the hybrid in-loop deep learning reconstruction uAI HYPER DPR at full and one-third acquisition durations (300 s and 100 s per bed) and compared side-by-side with OSEM reconstructed at the same acquisition times. The clinical question is how HYPER DPR changes image noise and edge definition relative to OSEM.
```

### 3. Optimize Quantitative Reconstruction Parameters

```text
A 54-year-old woman with diffuse large B-cell lymphoma undergoes interim 18F-FDG PET/CT on a GE HealthCare Discovery MI PET/CT reconstructed with Q.Clear (Bayesian penalized likelihood, default gamma, PSF correction as delivered by the scanner) to assign Deauville scores; an 8 mm involved iliac lymph node is targeted and metabolic active tumor volume is being measured. The treating team wants to know whether the reconstructed values can be compared with her prior OSEM-reconstructed baseline and how follow-up response assessment should be handled.
```

### 4. Route Reconstruction Pathway

```text
A 62-year-old man with non-small cell lung cancer (BMI 27.4, 178 cm, 87 kg) receives 4.2 MBq/kg 18F-FDG on a GE HealthCare Discovery MI PET/CT and is reconstructed with Bayesian penalized likelihood (Q.Clear, beta 400, gamma 2) with both time-of-flight and point spread function correction enabled and no post-reconstruction filter. A 7 mm right lower lobe metastasis sits against a low target-to-background contrast background. Which reconstruction pathway and lesion detectability expectation applies?
```

## Parameters, Ranges & Deterministic Formulas

| Parameter | Type & Unit | Ranges / Enum / Formula | Description |
| --- | --- | --- | --- |
| `reconstruction_method` | string | Enum: `osem`, `q_clear_bpl`, `hyper_iterative_tvrem`, `subtlepet`, `aice`, `hyper_dlr`, `hyper_dpr`, `precision_dl`, `fbp` | PET image reconstruction algorithm applied to the acquired emission data, as named in the abstract: Bayesian penalized likelihood algorithms (Q.Clear, HYPER Iterative) integrated into commercial PET systems, post-processing deep learning methods (SubtlePET, AiCE, uAI HYPER DLR, Precision DL), and the hybrid approach embedding deep learning in iterative reconstruction (uAI HYPER DPR). |
| `penalization_beta` | number (beta_units) | Formula: `phi = sum_i( y_i * log(px_i + r_i) - (px_i + r_i) ) - penalization_beta * r_penalty`; `below_reported_optimal_range`: [0.0, 150.0), `reported_optimal_range`: [150.0, 4000.0), `above_reported_optimal_range`: [4000.0, 5000.0); Enum: `below_reported_optimal_range`, `reported_optimal_range`, `above_reported_optimal_range` | Weighting factor beta in the Bayesian penalized likelihood objective function that determines the overall degree of regularization; in Q.Clear it is the only user-adjustable parameter and is applied to the relative difference penalty term, while increasing beta reduces image noise and decreases image contrast. Reported Q.Clear optima span 150 (18F-FDG small pulmonary nodules) to 4,000 (90Y post-SIRT). |
| `gamma_factor` | number (gamma_units) | Formula: `r_penalty = sum_j sum_k( w_jk * sqrt(beta_j * beta_k) * (x_j - x_k)^2 / (x_j + x_k + gamma_factor * abs(x_j - x_k)) )`; `low_gamma_quantitation_favoring`: [0.0, 1.0), `default_balanced`: [1.0, 2.0), `default_edge_preservation`: [2.0, 5.0), `blocky_artifact_risk`: [5.0, 10.0), `no_psf_optimal`: [10.0, 20.0), `high_resolution_edge_preserving`: [20.0, 50.0), `extreme_edge_preservation`: [50.0, 100.0); Enum: `low_gamma_quantitation_favoring`, `default_balanced`, `default_edge_preservation`, `blocky_artifact_risk`, `no_psf_optimal`, `high_resolution_edge_preserving`, `extreme_edge_preservation` | Edge-preservation parameter gamma within the Q.Clear relative difference penalty; a lower gamma acts as a quadratic smoothing mode while a higher gamma acts as a linear edge-preserving mode enabling higher spatial resolution. Increasing gamma enhances quantitative accuracy and mitigates the partial volume effect on small lesions, but gamma >= 5 may introduce blocky and patchy artifacts; the Q.Clear default is 2. |
| `hyper_iterative_beta` | number (beta_units) | `under_regularized`: [0.0, 0.3), `optimal`: [0.3, 0.5), `mid_range`: [0.5, 0.63), `image_quality_optimum`: [0.63, 0.8), `lesion_detectability`: [0.8, 0.9), `excessive_regularization`: [0.9, 100.0); Enum: `under_regularized`, `optimal`, `mid_range`, `image_quality_optimum`, `lesion_detectability`, `excessive_regularization` | Penalization beta on the HYPER Iterative (TVREM) scale, which is normalized 0-1 and extended to 100 on newer United Imaging scanners (uMI Panorama); reported optima include [0.3, 0.5) for ultra-low activity total-body 18F-FDG, 0.63 for maximal QH,10mm/N10mm image quality index, and [0.8, 0.9) for highest contrast-to-noise ratio in small lesions. This scale is not numerically equivalent to the Q.Clear beta scale. |
| `psf_correction_enabled` | boolean | — | Whether point spread function correction is incorporated into the reconstruction; the BPL system matrix P accounts for attenuation correction, normalization, and PSF correction, and PSF correction carries a risk of Gibbs edge artifacts. |
| `tof_reconstruction_enabled` | boolean | — | Whether time-of-flight information is used in reconstruction; Q.Clear can be optionally combined with TOF, and Q.Clear + TOF improves convergence speed, reducing the number of BSREM updates needed to minimize image noise amplification. |
| `radiotracer` | string | Enum: `18F-FDG`, `18F-flutemetamol`, `11C-PiB`, `11C-PHNO`, `68Ga-PSMA`, `68Ga-PSMA-11`, `18F-PSMA-1007`, `68Ga-DOTANOC`, `68Ga-DOTA`, `68Ga-FAPI`, `68Ga-citrate`, `68Ga-RM2`, `68Ga-DOTATATE`, `18F-NaF`, `18F-fluciclovine`, `18F-fluorocholine`, `18F-choline`, `18F-DCFPyL`, `18F-DOPA`, `18F-amyloid`, `18F-FMISO`, `18F-FAZA`, `13N-NH3`, `15O-H2O`, `90Y`, `89Zr-immunoPET` | Radiopharmaceutical administered for the PET study, as enumerated in the optimized beta table and deep learning method table; tracer characteristics determine the optimal penalization beta. |
| `clinical_application` | string | Enum: `small_pulmonary_nodules`, `sub_centimeter_tumor_lesions`, `prostate_cancer`, `biochemical_recurrence_prostate`, `neuroendocrine_tumors`, `bone_metastases`, `alzheimer_disease_amyloid`, `amyloid_pet_no_psf`, `hypoxia_imaging_nsclc`, `myocardial_blood_flow`, `cerebral_blood_flow`, `dynamic_brain_pet`, `post_sirt_liver_malignancy`, `immune_pet_imaging`, `liver_metastases_rectal_cancer`, `lung_cancer_malignant_benign_differentiation`, `lung_cancer_metastases`, `radiomics_robustness`, `lymphoma_deauville_assessment`, `skeletal_staging_obese`, `rectal_cancer_detection`, `general_tumor_pet_mri`, `synthetic_lesion_liver_lung`, `post_sirt_therapy_imaging` | Clinical imaging objective or disease context that determines the optimal reconstruction parameters and beta setting. |
| `lesion_size_mm` | number (mm) | `very_small`: [0.0, 6.0), `sub_centimeter`: [6.0, 10.0), `intermediate`: [10.0, 13.0), `medium`: [13.0, 20.0), `large`: [20.0, 200.0); Enum: `very_small`, `sub_centimeter`, `intermediate`, `medium`, `large` | Maximum diameter of the target lesion or phantom sphere under evaluation; sub-centimeter lesions (< 10 mm) are the principal target of BPL reconstruction and the size stratum for rectal cancer beta selection. |
| `body_mass_index` | number (kg/m2) | Formula: `body_mass_index = body_weight_kg / (height_m)^2`; `underweight`: [0.0, 18.5), `normal`: [18.5, 25.0), `overweight`: [25.0, 30.0), `obese_class_i`: [30.0, 35.0), `obese_class_ii`: [35.0, 40.0), `severe_obesity_high_background_noise`: [40.0, 70.0); Enum: `underweight`, `normal`, `overweight`, `obese_class_i`, `obese_class_ii`, `severe_obesity_high_background_noise` | Patient body mass index; elevated BMI produces elevated background image noise that impairs detection and quantitation of small abnormalities, and advanced reconstruction significantly improves liver SNR and image quality in these patients. |
| `administered_activity_mbq_per_kg` | number (MBq/kg) | Formula: `administered_activity_mbq_per_kg = administered_activity_mbz / body_weight_kg`; `ultra_low`: [0.0, 1.0), `low`: [1.0, 3.0), `standard`: [3.0, 100.0); Enum: `ultra_low`, `low`, `standard` | Administered radiotracer activity normalized to body weight; with Q.Clear the amount of activity administered should be linearly adjusted according to body weight to optimize performance, enabling dose reductions of 50%-66% relative to OSEM. |
| `acquisition_duration_seconds_per_bed` | number (s) | `ultra_short`: [0.0, 20.0), `shortened`: [20.0, 60.0), `very_short`: [60.0, 120.0), `standard_low`: [120.0, 180.0), `standard`: [180.0, 300.0), `long`: [300.0, 1800.0); Enum: `ultra_short`, `shortened`, `very_short`, `standard_low`, `standard`, `long` | Emission acquisition duration per bed position; HYPER DLR high-quality training images were acquired at 90-180 s/bed, and shortened 10-300 s acquisitions have been evaluated with HYPER DLR and deep learning post-processing. |
| `pet_system_vendor` | string | Enum: `ge_healthcare`, `united_imaging_healthcare`, `canon_medical_systems`, `subtle_medical`, `vendor_neutral` | Manufacturer of the commercial PET/CT or PET/MRI system on which the reconstruction algorithm is integrated; the source names GE HealthCare (Q.Clear, Precision DL), United Imaging Healthcare (HYPER Iterative, HYPER DLR, HYPER DPR), Canon Medical Systems (AiCE), and Subtle Medical (SubtlePET). |
| `scanner_model` | string | Enum: `discovery_690`, `discovery_iq`, `discovery_mi`, `discovery_710`, `signa_pet_mri`, `star_guide`, `umi_550`, `umi_780`, `umi_panorama`, `uexplorer`, `omni_legend`, `cartesion_prime` | Specific PET/CT or PET/MRI scanner model used for acquisition and reconstruction, as listed in the optimized beta table. |
| `deep_learning_method` | string | Enum: `subtlepet`, `aice`, `hyper_dlr`, `hyper_dpr`, `precision_dl`, `none` | Deep learning reconstruction product applied to the PET data; the abstract names SubtlePET, AiCE, uAI HYPER DLR, and Precision DL as post-processing techniques and uAI HYPER DPR as the hybrid iterative approach. |
| `dl_output_strength` | string | Enum: `low_lpdl`, `medium_mpdl`, `high_hpdl`, `not_applicable` | Selected output strength of Precision DL, chosen according to the clinical objective after selecting a Q.Clear beta value; as strength increases from low to high, noise levels, SBR, and SNR increase. |
| `target_to_background_ratio` | string | Enum: `low`, `intermediate`, `high` | Qualitative lesion target-to-background contrast level, which influences optimal beta selection and the detectability advantage of Q.Clear; the source provides no numeric cutoff. |
| `psf_correction_requested` | boolean | — | Whether the clinical protocol explicitly requests omission of PSF correction, for example to remove Gibbs artifacts causing unnatural enhancement of cortical uptake in brain PET imaging. |
| `post_filter_applied` | boolean | — | Whether a post-reconstruction smoothing filter (Gaussian or non-local means) is applied, as is typical with OSEM, in contrast to in-reconstruction noise control in HYPER Iterative and BPL methods. |
| `lesion_suvmax` | number (SUV) | `non_avid`: [0.0, 2.5), `mildly_avid`: [2.5, 5.0), `avid`: [5.0, 100.0); Enum: `non_avid`, `mildly_avid`, `avid` | Maximum standardized uptake value within the lesion; SUVs of lesions are higher and more accurate for Q.Clear than OSEM, and SUVmax differentiation improves diagnostic accuracy for sub-centimeter lung nodules. |
| `liver_background_suv` | number (SUV) | `low`: [0.0, 2.0), `normal`: [2.0, 10.0); Enum: `low`, `normal` | Standardized uptake value of the normal liver background region; Q.Clear selectively increases SUV of metastatic lesions without affecting liver background SUV or noise levels, and liver SNR is improved in high BMI patients. |
| `background_image_noise` | number (noise_index) | `low`: [0.0, 10.0), `elevated`: [10.0, 100.0); Enum: `low`, `elevated` | Background image noise level in the reconstructed PET image; increasing beta reduces image noise, and elevated background noise in high BMI patients renders detection and quantitation of small abnormalities especially challenging. |
| `reconstructed_image_quality` | string | Enum: `poor`, `acceptable`, `superior` | Overall reconstructed PET image quality category; Q.Clear delivers better image quality with maintained quantitation accuracy and lesion SNR compared with OSEM. |
| `regularization_term` | string | Enum: `none`, `rdp`, `mrp` | Regularization term selected for Q.Clear reconstruction on the StarGuide 360-degree ring-shaped CZT-based SPECT/CT system, where the user may choose no regularization or a regularization term such as the relative difference penalty (RDP) or the median root prior (MRP). |
| `post_injection_imaging_delay_min` | number (min) | `early`: [0.0, 30.0), `standard_delay`: [30.0, 90.0), `delayed`: [90.0, 240.0); Enum: `early`, `standard_delay`, `delayed` | Delay between radiotracer injection and emission acquisition start; early total-body 18F-FAPI imaging at 10 min after injection was shown feasible with HYPER Iterative for small metastatic lung lesions. |
| `background_activity_concentration` | number (kBq/mL) | — | Background activity concentration in the NEMA body phantom fill used for physical evaluation of HYPER Iterative (2.53 kBq/mL in the reported assessment). |
| `sphere_to_background_ratio` | number | — | Activity ratio between phantom spheres and background used for recovery coefficient and contrast assessment (4:1 in the reported NEMA evaluation). |
| `recovery_coefficient` | number | — | Recovery coefficient measured for phantom spheres; HYPER Iterative shows higher recovery coefficients than OSEM even for 10-mm spheres, yielding superior quantitation accuracy. |
| `spatial_resolution_mm` | number (mm) | — | Spatial resolution assessed with Hoffman and micro-sphere phantoms; noticeably higher for HYPER Iterative with a lower beta value than for OSEM. |
| `voxel_size_mm` | number (mm) | — | Reconstructed voxel edge length; combining small voxels (1 or 2 mm) with HYPER Iterative improves contrast and image noise characteristics of small lesions. |
| `body_weight_kg` | number (kg) | `low`: [0.0, 50.0), `typical`: [50.0, 80.0), `elevated`: [80.0, 110.0), `very_high`: [110.0, 250.0); Enum: `low`, `typical`, `elevated`, `very_high` | Measured patient body weight used for BMI computation and for weight-linear adjustment of administered radiotracer activity in BPL reconstruction. |
| `percent_contrast_qh_10mm` | number (%) | — | Percent recovery coefficient (contrast) for 10 mm NEMA spheres, denoted QH,10 mm, measured in the HYPER Iterative phantom evaluation; increasing beta lowers contrast. No numeric acceptance threshold is printed in the source. |
| `background_variability_n10` | number (%) | — | Background variability measured in 10 mm regions of interest (N10 mm), the image noise metric of the NEMA body phantom evaluation; increasing beta improves noise characteristics. No numeric acceptance threshold is printed in the source. |
| `image_quality_index_qh_over_n10` | number | Formula: `image_quality_index_qh_over_n10 = percent_contrast_qh_10mm / background_variability_n10` | Composite image quality index computed as percent contrast for 10 mm spheres divided by background variability in 10 mm regions (QH,10 mm/N10 mm); maximal at beta 0.63 for HYPER Iterative in the NEMA phantom study. |
| `phi` | number (dimensionless) | — | Value of the Bayesian penalized likelihood objective function phi evaluated for the current reconstruction state; phi combines the Poisson data-fidelity term over coincidence bins with the negative penalization term scaled by penalization_beta and the penalty R_penalty. |
| `sum_i` | number (count) | — | Aggregation term summing the per-bin data-fidelity contributions over all lines of response / coincidence bins i in the penalized likelihood objective function. |
| `y_i` | number (counts) | — | Measured (observed) coincidence event counts in bin i of the emission sinogram, the data-fidelity observation term of the penalized likelihood objective. |
| `px_i` | number (counts) | — | Forward projection of the reconstructed activity image x through the system matrix P, evaluated in bin i; the system matrix accounts for attenuation correction, normalization, and PSF correction. |
| `r_i` | number (counts) | — | Additive correction term r_i added to the projected activity in bin i, representing scatter and random coincidences (and any additive background) included in the data-fidelity term. |
| `r_penalty` | number (dimensionless) | — | Value of the roughness/penalty term R(x) of the Bayesian penalized likelihood objective; for the Q.Clear relative difference penalty it is computed from neighboring voxel pairs weighted by w_jk, beta_j, beta_k, and the edge-preservation parameter gamma_factor, and it is subtracted from the data-fidelity term scaled by penalization_beta. |
| `sum_j` | number (count) | — | Aggregation term summing the penalty contributions over all voxel pairs j in the relative difference penalty expression. |
| `sum_k` | number (count) | — | Inner aggregation term summing the penalty contributions over the neighborhood index k of voxel j in the relative difference penalty expression. |
| `w_jk` | number (dimensionless) | — | Non-negative weighting coefficient w_jk applied to the voxel pair (j,k) in the relative difference penalty, controlling how strongly each neighboring pair contributes to the penalty. |
| `beta_j` | number (beta_units) | — | Penalization weight beta_j associated with voxel j in the relative difference penalty expression; in HYPER Iterative it is modeled as gamma_j = g(NEC, sns_j) x beta. |
| `beta_k` | number (beta_units) | — | Penalization weight beta_k associated with the neighboring voxel k in the relative difference penalty expression. |
| `x_j` | number (kBq/mL) | — | Reconstructed activity concentration in voxel j of the image vector x, used as the numerator and denominator term of the relative difference penalty. |
| `x_k` | number (kBq/mL) | — | Reconstructed activity concentration in the neighboring voxel k of the image vector x, paired with x_j in the relative difference penalty. |
| `height_m` | number (m) | `short`: [0.0, 1.5), `typical`: [1.5, 1.8), `tall`: [1.8, 2.2); Enum: `short`, `typical`, `tall` | Measured patient standing height in meters, the denominator input of the body mass index computation body_mass_index = body_weight_kg / (height_m)^2. |
| `administered_activity_mbz` | number (MBq) | `ultra_low`: [0.0, 50.0), `low`: [50.0, 200.0), `standard`: [200.0, 1000.0); Enum: `ultra_low`, `low`, `standard` | Total administered radiotracer activity in megabecquerels before weight normalization; dividing by body_weight_kg yields administered_activity_mbq_per_kg used for weight-linear dose adjustment in BPL reconstruction. |

## Extracted Symbolic Rules & Evidence Provenance

- **`classify_post_processing_dl_methods`** (`AXIOM`, priority `28`) → `reconstruction_classification_verdict = post_processing_deep_learning` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Introduction
  > "Post-processing techniques such as SubtlePET (Subtle Medical, Menlo Park, CA, USA), AiCE (Canon Medical Systems, Otawara, Japan), uAI® HYPER DLR (HYPER DLR; United Imaging Healthcare), and Precision DL (GE HealthCare) focus on refining reconstructed PET images."
- **`classify_hyper_dpr_hybrid_iterative_method`** (`AXIOM`, priority `28`) → `reconstruction_classification_verdict = hybrid_iterative_deep_learning` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Introduction
  > "Unlike post-processing techniques, HYPER DPR generates reconstructed images by integrating deep learning models for image noise reduction and contrast enhancement within an iterative framework that allows HYPER DPR to refine images to achieve a balance between improved image quality and robust quantitative reliability."
- **`precision_dl_requires_non_tof_input`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = ineligible_tof_reconstruction_present` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Introduction
  > "Precision DL learns differences between images with and without time-of-flight (TOF) PET. This has enhanced the image quality of non-TOF datasets."
- **`precision_dl_tof_input_barrier_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = precision_dl_requires_non_tof_input` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Introduction
  > "Precision DL learns differences between images with and without time-of-flight (TOF) PET. This has enhanced the image quality of non-TOF datasets."
- **`gamma_ge_5_blocky_patchy_artifact_constraint`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = quantitative_accuracy_altered`
  - _Section:_ Principles of Q.Clear
  > "However, a larger γ factor (γ ≥ 5) might introduce undesirable visual blocky and patchy artifacts in reconstructed PET images [17]."
- **`gamma_ge_5_blocky_patchy_artifact_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = blocky_patchy_artifact_risk`
  - _Section:_ Principles of Q.Clear
  > "However, a larger γ factor (γ ≥ 5) might introduce undesirable visual blocky and patchy artifacts in reconstructed PET images [17]."
- **`gamma_le_1_quantitation_benefit`** (`INFERENCE`, priority `20`) → `quantitative_accuracy_verdict = quantitative_accuracy_improved`
  - _Section:_ Principles of Q.Clear
  > "In contrast, a smaller γ factor (γ ≤ 1) somewhat improves quantitation."
- **`q_clear_default_gamma_factor_two`** (`DECOMPOSITION`, priority `15`) → `image_quality_metric_finding = default_gamma_factor_two` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of Q.Clear
  > "Considering the trade-off between visual image quality and small lesion quantitation, Q.Clear has a default γ factor of 2 [17, 22]."
- **`q_clear_tof_faster_convergence_lesion_detectability`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = faster_convergence_reduced_noise_amplification`
  - _Section:_ Principles of Q.Clear
  > "Q.Clear combined with TOF (Q.Clear + TOF) improves convergence speed, which leads to a reduction in the number of BSREM updates to minimize image noise amplification."
- **`rdp_adaptive_smoothing_preserves_hot_lesion_edges`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = adaptive_smoothing_preserves_hot_lesion_edges`
  - _Section:_ Principles of Q.Clear
  > "The RDP is a convex function that applies adaptive smoothing based on the activity concentration of the target region [20]. It imposes more and less smoothing in regions of lower and higher activities, respectively."
- **`osem_iteration_limit_post_filter_noise_control`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = osem_iteration_limited_post_filter_smoothing`
  - _Section:_ Basic principles of BPL reconstruction
  > "However, the statistical noise in the data dominates image quality and worsens as the numbers of iterations increase. Therefore, the number of iterations in OSEM to prevent image noise amplification is limited, and post-filters are applied to smooth reconstructed images."
- **`osem_superior_to_fbp_reconstruction`** (`AXIOM`, priority `22`) → `reconstruction_classification_verdict = statistical_iterative_superior_to_fbp`
  - _Section:_ Basic principles of BPL reconstruction
  > "Statistical iterative reconstruction methods based on maximum likelihood estimation such as ordered subsets expectation maximization (OSEM), have helped to significantly improved PET/CT image quality compared to analytical reconstruction methods such as filtered back projection (FBP)."
- **`no_advanced_reconstruction_conventional_osem_protocol`** (`NORMATIVE`, priority `10`) → `algorithm_recommendation = conventional_osem_post_filter_protocol`
  - _Section:_ Basic principles of BPL reconstruction
  > "Therefore, the number of iterations in OSEM to prevent image noise amplification is limited, and post-filters are applied to smooth reconstructed images."
- **`beta_only_adjustable_qclear_parameter`** (`AXIOM`, priority `28`) → `reconstruction_classification_verdict = bpl_penalized_likelihood` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear
  > "The penalization factor β is the only adjustable parameter in Q.Clear, and its careful optimization is fundamental to balancing image noise, contrast, and quantitative accuracy [25–27]."
- **`increased_beta_noise_reduction_contrast_loss`** (`COMPUTE`, priority `23`) → `image_quality_metric_finding = lower_noise_reduced_contrast` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear
  > "The findings of phantom studies have shown that increasing β reduces image noise while decreasing image contrast, emphasizing the need for case-specific adjustment [22, 28, 29]."
- **`optimal_beta_case_specific_context_dependent`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear
  > "The optimal β value varies depending on clinical objectives, imaging regions, target-to-background ratios (TBR) of lesions, radiotracer characteristics, and the amount of time needed to acquire images [27, 30, 31]."
- **`tailored_beta_snr_sbr_accuracy`** (`INFERENCE`, priority `20`) → `quantitative_accuracy_verdict = quantitative_accuracy_preserved` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear
  > "By tailoring the β value, Q.Clear can achieve high quantitative accuracy with superior signal-to-noise ratio (SNR) and signal-to-background ratio (SBR), even at noise levels comparable to those of OSEM [32]."
- **`qclear_dose_time_reduction_50_66`** (`NORMATIVE`, priority `17`) → `protocol_efficiency_recommendation = dose_or_time_reduction_50_66_pct`
  - _Section:_ Optimization of β value in Q.Clear
  > "This adaptability allows for significantly reduced injected radiotracer doses or acquisition durations, often by 50%–66% relative to OSEM [33–36]."
- **`beta_optimization_multi_criterion_mandate`** (`DECOMPOSITION`, priority `15`) → `beta_recommendation = 200` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear
  > "The β values should be optimized considering image quality, lesion detectability, quantitative accuracy, clinical objectives, and acquisition duration [37]."
- **`beta_outside_reported_optimal_range_excluded`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = quantitative_accuracy_altered` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear
  > "These tracer- and application-specific optimal β values, as identified in prior clinical and phantom-based studies, are summarized in Table 1."
- **`excessive_beta_artifact_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = excessive_regularization_artifact_risk`
  - _Section:_ Optimization of β value in Q.Clear
  > "The findings of phantom studies have shown that increasing β reduces image noise while decreasing image contrast, emphasizing the need for case-specific adjustment [22, 28, 29]."
- **`beta_400_fdg_pulmonary_nodules`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Teoh et al. 2015 [22]18F-FDGPulmonary nodules400Discovery 690 PET/CTPhantom and clinical"
- **`beta_150_small_pulmonary_nodules_8mm`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 150` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Howard et al. 2017 [39]18F-FDGSmall pulmonary nodules (mean diameter of 8 mm)150Discovery IQ PET/CTClinical"
- **`beta_450_synthetic_lesion_liver`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 450` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Wangerin et al. 2017 [40]18F-FDGSynthetic spherical lesions in liver and lung regions450 (liver); 250 (lung)Discovery 690 PET/CTClinical"
- **`beta_250_synthetic_lesion_lung`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = 250` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Wangerin et al. 2017 [40]18F-FDGSynthetic spherical lesions in liver and lung regions450 (liver); 250 (lung)Discovery 690 PET/CTClinical"
- **`beta_4000_y90_post_sirt_liver`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 4000` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Rowley et al. 2017 [41]90YPost- selective internal radiotherapy (SIRT) imaging for the treatment of liver malignancies4,000Discovery 710 PET/CTPhantom and clinical"
- **`beta_300_n13_ammonia_mbf`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "O’Doherty et al. 2017 [42]13N-NH3Quantitative myocardial blood flow (MBF) imaging300Discovery 710 PET/CTClinical"
- **`beta_200_fdg_brain_acquisition`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 200` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Reynes-Llompart et al. 2018 [27]18F-FDGBrain acquisitions (neuro-oncologic) and torso acquisitions (oncologic whole body acquisition)200 (brain); 350 (torso)Discovery IQ PET/CTPhantom and clinical"
- **`beta_350_fdg_torso_acquisition`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = 350` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Reynes-Llompart et al. 2018 [27]18F-FDGBrain acquisitions (neuro-oncologic) and torso acquisitions (oncologic whole body acquisition)200 (brain); 350 (torso)Discovery IQ PET/CTPhantom and clinical"
- **`beta_300_fluciclovine_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Teoh et al. 2018 [43]18F-fluciclovineProstate cancer300Discovery 710 PET/CTClinical"
- **`beta_400_fluorocholine_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Bjöersdorff et al. 2019 [44]18F-fluorocholineProstate cancer400–550Discovery MI PET/CTClinical"
- **`beta_200_subcentimeter_tumor_lesions`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 200` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Miwa et al. 2020 [45]18F-FDGSub-centimeter tumor lesions200Discovery MI PET/CTPhantom"
- **`beta_300_flutemetamol_with_psf`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Lindstrom et al. 2020 [46]18F-flutemetamolAlzheimer’s disease (AD) with Aβ pathology300Discovery MI PET/CTClinical"
- **`beta_350_hypoxia_nsclc`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 350` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Texte et al. 2020 [47]18F-FMISO/18F-FAZAHypoxia imaging of non-small cell lung carcinoma (NSCLC)350Discovery 710 PET/CTPhantom and clinical"
- **`beta_500_ga_citrate_castration_resistant`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 500` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Seo et al. 2020 [48]68 Ga-citrateProstate cancer with castration-resistantdisease500SIGNA PET/MRIPhantom and clinical"
- **`beta_400_naf_bone_metastases`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Yoshii et al. 2020 [34]18F-NaFBone metastases400Discovery MI PET/CTPhantom and clinical"
- **`beta_400_ga_rm2_psma_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Baratto et al. 2020 [49]68 Ga-RM2/68 Ga-PSMAProstate cancer400–600SIGNA PET/MRIClinical"
- **`beta_350_psma_1007_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 350` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Witkowska-Patena et al. 2020 [50]18F-PSMA-1007Prostate cancer350Discovery 710 PET/CTClinical"
- **`beta_1300_ga_dota_neuroendocrine`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 1300`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Chicheportiche et al. 2021 [33]68 Ga-DOTANeuroendocrine tumors1,300–1,600Discovery MI PET/CTPhantom and clinical"
- **`beta_3600_zr89_immuno_pet`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 3600` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Kirchner et al. 2021 [51]89Zr-immunoPET tracer89Zr-immuno PET imaging3,600Discovery 710 PET/CTClinical"
- **`beta_600_naf_skeletal_staging_obese`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 600` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Usmani et al. 2021 [52]18F-NaFSkeletal staging in obese patients600Discovery 710 PET/CTPhantom and clinical"
- **`beta_600_ga_psma_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 600` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Rijnsdorp et al. 2021[53]68 Ga-PSMAProstate cancer600Discovery 710 PET/CTClinical"
- **`beta_300_c11_pib_alzheimer`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Wagatsuma et al., 2022 [25]11C-PiB/18F-FDGAlzheimer’s disease (AD) with Aβ pathology300 (11C-PiB); 200 (18F-FDG)Discovery 710 PET/CTPhantom and clinical"
- **`beta_200_fdg_alzheimer`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 200` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Wagatsuma et al., 2022 [25]11C-PiB/18F-FDGAlzheimer’s disease (AD) with Aβ pathology300 (11C-PiB); 200 (18F-FDG)Discovery 710 PET/CTPhantom and clinical"
- **`beta_100_dynamic_brain_phno`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 100`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Ribeiro et al. 2022 [54]11C-PHNODynamic brain PET100–200SIGNA PET/MRIClinical"
- **`beta_350_fapi_high_uptake_lesions`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 350` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Ruan et al. 2023 [36]68 Ga-FAPILesions with obviously high FAPI uptake350SIGNA PET/MRIClinical"
- **`beta_400_psma11_biochemical_recurrence`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Margail et al. 2023 [56]68 Ga-PSMA-11Biochemical recurrenceof prostate cancer400–600Discovery 710 PET/CT and Discovery MI PET/CTClinical"
- **`beta_300_o15_water_cbf`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Young et al. 2023 [57]15O-H2ODynamic PET for quantitative cerebral blood flow (CBF) measurements300Discovery MI PET/CTClinical"
- **`beta_500_rectal_cancer_large_lesions`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 500` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Sadeghi et al. 2023 [58]18F-FDGRectal cancer detection using BGO-based PET500 (large lesions); 300(small lesions)Discovery IQ PET/CTPhantom and clinical"
- **`beta_300_rectal_cancer_small_lesions`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Sadeghi et al. 2023 [58]18F-FDGRectal cancer detection using BGO-based PET500 (large lesions); 300(small lesions)Discovery IQ PET/CTPhantom and clinical"
- **`beta_300_flutemetamol_amyloid_no_psf`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Fukuda et al. 2024 [59]18F-flutemetamolAmyloid PET imaging without PSF correction300Discovery MI PET/CTPhantom and clinical"
- **`beta_300_psma_radiomics_robustness`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Fooladi et al. 2024 [37]68 Ga-PSMARobustness of radiomics features in PSMA-PET images300–500Discovery IQ PET/CTPhantom and clinical"
- **`beta_600_flutemetamol_amyloid_no_psf`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = 600` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Wagatsuma et al. 2024 [60]18F-flutemetamolAmyloid PET imaging without PSF correction600Discovery MI PET/CTPhantom and clinical"
- **`beta_4000_y90_pet_mr_high_image_quality`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 4000`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Calatayud-Jordán et al. 2024 [61]90Y90Y PET/MR imaging after SIRT4,000 (high image quality); 1,500–2,000 (high quantitation)SIGNA PET/MRIPhantom"
- **`beta_1500_y90_pet_mr_high_quantitation`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = 1500`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Calatayud-Jordán et al. 2024 [61]90Y90Y PET/MR imaging after SIRT4,000 (high image quality); 1,500–2,000 (high quantitation)SIGNA PET/MRIPhantom"
- **`beta_1300_ga_dotanoc_neuroendocrine`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 1300`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Di Franco et al.\, 2024 [62]68 Ga-DOTANOCNeuroendocrine tumors1,300–1,600Discovery MI PET/CTClinical"
- **`beta_1500_zr89_phantom_quantitation`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 1500`
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Bonney et al. 2025 [63]89ZrOptimizing phantom studies for quantitative imaging1,500Discovery 710 PET/CTPhantom"
- **`qclear_superior_image_quality_quantitation_vs_osem`** (`INFERENCE`, priority `20`) → `reconstructed_image_quality = superior_to_osem_quantitation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "The established technical advantages of Q.Clear are better image quality while maintaining superior quantitation accuracy and SNR for lesions compared with OSEM [17, 22, 64, 65]."
- **`qclear_lesion_suv_higher_more_accurate`** (`INFERENCE`, priority `20`) → `quantitative_accuracy_verdict = quantitative_accuracy_improved` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "Furthermore, the standardized uptake values (SUVs) of lesions are higher and more accurate for Q.Clear than OSEM [22, 64, 66]."
- **`suvmax_lung_nodule_malignancy_subcm`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = improved_subcm_nodule_characterization` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "The ability of Q.Clear to differentiate malignant from benign lung nodules using SUVmax has significantly improved the diagnostic accuracy of sub-centimeter lesions (< 10 mm) compared with OSEM [64]."
- **`qclear_rectal_liver_met_suv_selective`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = lesion_suv_up_liver_background_stable` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "An investigation of liver metastases of rectal cancer has confirmed that Q.Clear selectively increases the SUV of metastatic lesions without affecting the SUV or levels of noise in the liver background [66]."
- **`qclear_cold_background_quantitation_superior`** (`INFERENCE`, priority `20`) → `quantitative_accuracy_verdict = cold_background_quantitation_superior` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "The performance of OSEM is poor in cold region due to convergence limitation. In contrast, the incorporated edge-preserving effects of the RDP in Q.Clear delivers superior quantitation accuracy in cold background area, such as lung [17, 21, 40]."
- **`qclear_pet_value_overestimation_exclusion`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = quantitative_accuracy_altered` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "However, Q.Clear might overestimate PET values under some clinical conditions [67]. For example, using Q.Clear to diagnose lymphoma using Deauville scores is challenging [68–71]."
- **`deauville_lymphoma_comparability_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = deauville_scoring_unreliable_qclear`
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "For example, using Q.Clear to diagnose lymphoma using Deauville scores is challenging [68–71]."
- **`lymphoma_followup_same_reconstruction_required`** (`REACTIVE`, priority `22`) → `follow_up_monitoring_trigger = reconstruction_aware_response_assessment`
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "However, Q.Clear might overestimate PET values under some clinical conditions [67]. For example, using Q.Clear to diagnose lymphoma using Deauville scores is challenging [68–71]."
- **`qclear_image_quality_high_bmi`** (`INFERENCE`, priority `20`) → `reconstructed_image_quality = improved_high_bmi_background_noise` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "Regardless, Q.Clear has substantially improved the quality of images acquired from patients who are overweight [72–75]."
- **`high_bmi_elevated_background_noise_finding`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = elevated_background_noise_small_lesion_risk`
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "This is particularly significant for patients with a high body mass index (BMI), and of elevated background image noise that renders the detection and quantitation of small abnormalities especially challenging [11, 72]."
- **`qclear_liver_snr_improved_high_bmi`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = liver_snr_improved_vs_osem` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "In contrast, Q.Clear has significantly improved liver SNR compared with OSEM in patients with high BMI [73]."
- **`activity_weight_linear_adjustment_mandate`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = activity_adjusted_linearly_by_weight` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "The authors of these reports have recommended that the amount of activity administered should be linearly adjusted according to body weight to optimize Q.Clear performance."
- **`proc_qclear_beta_optimization_dag`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Optimization of β value in Q.Clear / Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "These tracer- and application-specific optimal β values, as identified in prior clinical and phantom-based studies, are summarized in Table 1. The β values should be optimized considering image quality, lesion detectability, quantitative accuracy, clinical objectives, and acquisition duration [37]."
- **`imp_qclear_physical_evaluation_vs_osem`** (`IMPERATIVE`, priority `11`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "The established technical advantages of Q.Clear are better image quality while maintaining superior quantitation accuracy and SNR for lesions compared with OSEM [17, 22, 64, 65]. Furthermore, the standardized uptake values (SUVs) of lesions are higher and more accurate for Q.Clear than OSEM [22, 64, 66]."
- **`imp_qclear_weight_linear_activity_adjustment`** (`IMPERATIVE`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: physical evaluation of image quality, SNR, and SUV
  > "The authors of these reports have recommended that the amount of activity administered should be linearly adjusted according to body weight to optimize Q.Clear performance."
- **`q_clear_superior_small_metastasis_detectability`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = superior_small_metastasis_detectability` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Q.Clear delivers superior visual lesion detectability, particularly for small metastases in the lung and liver [22, 45, 76–78]."
- **`q_clear_detectability_sub_centimeter_lesions`** (`COMPUTE`, priority `22`) → `lesion_detectability_finding = enhanced_detection_sub_centimeter_lesions` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Q.Clear improves the spatial resolution and enhances the ability to detect lesions < 10 mm [28, 45, 78, 79]."
- **`q_clear_high_contrast_lesion_detection_favored`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = high_contrast_lesion_detection_favored`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Although the quantitative accuracy of Q.Clear is better for lung, than liver lesions [17], it can detect liver lesions in regions with higher contrast [40]."
- **`q_clear_low_contrast_lesion_concealment_risk`** (`CONSTRAINT`, priority `30`) → `artifact_alert = small_low_contrast_lesion_concealment_risk`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "However, like OSEM with post-filters, Q.Clear might cause small, low-contrast lesions to blend into the background, which warrants careful interpretation [40, 80]."
- **`q_clear_tof_small_low_contrast_lesion_detectability`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = tof_improves_small_low_contrast_detection`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "In addition, combining Q.Clear with TOF further improves the detectability of even small lesions with low contrast, and liver, over lung lesions are favored [76]."
- **`q_clear_automated_pulmonary_nodule_detection_support`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = automated_pulmonary_nodule_detection_improved`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Compared with OSEM, Q.Clear-based PET images improve the automated detection of small pulmonary nodules using deep learning [81]."
- **`q_clear_physiologic_uptake_mimic_enhancement`** (`REACTIVE`, priority `21`) → `quantitative_comparability_alert = physiologic_uptake_mimic_enhanced`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Changes in lesion detectability with Q.Clear might affect the interpretation of PET images. For example, in 18F-FDG tumor PET imaging, Q.Clear can prominently visualize small, metabolically active structures that are less apparent with OSEM."
- **`q_clear_reactive_nodal_sarcoid_like_detection`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = small_reactive_nodal_uptake_enhanced`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Moreover, Q.Clear enhances small reactive lymph nodes in the neck and bilateral hilar or mediastinal lymph nodes associated with tumor-related sarcoid-like reactions [11]."
- **`q_clear_reader_training_mandate`** (`NORMATIVE`, priority `18`) → `follow_up_monitoring_trigger = trained_reader_required_q_clear` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Thus, healthcare professionals using Q.Clear-based PET imaging reconstruction require a specific level of practical experience and training to understand the unique characteristics of clinical PET images reconstructed using Q.Clear [82]."
- **`psf_correction_gibbs_artifact_risk`** (`CONSTRAINT`, priority `30`) → `artifact_alert = gibbs_edge_artifact_risk_psf` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "However, concerns have arisen regarding the potential for Gibbs artifacts (edge artifacts) associated with PSF correction [84, 85]."
- **`gibbs_artifact_mitigation_by_rdp_beta`** (`NORMATIVE`, priority `20`) → `artifact_alert = gibbs_artifact_mitigated_by_rdp_beta`
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "The RDP effect and appropriate adjustment of the β value in Q.Clear can mitigate these artifacts [29, 86]."
- **`q_clear_no_psf_quantitative_exclusion`** (`CONSTRAINT`, priority `31`) → `quantitative_accuracy_verdict = quantitative_accuracy_inferior_to_psf` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "The image quality and quantitative values obtained from phantom images using Q.Clear without PSF correction were respectively equivalent to or better than those obtained using OSEM reconstruction, but were inferior to those obtained with Q.Clear with PSF correction."
- **`q_clear_no_psf_cortical_gibbs_resolution`** (`INFERENCE`, priority `20`) → `artifact_alert = cortical_gibbs_artifact_resolved_no_psf` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "We found that Q.Clear without PSF correction fixed the unnatural enhancement of cortical uptake in the brain caused by Gibbs artifacts [60]."
- **`q_clear_no_psf_artifact_critical_application`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = q_clear_no_psf_artifact_critical_use`
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "These findings suggest that Q.Clear without PSF correction could be a viable option for specific applications where minimizing the impact of artifacts is critical (Fig."
- **`q_clear_no_psf_optimal_beta_amyloid`** (`COMPUTE`, priority `23`) → `beta_recommendation = 800` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "In another study, we identified the optimal reconstruction parameters for Q.Clear without PSF correction for 18F-flutemetamol amyloid PET images, which was a γ factor of 10, 1 iteration, and a β value of 800 [59]."
- **`q_clear_no_psf_optimal_gamma_iteration`** (`DECOMPOSITION`, priority `15`) → `algorithm_recommendation = q_clear_no_psf_gamma10_iter1_beta800` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "In another study, we identified the optimal reconstruction parameters for Q.Clear without PSF correction for 18F-flutemetamol amyloid PET images, which was a γ factor of 10, 1 iteration, and a β value of 800 [59]."
- **`gamma_low_quadratic_smoothing_mode`** (`COMPUTE`, priority `22`) → `image_quality_metric_finding = low_gamma_quadratic_smoothing_mode` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "A lower γ factor in RDP works as a quadratic mode for smoothing, whereas a higher γ factor works as a linear mode for edge-preserving, thus enabling higher spatial resolution [87]."
- **`gamma_high_linear_edge_preserving_mode`** (`COMPUTE`, priority `22`) → `image_quality_metric_finding = high_gamma_edge_preserving_high_resolution` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "A lower γ factor in RDP works as a quadratic mode for smoothing, whereas a higher γ factor works as a linear mode for edge-preserving, thus enabling higher spatial resolution [87]."
- **`q_clear_spect_modality_scope_exclusion`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = ineligible_outside_pet_scope` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "Q.Clear has recently been implemented in the 360° ring-shaped CZT-based SPECT/CT system, StarGuide (GE HealthCare), extending its application beyond PET to SPECT imaging [88]."
- **`star_guide_regularization_configuration`** (`DECOMPOSITION`, priority `15`) → `protocol_readiness_verdict = regularization_term_selectable_rdp_mrp` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "In StarGuide, Q.Clear provides flexibility in regularization, allowing the user to choose between configurations with no regularization or with regularization terms such as the RDP or the median root prior (MRP) [89]."
- **`star_guide_lu177_quantification_accuracy`** (`COMPUTE`, priority `22`) → `image_quality_metric_finding = lu177_activity_deviation_within_10pct`
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "Danieli et al. evaluated the performance of the Q.Clear reconstruction algorithm for SPECT/CT and demonstrated its ability to accurately quantify 177Lu activity, with deviations within 10% in large volumes [90]."
- **`no_q_clear_detectability_advantage_conventional`** (`INFERENCE`, priority `12`) → `lesion_detectability_finding = no_q_clear_detectability_advantage`
  - _Section:_ Key technical aspects of Q.Clear: effects on visual lesion detectability
  > "Figure 3 shows that the improved lesion detectability of Q.Clear is attributed to the edge-preserving effects of the RDP."
- **`hyper_iterative_classified_bpl_penalized_likelihood`** (`AXIOM`, priority `29`) → `reconstruction_classification_verdict = bpl_penalized_likelihood` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "HYPER Iterative estimates reconstructed images by maximizing the BPL objective function (Eq. 3), which includes a penalty term U(f) to regulate image noise and the γ parameter that serves as a weighting factor to adjust the overall degree of the regularization."
- **`hyper_iterative_total_variation_penalty_membership`** (`AXIOM`, priority `28`) → `reconstruction_classification_verdict = total_variation_penalty_reconstruction` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "The type of penalty function in HYPER Iterative is total variation (TV) [92] that smooths only uniform regions while preserving sharp edges with large intensity gradients, ensuring enhanced edge preservation"
- **`hyper_iterative_beta_scale_normalized_0_1`** (`AXIOM`, priority `28`) → `beta_recommendation = 1.0` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "The regularization strength β is the only user-adjustable parameter and it ranges from 0 to 1."
- **`hyper_iterative_beta_upper_limit_100_umi_panorama`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = excluded_beta_limit_breach` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "However, in United Imaging Healthcare’s latest PET/CT scanners, such as the uMI Panorama [93], the upper limit of β has been extended to 100."
- **`hyper_iterative_beta_limit_breach_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = beta_exceeds_scanner_upper_limit`
  - _Section:_ Principles of HYPER Iterative
  > "However, in United Imaging Healthcare’s latest PET/CT scanners, such as the uMI Panorama [93], the upper limit of β has been extended to 100."
- **`hyper_iterative_beta_not_equivalent_to_q_clear_beta`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = excluded_cross_vendor_beta_transfer` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "However, the β values in Q.Clear and HYPER Iterative are not directly equivalent because HYPER Iterative also accounts for counts and spatial variations in PET images, which is important to understand."
- **`cross_vendor_beta_transfer_comparability_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = beta_scales_not_directly_equivalent` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "However, the β values in Q.Clear and HYPER Iterative are not directly equivalent because HYPER Iterative also accounts for counts and spatial variations in PET images, which is important to understand."
- **`hyper_iterative_protocol_ready_tof_psf_integrated`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = ready` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Principles of HYPER Iterative
  > "Furthermore, HYPER Iterative incorporates TOF and PSF corrections and automatically adjusts the number of iterations to ensure full convergence."
- **`hyper_iterative_in_reconstruction_noise_control_no_post_filter`** (`NORMATIVE`, priority `20`) → `algorithm_recommendation = in_reconstruction_noise_control_no_post_filter`
  - _Section:_ Principles of HYPER Iterative
  > "Unlike OSEM, where noise reduction is applied by filtering after reconstruction, HYPER Iterative integrates noise reduction into the reconstruction process, adjusting noise levels at each iteration."
- **`hyper_iterative_image_quality_optimum_beta_0_63`** (`COMPUTE`, priority `29`) → `beta_recommendation = 0.63`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "The QH,10 mm/N10 mm was maximal at β = 0.63 in HYPER Iterative."
- **`hyper_iterative_beta_contrast_noise_tradeoff_metric`** (`INFERENCE`, priority `22`) → `image_quality_metric_finding = higher_beta_lower_contrast_better_noise` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of HYPER Iterative
  > "Increasing the β value resulted in lower contrast but improved image noise characteristics (Fig. 7)."
- **`hyper_iterative_recovery_coefficient_superior_quantitation`** (`INFERENCE`, priority `22`) → `image_quality_metric_finding = higher_recovery_coefficient_than_osem` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of HYPER Iterative
  > "The higher recovery coefficient of HYPER Iterative compared with OSEM, even for 10-mm spheres, resulted in superior quantitation accuracy."
- **`hyper_iterative_spatial_resolution_superior_at_lower_beta`** (`INFERENCE`, priority `22`) → `image_quality_metric_finding = higher_spatial_resolution_at_lower_beta`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "The spatial resolution was noticeably higher for HYPER Iterative with a lower β value than OSEM (Fig. 8)."
- **`hyper_iterative_small_voxel_beta_cnr_lesion_detectability`** (`NORMATIVE`, priority `20`) → `image_quality_metric_finding = highest_cnr_beta_0_8_to_0_9`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "Combining small voxels (1 or 2 mm) with HYPER Iterative improves contrast and the image noise characteristics of small lesions and β values of 0.8–0.9 yielded the highest contrast-to-noise ratio (CNR), making them suitable for lesion detectability [99]."
- **`hyper_iterative_ultra_low_activity_overweight_efficiency`** (`NORMATIVE`, priority `20`) → `protocol_efficiency_recommendation = ultra_low_activity_total_body_fdg`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "The fundamental characteristics of HYPER Iterative in ultra-low activity 18F-FDG PET imaging of the total body (0.37 MBq/kg) were particularly beneficial for patients who were overweight [100]."
- **`hyper_iterative_excessive_beta_reduces_suv_constraint`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = excluded_unreliable_quantitation`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "However, the authors also noted that extremely high β values could reduce SUV and the visibility of some small lesions, and concluded that β values of 0.3–0.5 were optimal."
- **`hyper_iterative_excessive_beta_suv_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = reduced_suv_and_small_lesion_visibility`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "However, the authors also noted that extremely high β values could reduce SUV and the visibility of some small lesions, and concluded that β values of 0.3–0.5 were optimal."
- **`hyper_iterative_optimal_beta_0_3_to_0_5`** (`NORMATIVE`, priority `29`) → `beta_recommendation = 0.5`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "However, the authors also noted that extremely high β values could reduce SUV and the visibility of some small lesions, and concluded that β values of 0.3–0.5 were optimal."
- **`hyper_iterative_ga_pet_quantitative_accuracy_improved`** (`INFERENCE`, priority `22`) → `quantitative_accuracy_verdict = quantitative_accuracy_improved`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "Comparative studies of phantoms and clinical findings of 68 Ga-PET images have found that HYPER Iterative achieves both higher quantitative accuracy and SNR than OSEM [92, 97, 98]."
- **`hyper_iterative_shorter_scan_time_or_reduced_dose`** (`NORMATIVE`, priority `20`) → `protocol_efficiency_recommendation = shorter_scan_time_or_reduced_dose`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "Based on these findings, HYPER Iterative is considered to offer improved lesion detectability, higher quantitative accuracy, and the potential to maintain image quality even with shorter scan times or reduced radiotracer doses [103]."
- **`hyper_iterative_early_fapi_total_body_imaging_10min`** (`REACTIVE`, priority `22`) → `lesion_detectability_finding = early_total_body_fapi_small_lesion_visibility`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "They also revealed enhanced visualization of small metastatic lesions in lung cancer by HYPER Iterative compared with conventional OSEM, thus enabling effective early imaging using 18F-FAPI total-body PET images at 10 min after radiotracer injection [102]."
- **`hyper_iterative_radiomic_feature_stability_enhanced`** (`INFERENCE`, priority `20`) → `follow_up_monitoring_trigger = radiomic_feature_stability_enhanced`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "An acrylic spherical bead phantom (diameter: 4 or 8 mm) designed to replicate the heterogeneous distribution of 18F-FDG found that the stability of radiomic features was enhanced by HYPER Iterative compared with OSEM [96]."
- **`bpl_clinical_adoption_requires_characterization_understanding`** (`NORMATIVE`, priority `18`) → `protocol_readiness_verdict = bpl_characterization_understanding_required`
  - _Section:_ Summary of BPL reconstruction
  > "A thorough understanding of the characteristics of BPL is essential for optimizing PET imaging, and further clinical studies should strengthen the evidence supporting its value in clinical practice."
- **`bpl_quantitative_accuracy_preserved_high_image_quality`** (`INFERENCE`, priority `22`) → `quantitative_accuracy_verdict = quantitative_accuracy_preserved`
  - _Section:_ Summary of BPL reconstruction
  > "The application of PET as an imaging biomarker has attracted attention, and BPL methods align with these demands having high image quality and accurate quantitation."
- **`post_processing_dl_pathway_routing`** (`NORMATIVE`, priority `20`) → `reconstruction_pathway_verdict = post_processing_deep_learning` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "Although not strictly classified as deep learning-based reconstruction, post-processing deep learning methods are often included in this category [12]."
- **`gaussian_filtering_contrast_loss_guarded`** (`NORMATIVE`, priority `18`) → `lesion_detectability_finding = gaussian_filter_reduces_lesion_contrast`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "Traditional image noise reduction techniques such as Gaussian filtering apply smoothing uniformly across reconstructed PET images, potentially reducing lesion contrast."
- **`post_processing_dl_preserves_lesion_detail`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = targeted_denoising_preserves_lesion_detail`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "In contrast, post-processing deep learning methods learn the transformation process between high and low quality PET images, enabling targeted image noise reduction while preserving lesion detail."
- **`aice_unsupported_tracer_scanner_exclusion`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = excluded_unsupported_dl_combination` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "AiCECanon Medical SystemsPost-processing noise reductionResidual + DCNN18F-FDGCartesion Prime"
- **`aice_unsupported_combination_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = unsupported_dl_tracer_scanner_combination`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "AiCECanon Medical SystemsPost-processing noise reductionResidual + DCNN18F-FDGCartesion Prime"
- **`hyper_dlr_supported_system_routing`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = hyper_dlr_post_processing_denoising`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "HYPER DLRUnited Imaging HealthcarePost-processing noise reductionResidual + Dense + 2.5D U-Net18F-FDGuMI 550, uMI 780, uEXPLORER"
- **`hyper_dpr_supported_system_routing`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = hyper_dpr_hybrid_iterative_dl`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "HYPER DPRUnited Imaging HealthcareHybridFeedback Net + 2.5D CNN18F-FDGuMI 550, uMI 780, uEXPLORER, uMI Panorama"
- **`precision_dl_non_tof_only_exclusion`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = excluded_tof_input_conflict` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "Precision DLGE HealthCarePost-processing for non-TOF PET imageResidual + 3D U-Net18F-FDGOmni Legend"
- **`precision_dl_non_tof_conflict_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = precision_dl_requires_non_tof_input`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "Precision DLGE HealthCarePost-processing for non-TOF PET imageResidual + 3D U-Net18F-FDGOmni Legend"
- **`subtlepet_multi_tracer_vendor_neutral_routing`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = subtlepet_vendor_neutral_multi_tracer`
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "SubtlePETSubtle MedicalPost-processing noise reductionResidual + 2.5D U-Net18F-FDG, 18F-amyloid, 18F-DOPA, 18F-Choline, 18F-DCFPyL, 68 Ga-DOTATATE, 68 Ga-PSMAVendor-neutral"
- **`proc_hyper_iterative_nema_phantom_quality_evaluation`** (`PROCEDURAL`, priority `10`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of HYPER Iterative
  > "We evaluated the fundamental characteristics of HYPER Iterative using a NEMA body phantom with a uMI550 PET/CT system (United Imaging Healthcare) [94, 95]. The background activity concentration was 2.53 kBq/mL, with a sphere-to-background activity ratio of 4:1. We conducted a physical assessment by measuring %contrast (QH,10 mm), background variability (N10 mm), image quality indexes (QH,10 mm/N10 mm), and recovery coefficients [9]. Increasing the β value resulted in lower contrast but improved image noise characteristics (Fig. 7). The QH,10 mm/N10 mm was maximal at β = 0.63 in HYPER Iterative. The higher recovery coefficient of HYPER Iterative compared with OSEM, even for 10-mm spheres, resulted in superior quantitation accuracy. We acquired PET images of Hoffman and micro-sphere phantoms with a sufficient acquisition duration to visually assess spatial resolution. The spatial resolution was noticeably higher for HYPER Iterative with a lower β value than OSEM (Fig. 8). An acrylic spherical bead phantom (diameter: 4 or 8 mm) designed to replicate the heterogeneous distribution of 18F-FDG found that the stability of radiomic features was enhanced by HYPER Iterative compared with OSEM [96]."
- **`proc_hybrid_dpr_support_matrix_validation`** (`PROCEDURAL`, priority `9`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "Table 2 provides an overview of five deep learning-based PET reconstruction methods currently found in clinical PET systems."
- **`proc_post_processing_dl_support_matrix_validation`** (`PROCEDURAL`, priority `8`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "Table 2 provides an overview of five deep learning-based PET reconstruction methods currently found in clinical PET systems."
- **`subtlepet_vendor_neutral_integration_ready`** (`AXIOM`, priority `28`) → `protocol_readiness_verdict = ready` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET
  > "SubtlePET is a vendor-neutral commercial software, it can be integrated into PET/CT systems from various manufacturers."
- **`subtlepet_unsupported_tracer_excluded`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = unsupported_tracer_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET
  > "Supported radiotracers include 18F-FDG, 18F-labeled amyloid, 18F-DOPA, 18F-choline, 18F-DCFPyL, 68 Ga-DOTATATE, and 68 Ga-PSMA."
- **`subtlepet_unsupported_tracer_no_selection`** (`CONSTRAINT`, priority `30`) → `algorithm_recommendation = subtlepet_unsupported_tracer` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET
  > "Supported radiotracers include 18F-FDG, 18F-labeled amyloid, 18F-DOPA, 18F-choline, 18F-DCFPyL, 68 Ga-DOTATATE, and 68 Ga-PSMA."
- **`subtlepet_post_processing_denoising_class`** (`AXIOM`, priority `27`) → `reconstruction_classification_verdict = post_processing_deep_learning_denoising` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET
  > "The algorithm reduces noise by applying post-processing to reconstructed PET images."
- **`subtlepet_half_dose_or_scan_time_reduction`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = half_scan_time_or_dose_reduction`
  - _Section:_ SubtlePET
  > "Recent clinical evaluations of SubtlePET indicate that scan durations or administered doses can be reduced to ~ 50% of current standard protocols [112–115]."
- **`subtlepet_fdg_dose_66pct_with_cost_saving`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = fdg_dose_66pct_cost_reduction`
  - _Section:_ SubtlePET
  > "The tracer dose for 18F-FDG PET can be reduced to ~ 66% of the standard level using SubtlePET, resulting in an estimated 15%–20% reduction in tracer costs [112]."
- **`subtlepet_high_bmi_image_quality_gain`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = high_bmi_image_quality_improved`
  - _Section:_ SubtlePET
  > "SubtlePET improved the image quality of 18F-FDG PET images acquired from persons with a high BMI."
- **`subtlepet_psma_halved_acquisition_time_preserved`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = half_acquisition_time_psma_preserved`
  - _Section:_ SubtlePET
  > "Image quality was preserved and lesions were detected on 68 Ga-PSMA-11 PET images by SubtlePET within 50% the standard acquisition time [56]."
- **`subtlepet_suvmax_altered_comparability_barrier`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = quantitative_accuracy_altered` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET
  > "However, the SUVmax of lesions was substantially altered after processing."
- **`subtlepet_direct_comparison_prohibited`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = no_direct_conventional_comparison` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET
  > "Thus direct comparisons between images processed by SubtlePET and conventional reconstruction should not be recommended."
- **`subtlepet_response_classification_discordance_trigger`** (`REACTIVE`, priority `22`) → `follow_up_monitoring_trigger = response_classification_reconstruction_aware`
  - _Section:_ SubtlePET
  > "Combining standard and SubtlePET-denoised images across time points revealed that classifications in 10% of patients differed and that these differences could have influenced clinical management in 2%."
- **`aice_fdg_only_cartesion_prime_supported`** (`AXIOM`, priority `28`) → `protocol_readiness_verdict = ready` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "On a Cartesion Prime PET/CT system (Canon Medical Systems, Tokyo, Japan), AiCE can be applied to PET and CT using models dedicated to each modality."
- **`aice_unsupported_tracer_or_scanner_excluded`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = unsupported_tracer_or_scanner_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "This review focuses on its value to PET, in which AiCE reduces noise in reconstructed 18F-FDG PET images and improves overall image quality [119]."
- **`aice_unsupported_combination_no_selection`** (`CONSTRAINT`, priority `30`) → `algorithm_recommendation = aice_unsupported_combination` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "On a Cartesion Prime PET/CT system (Canon Medical Systems, Tokyo, Japan), AiCE can be applied to PET and CT using models dedicated to each modality."
- **`aice_post_processing_denoising_class`** (`AXIOM`, priority `27`) → `reconstruction_classification_verdict = post_processing_deep_learning_denoising` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "The AiCE is a deep learning-based image processing technology that is applicable to PET, CT [117] and MRI [118]."
- **`aice_dcnn_excessive_smoothing_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = dcnn_excessive_smoothing_risk`
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "However, DCNN-based denoising is at risk of excessive smoothing, which can reduce lesion conspicuity and overall contrast."
- **`aice_weighted_map_training_decomposition`** (`DECOMPOSITION`, priority `15`) → `image_quality_metric_finding = weighted_map_tumor_contrast_preservation` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "To address this, AiCE introduces weighted maps during training, assigning a weight of 10 to tumors and 1 to background areas."
- **`aice_weighted_maps_training_only`** (`DECOMPOSITION`, priority `15`) → `protocol_readiness_verdict = ready` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "These weighted maps are applied only during training, as the actual AiCE processing requires only PET images as input."
- **`aice_quantitative_accuracy_preserved`** (`INFERENCE`, priority `20`) → `quantitative_accuracy_verdict = quantitative_accuracy_preserved`
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "While Gaussian filtering reduces SUVmax and SUVpeak, AiCE suppresses noise more effectively without compromising quantitative accuracy [120]."
- **`aice_small_lesion_detectability_finding`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = improved_lesion_contrast_detection`
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "Compared with Gaussian filter, AiCE combines noise reduction with improved lesion contrast, which facilitates small lesion detection [120]."
- **`aice_axillary_node_diagnosis_comparable`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = axillary_node_diagnosis_comparable`
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "An assessment of 18F-FDG PET imaging for breast cancer found that AiCE improved both image quality and quantitation, and that the ability to diagnose axillary lymph nodes was comparable to that of conventional reconstruction [121]."
- **`hyper_dlr_fdg_only_supported`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = unsupported_tracer_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "HYPER DLR is a deep learning-based denoising method for reconstructed 18F-FDG PET images [122]."
- **`hyper_dlr_post_processing_denoising_class`** (`AXIOM`, priority `27`) → `reconstruction_classification_verdict = post_processing_deep_learning_denoising` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "The algorithm uses a residual learning approach that estimates the difference between low- and high-quality images."
- **`hyper_dlr_head_body_model_selection`** (`NORMATIVE`, priority `17`) → `algorithm_recommendation = hyper_dlr_head_body_model`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "The Head and Body models are dedicated to brain and whole-body PET imaging, respectively."
- **`hyper_dlr_dose_reduction_25_to_50_pct`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = dose_reduction_25_to_50_pct`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "The administered dose was reduced to 25%–50% of the standard during clinical assessments without compromising image quality or quantitative accuracy [122]."
- **`hyper_dlr_high_bmi_half_dose_reduction`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = high_bmi_half_dose_reduction`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "Image noise reduction was particularly notable in patients with a high BMI because it led to a 50% dose reduction."
- **`hyper_dlr_gaussian_contrast_preference_caveat`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = gaussian_contrast_preference_experience`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "Subjective evaluations of lesion contrast tended to favor Gaussian-filtered images over those processed with HYPER DLR."
- **`hyper_dlr_20s_scan_quantitative_accuracy_preserved`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = scan_20s_quantitative_accuracy_preserved`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "Scanning could be reduced to 20 s for colorectal and hepatic metastases without affecting quantitative accuracy (Fig. 13) [123]."
- **`hyper_dlr_120s_comparable_to_300s_gaussian`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = 120s_comparable_300s_gaussian`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "When PET images were reconstructed with HYPER DLR from 120-s acquisitions, the quality of images was comparable to that of Gaussian-filtered images from 300-s scans."
- **`hyper_dlr_short_acquisition_suvmax_elevation`** (`REACTIVE`, priority `22`) → `quantitative_comparability_alert = shortened_acquisition_suvmax_elevated`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "HYPER DLR mitigates the effects of shortened acquisition times that generally increase noise and can lead to elevated SUVmax values."
- **`hyper_dlr_short_acquisition_small_liver_lesion_blur`** (`CONSTRAINT`, priority `30`) → `artifact_alert = subcentimeter_liver_lesion_blurring`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "However, small liver metastases might be more difficult to detect when the acquisition duration is too short."
- **`hyper_dlr_subcentimeter_blur_detectability_finding`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = subcentimeter_lesion_blurred_vs_gaussian`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "Compared with the 300-s Gaussian-filtered image (reference), sub-centimeter liver metastases (red arrow) appear blurred in HYPER DLR images."
- **`no_deep_learning_reduction_without_method_selection`** (`NORMATIVE`, priority `10`) → `protocol_efficiency_recommendation = no_dl_reduction_available` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET / Advanced Intelligent Clear-IQ Engine (AiCE) / uAI HYPER deep learning reconstruction (HYPER DLR)
  > "Recent clinical evaluations of SubtlePET indicate that scan durations or administered doses can be reduced to ~ 50% of current standard protocols [112–115]."
- **`no_dl_method_selected_conservative_pathway`** (`NORMATIVE`, priority `10`) → `reconstruction_pathway_verdict = no_deep_learning_pathway_selected` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ SubtlePET / Advanced Intelligent Clear-IQ Engine (AiCE) / uAI HYPER deep learning reconstruction (HYPER DLR)
  > "SubtlePET (Subtle Medical) and approved by the FDA in 2019, is one of the earliest deep learning-based image processing technologies for PET [110]."
- **`hyper_dpr_hybrid_iterative_classification`** (`AXIOM`, priority `28`) → `protocol_efficiency_recommendation = hybrid_iterative_deep_learning_reconstruction` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "HYPER DPR is a hybrid deep learning-based iterative reconstruction method [124]."
- **`hyper_dpr_in_loop_dual_cnn_decomposition`** (`DECOMPOSITION`, priority `15`) → `reconstruction_classification_verdict = dual_cnn_in_loop_reconstruction` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "The method includes two CNN modules within the reconstruction loop. One is a denoising network (CNN-DE) that suppresses noise and the other is an enhancement network (CNN-EH) to preserve edges and improve contrast [124, 125] (Fig. 14)."
- **`hyper_dpr_third_dose_efficiency`** (`NORMATIVE`, priority `18`) → `protocol_efficiency_recommendation = dose_reduced_to_one_third` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "HYPER DPR improves small-lesion contrast and detection performance, even when the tracer dose is reduced to one-third of the standard amount, while maintaining quantitative reliability and uniformity in background regions such as blood and muscle (Fig. 15) [126]."
- **`hyper_dpr_lymphoma_deauville_preserved`** (`NORMATIVE`, priority `18`) → `quantitative_accuracy_verdict = quantitative_accuracy_preserved`
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "Furthermore, HYPER DPR preserved image quality and Deauville scoring accuracy of images acquired from patients with lymphoma under conditions of a low dose or a short acquisition period, thus supporting its clinical applicability to protocols with reduced exposure to activity [127]."
- **`hyper_dpr_suv_comparability_barrier`** (`CONSTRAINT`, priority `30`) → `quantitative_accuracy_verdict = quantitative_accuracy_altered` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "However, as with other next-generation reconstruction methods, the SUVmax of lesions is often higher when reconstructed with HYPER DPR than conventional OSEM."
- **`hyper_dpr_suvmax_comparability_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = suvmax_comparability_lost` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "This discrepancy can impact established clinical criteria, underscoring the need to update quantitative standards as PET technology evolves."
- **`hyper_dpr_response_assessment_trigger`** (`REACTIVE`, priority `22`) → `follow_up_monitoring_trigger = reconstruction_aware_response_assessment`
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "A comparative study of patients with lung cancer found that HYPER DPR resulted in higher SUVmax, SUVmean, and TBR, along with lower metabolic tumor volumes compared to OSEM, particularly in solid nodules [128]."
- **`precision_dl_tof_input_exclusion`** (`CONSTRAINT`, priority `30`) → `artifact_alert = unsupported_tof_input_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Precision DL
  > "This method is applied to PET data reconstructed without TOF to approximate the benefits of TOF information, and generate TOF-like PET images."
- **`precision_dl_selection_non_tof`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = precision_dl_non_tof_reconstruction` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Precision DL
  > "Precision DL is a deep learning-based reconstruction method designed to learn the difference between PET images with and without TOF, rather than simply denoising [129]."
- **`precision_dl_lpdl_beta_target`** (`COMPUTE`, priority `23`) → `beta_recommendation = 960`
  - _Section:_ Precision DL
  > "Low (β ≈ 960), medium (β ≈ 450), and high (β ≈ 335) parameter settings increase the amount of contrast enhancement at the cost of reducing noise suppression."
- **`precision_dl_mpdl_beta_target`** (`COMPUTE`, priority `23`) → `beta_recommendation = 450`
  - _Section:_ Precision DL
  > "Low (β ≈ 960), medium (β ≈ 450), and high (β ≈ 335) parameter settings increase the amount of contrast enhancement at the cost of reducing noise suppression."
- **`precision_dl_hpdl_beta_target`** (`COMPUTE`, priority `23`) → `beta_recommendation = 335`
  - _Section:_ Precision DL
  > "Low (β ≈ 960), medium (β ≈ 450), and high (β ≈ 335) parameter settings increase the amount of contrast enhancement at the cost of reducing noise suppression."
- **`precision_dl_strength_snr_sbr_increase`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = increased_snr_and_sbr`
  - _Section:_ Precision DL
  > "As the output strength of Precision DL increases from low to high, noise levels, SBR, and SNR also increase [130]."
- **`precision_dl_omni_legend_oncologic_recommendation`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 500` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Precision DL
  > "Q.Clear with a β value of 500–600 combined with MPDL is recommended for oncologic PET/CT imaging with the Omni Legend [130]."
- **`precision_dl_omni_legend_algorithm_recommendation`** (`NORMATIVE`, priority `17`) → `algorithm_recommendation = q_clear_with_mpdl_omni_legend` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Precision DL
  > "A combination of Q.Clear and Precision DL further improved SUVmax and image quality compared with OSEM + PSF."
- **`precision_dl_high_background_lesion_detection`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = improved_high_background_detection`
  - _Section:_ Precision DL
  > "We found that Precision DL reduced noise and background variability while increasing SUVmax for small lesions, particularly in high-background regions such as the liver and mediastinum (Fig. 17) [130, 132]."
- **`precision_dl_diaphragm_ac_artifact_alert`** (`INFERENCE`, priority `20`) → `artifact_alert = diaphragm_ac_artifact_reduced`
  - _Section:_ Precision DL
  > "Precision DL can reduce attenuation correction artifacts near the diaphragm, which are often visible in PET images reconstructed without TOF [129]."
- **`precision_dl_tracer_extension_selection`** (`NORMATIVE`, priority `16`) → `algorithm_recommendation = precision_dl_theranostic_tracer_supported`
  - _Section:_ Precision DL
  > "While Precision DL was initially applicable only to 18F-FDG, recent advances have extended its application to other tracers such as 18F-PSMA, 68 Ga-PSMA, and 68 Ga-DOTATATE PET for theranostic imaging [4, 136]."
- **`proc_precision_dl_beta_then_output_strength_workflow`** (`PROCEDURAL`, priority `12`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Precision DL
  > "After PET image acquisition, users can select a β value for Q.Clear and specify the output strength of Precision DL as low (LPDL), medium (MPDL), or high (HPDL), depending on the clinical objective."
- **`proc_hyper_dpr_in_loop_reconstruction_dag`** (`PROCEDURAL`, priority `14`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ uAI HYPER deep progressive reconstruction (HYPER DPR)
  > "After generating an initial image using OSEM, CNN-DE and CNN-EH are alternately applied, with each iteration blending the previous image and the CNN-processed output."
- **`q_clear_lesion_suv_exceeds_osem`** (`INFERENCE`, priority `22`) → `quantitative_accuracy_verdict = quantitative_accuracy_altered` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 3
  > "B Iliac lymph node uptake due to malignant lymphoma. Whereas liver SUVs are comparable, those of Q.Clear were higher than OSEM for iliac lymph nodes."
- **`q_clear_suv_comparability_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = lesion_suv_shift_vs_osem` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 3
  > "A Incidental findings of nodule in left mammary gland with SUVs of 1.8 and 5.0 determined by OSEM and Q.Clear, respectively."
- **`q_clear_prostate_nodal_detectability_finding`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = small_nodal_metastases_enhanced`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 3
  > "C Ability of Q.Clear to detect small lymph nodes metastasized from prostate cancer improved owing to noise reduction of 68 Ga-PSMA PET images."
- **`q_clear_lymphoma_matv_detection_trigger`** (`REACTIVE`, priority `21`) → `follow_up_monitoring_trigger = reconstruction_consistent_response_assessment`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 3
  > "D Red and black arrows respectively indicate SUVmean and metabolic active tumor volume (MATV) of malignant lymphoma. Ability of Q.Clear to detect small lymph nodes is enhanced due to reduced image noise."
- **`q_clear_no_psf_quantitative_exclusion_c10`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = psf_omission_alternative_only` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "These findings suggest that Q.Clear without PSF correction could be a viable option for specific applications where minimizing the impact of artifacts is critical (Fig. 4)."
- **`gibbs_artifact_resolved_without_psf`** (`CONSTRAINT`, priority `30`) → `artifact_alert = gibbs_artifact_resolved_without_psf` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 4
  > "Gibbs artifacts revealed by Q.Clear disappear without PSF."
- **`no_psf_blocks_beta_optimization`** (`INFERENCE`, priority `20`) → `beta_recommendation = 600`
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Wagatsuma et al. 2024 [60] | 18F-flutemetamol | Amyloid PET imaging without PSF correction | 600 | Discovery MI PET/CT | Phantom and clinical"
- **`hyper_iterative_high_bmi_noise_reduction`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = noise_reduction_with_preserved_contrast`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 6
  > "Fig. 6: Effects HYPER Iterative in a 59-year-old male with BMI = 41.3. Higher β values result in increased image noise reduction while maintaining contrast"
- **`hyper_iterative_nema_phantom_metric_finding`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = nema_phantom_metrics_assessed`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 7
  > "Fig. 7: Basic physical characteristics of HYPER Iterative evaluated using NEMA body phantom. Physical characteristics of %contrast QH,10 mm, background variability (N10 mm), image quality metric (QH,10 mm/N10 mm), and recovery coefficient were assessed"
- **`osem_no_tof_comparator_configuration`** (`NORMATIVE`, priority `18`) → `protocol_readiness_verdict = ready`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 8
  > "OSEM conditions for (A) was OSEM + PSF + TOF with 3 iterations, 20 subsets, no smoothing"
- **`osem_tof_post_filter_subobligation`** (`DECOMPOSITION`, priority `15`) → `protocol_readiness_verdict = ready`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 8
  > "and OSEM + TOF with 4 iterations, 20 subsets, 5 mm post filter (non-local means and Gaussian filter [Smooth3]) for (B)"
- **`subtlepet_high_bmi_half_time_efficiency`** (`NORMATIVE`, priority `17`) → `protocol_efficiency_recommendation = half_time_acquisition_preserved`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 9
  > "Fig. 9: Axial attenuation-corrected and MIP PET images reconstructed with full-time, half-time, and half-time acquisitions with SubtlePET. A Female patient with breast cancer weighing 60 kg (BMI, 26.7). B Male patient with lung cancer weighing 98 kg (BMI 32.4)."
- **`aice_post_processing_pathway`** (`AXIOM`, priority `26`) → `reconstruction_pathway_verdict = post_processing_deep_learning` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 10
  > "Fig. 10: Model architecture of AiCE and weighted map concept. A weighted map highlights regions requiring contrast preservation while training. Only PET images are used as input in final AiCE processing."
- **`aice_small_lesion_detectability_finding_c10`** (`INFERENCE`, priority `20`) → `lesion_detectability_finding = improved_small_lesion_detection`
  - _Section:_ Advanced Intelligent Clear-IQ Engine (AiCE)
  > "Compared with Gaussian filter, AiCE combines noise reduction with improved lesion contrast, which facilitates small lesion detection [120]."
- **`hyper_dlr_post_processing_pathway`** (`AXIOM`, priority `26`) → `reconstruction_pathway_verdict = post_processing_deep_learning` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 12
  > "Fig. 12: HYPER DLR model architecture. Upper layers incorporate dense connections to preserve high-resolution information, whereas lower layers use sparse connections to balance computational complexity and efficiency."
- **`hyper_dlr_shortened_acquisition_efficiency`** (`NORMATIVE`, priority `17`) → `protocol_efficiency_recommendation = shortened_acquisition_noise_reduced`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "Axial PET images of (A) colon cancer, (B) liver metastasis acquired at 10, 20, 30, 60, and 120 s were reconstructed with HYPER DLR, which substantially reduced image noise and improved image quality (C)."
- **`hyper_dlr_subcentimeter_blurring_warning`** (`CONSTRAINT`, priority `30`) → `lesion_detectability_finding = subcentimeter_lesion_blurring_risk`
  - _Section:_ uAI HYPER deep learning reconstruction (HYPER DLR)
  > "However, small liver metastases might be more difficult to detect when the acquisition duration is too short."
- **`hyper_dpr_hybrid_pathway`** (`AXIOM`, priority `26`) → `reconstruction_pathway_verdict = hybrid_iterative_deep_learning` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 14
  > "Fig. 14: HYPER DPR architecture. Alternating input images pass through CNN-DE and CNN-EH blocks. Both networks use a feedback-block design."
- **`hyper_dpr_one_third_duration_efficiency`** (`NORMATIVE`, priority `17`) → `protocol_efficiency_recommendation = one_third_acquisition_duration`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 15
  > "We reconstructed PET data using both algorithms at full and one-third acquisition durations to enable a comprehensive comparison."
- **`hyper_dpr_noise_edge_finding`** (`INFERENCE`, priority `20`) → `image_quality_metric_finding = reduced_noise_enhanced_edge_definition`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 15
  > "Image noise is reduced and edge definition is enhanced in 18F-FDG PET images reconstructed by HYPER DPR compared with OSEM at the same acquisition time."
- **`precision_dl_requires_non_tof_input_c10`** (`CONSTRAINT`, priority `30`) → `reconstruction_pathway_verdict = dl_pathway_excluded` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 16
  > "Fig. 16: Precision DL architecture. Residual learning is used to estimate differences between images without and with TOF. Final output is generated by adding this residual to the non-TOF image."
- **`precision_dl_non_tof_input_requirement_alert`** (`CONSTRAINT`, priority `30`) → `artifact_alert = non_tof_input_required_for_precision_dl` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 16
  > "Residual learning is used to estimate differences between images without and with TOF."
- **`precision_dl_omni_legend_beta_mpdl_recommendation`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 550`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 17
  > "Fig. 17: Non-TOF 18F-FDG PET images processed with varying strength of Precision DL. Applying Precision DL improves noise characteristics while maintaining quantitative accuracy. Increasing the Precision DL intensity further enhances lesion contrast."
- **`precision_dl_dose_reduction_guarded`** (`NORMATIVE`, priority `16`) → `protocol_efficiency_recommendation = noise_reduced_quantitative_accuracy_maintained`
  - _Section:_ Extracted Figure & Algorithm Captions / Fig. 17
  > "Applying Precision DL improves noise characteristics while maintaining quantitative accuracy."
- **`bpl_beta750_classification`** (`AXIOM`, priority `26`) → `reconstruction_classification_verdict = bpl_penalized_likelihood` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Transcribed Flowchart Figures
  > "**β750** (Bayesian Penalized Likelihood [BPL] reconstruction with penalization factor β = 750)"
- **`transcribed_figure_beta_recommendation`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 750`
  - _Section:_ Transcribed Flowchart Figures
  > "**β750** (Bayesian Penalized Likelihood [BPL] reconstruction with penalization factor β = 750)"
- **`bpl_shortened_acquisition_efficiency`** (`REACTIVE`, priority `21`) → `protocol_efficiency_recommendation = shortened_acquisition_bpl_lesion_signal`
  - _Section:_ Transcribed Flowchart Figures
  > "- **Horizontal Axis (Acquisition Duration):** `2.5 min`, `5.0 min`, `10 min`"
- **`beta_150_small_pulmonary_nodules`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 150` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Howard et al. 2017 [39] | 18F-FDG | Small pulmonary nodules (mean diameter of 8 mm) | 150 | Discovery IQ PET/CT | Clinical"
- **`beta_200_subcentimeter_tumor_lesions_c10`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 200` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Miwa et al. 2020 [45] | 18F-FDG | Sub-centimeter tumor lesions | 200 | Discovery MI PET/CT | Phantom"
- **`beta_300_myocardial_blood_flow`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "O’Doherty et al. 2017 [42] | 13N-NH3 | Quantitative myocardial blood flow (MBF) imaging | 300 | Discovery 710 PET/CT | Clinical"
- **`beta_300_cerebral_blood_flow`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Young et al. 2023 [57] | 15O-H2O | Dynamic PET for quantitative cerebral blood flow (CBF) measurements | 300 | Discovery MI PET/CT | Clinical"
- **`beta_300_alzheimer_amyloid_with_psf`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Lindstrom et al. 2020 [46] | 18F-flutemetamol | Alzheimer’s disease (AD) with Aβ pathology | 300 | Discovery MI PET/CT | Clinical"
- **`beta_300_fluciclovine_prostate_c10`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 300` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Teoh et al. 2018 [43] | 18F-fluciclovine | Prostate cancer | 300 | Discovery 710 PET/CT | Clinical"
- **`beta_350_hypoxia_nsclc_c10`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 350` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Texte et al. 2020 [47] | 18F-FMISO/18F-FAZA | Hypoxia imaging of non-small cell lung carcinoma (NSCLC) | 350 | Discovery 710 PET/CT | Phantom and clinical"
- **`beta_350_psma1007_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 350` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Witkowska-Patena et al. 2020 [50] | 18F-PSMA-1007 | Prostate cancer | 350 | Discovery 710 PET/CT | Clinical"
- **`beta_400_bone_metastases_naf`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Yoshii et al. 2020 [34] | 18F-NaF | Bone metastases | 400 | Discovery MI PET/CT | Phantom and clinical"
- **`beta_400_general_tumor_pet_mri`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Tian et al. 2022 [55] | 18F-FDG | General tumor PET/MRI imaging | 400 | SIGNA PET/MRI | Phantom and clinical"
- **`beta_500_psma_prostate`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 600`
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Rijnsdorp et al. 2021[53] | 68Ga-PSMA | Prostate cancer | 600 | Discovery 710 PET/CT | Clinical"
- **`beta_1300_1600_neuroendocrine_tumors`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 1450`
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Di Franco et al.\, 2024 [62] | 68Ga-DOTANOC | Neuroendocrine tumors | 1,300–1,600 | Discovery MI PET/CT | Clinical"
- **`beta_3600_immuno_pet`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 3600` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Kirchner et al. 2021 [51] | 89Zr-immunoPET tracer | 89Zr-immuno PET imaging | 3,600 | Discovery 710 PET/CT | Clinical"
- **`beta_4000_post_sirt_y90`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 4000` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Rowley et al. 2017 [41] | 90Y | Post- selective internal radiotherapy (SIRT) imaging for the treatment of liver malignancies | 4,000 | Discovery 710 PET/CT | Phantom and clinical"
- **`beta_1500_2000_y90_high_quantitation`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 1750`
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Calatayud-Jordán et al. 2024 [61] | 90Y | 90Y PET/MR imaging after SIRT | 4,000 (high image quality); 1,500–2,000 (high quantitation) | SIGNA PET/MRI | Phantom"
- **`beta_500_300_rectal_lesion_size_strata`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 500`
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Sadeghi et al. 2023 [58] | 18F-FDG | Rectal cancer detection using BGO-based PET | 500 (large lesions); 300(small lesions) | Discovery IQ PET/CT | Phantom and clinical"
- **`beta_300_500_psma_radiomics`** (`NORMATIVE`, priority `18`) → `beta_recommendation = 400`
  - _Section:_ REFERENCED STRUCTURED TABLES / Table 1
  > "Fooladi et al. 2024 [37] | 68Ga-PSMA | Robustness of radiomics features in PSMA-PET images | 300–500 | Discovery IQ PET/CT | Phantom and clinical"
- **`imper_q_clear_beta_table_lookup`** (`IMPERATIVE`, priority `18`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Extracted Figure & Algorithm Captions / Transcribed Flowchart Figures (referenced Table 1)
  > "| Howard et al. 2017 [39] | 18F-FDG | Small pulmonary nodules (mean diameter of 8 mm) | 150 | Discovery IQ PET/CT | Clinical |"
- **`proc_hyper_iterative_nema_metric_dag`** (`PROCEDURAL`, priority `17`) — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Key technical aspects of HYPER Iterative
  > "The QH,10 mm/N10 mm was maximal at β = 0.63 in HYPER Iterative."
- **`beta_4000_reported_optimal_boundary`** (`NORMATIVE`, priority `18`) → `quantitative_accuracy_verdict = quantitative_accuracy_preserved` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Table 1: Summary of optimized β values for Q.Clear in various PET imaging settings
  > "Rowley et al. 2017 [41] | 90Y | Post- selective internal radiotherapy (SIRT) imaging for the treatment of liver malignancies | 4,000 | Discovery 710 PET/CT | Phantom and clinical"
- **`hyper_dpr_unsupported_tracer_excluded`** (`CONSTRAINT`, priority `30`) → `protocol_readiness_verdict = excluded_unsupported_dl_combination` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "HYPER DPRUnited Imaging HealthcareHybridFeedback Net + 2.5D CNN18F-FDGuMI 550, uMI 780, uEXPLORER, uMI Panorama"
- **`hyper_dpr_unsupported_tracer_alert`** (`CONSTRAINT`, priority `30`) → `quantitative_comparability_alert = unsupported_dl_tracer_scanner_combination` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Basic principles of deep learning-based PET reconstruction
  > "HYPER DPRUnited Imaging HealthcareHybridFeedback Net + 2.5D CNN18F-FDGuMI 550, uMI 780, uEXPLORER, uMI Panorama"
- **`q_clear_no_psf_gamma10_algorithm_recommendation`** (`NORMATIVE`, priority `18`) → `algorithm_recommendation = q_clear_no_psf_gamma10_iter1_beta800` — **✓ Approved (1):** YPipe Auto-Review
  - _Section:_ Technical limitations and challenges in Q.Clear: Q.Clear without PSF correction, γ factor adjustment, and application to SPECT
  > "In another study, we identified the optimal reconstruction parameters for Q.Clear without PSF correction for 18F-flutemetamol amyloid PET images, which was a γ factor of 10, 1 iteration, and a β value of 800 [59]."
- **`hyper_iterative_small_voxel_beta_recommendation`** (`NORMATIVE`, priority `29`) → `beta_recommendation = 0.85`
  - _Section:_ Key technical aspects of HYPER Iterative
  > "Combining small voxels (1 or 2 mm) with HYPER Iterative improves contrast and the image noise characteristics of small lesions and β values of 0.8–0.9 yielded the highest contrast-to-noise ratio (CNR), making them suitable for lesion detectability [99]."

## Ontology, Taxonomies & Grounded Concepts

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical:radiology_and_imaging:positron_emission_tomography`** (parent: `medical`) · `schema:ImagingTest` — Domain of PET imaging, including acquisition protocols, reconstruction algorithms, and quantitative image quality assessment.
- **`medical:radiography/image_reconstruction`** (parent: `medical:nuclear_medicine`) · `schema:ImagingTest` — Image reconstruction domain covering statistical iterative, Bayesian penalized likelihood, and deep learning reconstruction algorithms.
- **`medical:oncologic/molecular_imaging`** (parent: `medical`) · `schema:ImagingTest` — Molecular imaging domain covering oncologic radiotracer applications such as PSMA, FAPI, FDG, and DOTANOC PET.
- **`medical:nuclear_medicine`** (parent: `medical`) · `schema:MedicalSpecialty` — Specialty concerned with radiopharmaceutical-based diagnostic and therapeutic imaging, including PET reconstruction parameter optimization.
- **`medical:positron_emission_tomography`** (parent: `medical:nuclear_medicine`) · `schema:ImagingTest` — PET imaging domain covering tracer-based functional imaging of cancer and neurodegenerative disease.
- **`medical:image_reconstruction`** (parent: `medical:radiography`) · `schema:ImagingTest` — Image reconstruction domain covering analytical, statistical iterative, Bayesian penalized likelihood, and deep learning reconstruction algorithms.
- **`medical:molecular_imaging`** (parent: `medical`) · `schema:MedicalSpecialty` — Domain of in vivo molecular tracer imaging for oncology, neurology, and cardiology applications.
- **`medical:pet_image_reconstruction`** (parent: `medical`) · `schema:ImagingTest` — Computational reconstruction of PET emission data, spanning analytical, statistical iterative, Bayesian penalized likelihood, and deep learning methods.
- **`medical:nuclear_medicine_pet_reconstruction`** (parent: `medical`) · `schema:ImagingTest` — Domain covering PET image reconstruction algorithms, including Bayesian penalized likelihood and deep learning-based post-processing and hybrid iterative methods.
- **`medical:bayesian_penalized_likelihood_reconstruction`** (parent: `medical:pet_image_reconstruction`) · `schema:MedicalEntity` — Maximum a posteriori reconstruction family using penalty functions (relative difference penalty or total variation) to regularize noise while preserving quantitative accuracy.
- **`medical:deep_learning_image_reconstruction`** (parent: `medical:pet_image_reconstruction`) · `schema:ImagingTest` — Neural network-based PET reconstruction subdivided into direct, hybrid in-loop, and post-processing approaches.
- **`medical:radiology_and_imaging/nuclear_medicine`** (parent: `medical`) · `schema:MedicalSpecialty` — Nuclear medicine imaging domain covering PET, PET/CT, PET/MRI, and SPECT acquisition and reconstruction.

### Grounded Entities (Top 25 of 194)

| Entity ID | Label | Broader (`skos:broader`) | Verified External Codes / Links |
| --- | --- | --- | --- |
| `pet_image_reconstruction` | PET image reconstruction | — | `mesh:D049268`, `mesh:D007091`, `mesh:D006801` |
| `bayesian_penalized_likelihood_reconstruction` | Bayesian penalized likelihood reconstruction | — | `mesh:D001499`, `mesh:D016013` |
| `deep_learning_reconstruction` | Deep learning-based PET image reconstruction | — | `mesh:D000077321` |
| `post_processing_denoising` | Post-processing deep learning denoising | — | — |
| `hybrid_iterative_deep_learning_reconstruction` | Hybrid iterative deep learning reconstruction | — | — |
| `statistical_iterative_reconstruction` | Statistical iterative reconstruction | — | — |
| `q_clear` | Q.Clear | — | — |
| `hyper_iterative` | HYPER Iterative | — | — |
| `subtlepet` | SubtlePET | — | — |
| `aice` | Advanced Intelligent Clear-IQ Engine | — | — |
| `hyper_dlr` | uAI HYPER deep learning reconstruction | — | — |
| `hyper_dpr` | uAI HYPER deep progressive reconstruction | — | — |
| `precision_dl` | Precision DL | — | — |
| `convolutional_neural_network` | Convolutional neural network | — | `mesh:D000077321`, `wd:Q17084460` |
| `regularization` | Regularization | — | — |
| `image_noise` | Image noise | — | — |
| `lesion_contrast` | Lesion contrast | — | — |
| `image_quality` | Image quality | — | `wd:Q3813865` |
| `quantitative_accuracy` | Quantitative accuracy | — | — |
| `diagnostic_confidence` | Diagnostic confidence | — | — |
| `administered_radiotracer_dose` | Administered radiotracer dose | — | — |
| `image_acquisition_time` | Image acquisition time | — | — |
| `commercial_pet_system` | Commercial PET system | — | — |
| `artificial_intelligence` | Artificial intelligence | — | `mesh:D001185`, `wd:Q11660` |
| `pet_reconstruction_algorithm` | PET reconstruction algorithm | — | `mesh:D000465` |

## Module Files

| File | Role |
| --- | --- |
| [`pet-image-reconstruction-bpl-deep-learning-9c799ebc54.knowledgemodule.ypipe`](./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`pet-image-reconstruction-bpl-deep-learning-9c799ebc54.rules.ypipe`](./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.rules.ypipe) | Prioritized symbolic rules with verbatim source quotes (`kind: KnowledgeModuleRules`) |
| [`pet-image-reconstruction-bpl-deep-learning-9c799ebc54.triples.ypipe`](./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.triples.ypipe) | RDF4J-validated SKOS/Schema.org ontology entities & `CoreRelation` mappings (`kind: KnowledgeModuleTriples`) |
| [`structureddetails.md`](./structureddetails.md) | Structured human-readable index table of identifiers (PMID/DOI), domains, keywords, thresholds, diagnoses & direct `.rules.ypipe` links |
| [`pet-image-reconstruction-bpl-deep-learning-9c799ebc54.provenance.ypipe`](./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.provenance.ypipe) | Machine-readable licensing, citation & multi-source acquisition provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim SPDX / custom license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Acquisition Sources

- **Required Source Attribution:** Kenta Miwa, Tensho Yamao, Fumio Hashimoto et al.. Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning. Annals of Nuclear Medicine (2025). DOI: 10.1007/s12149-025-02088-7. License: CC-BY-4.0
- **Source Institutions:** [Fukushima Medical University](https://ror.org/012eh0r35) (Fukushima, Japan) · [University of Florida](https://ror.org/02y3ad647) (Gainesville, Florida, United States) · [Tokai National Higher Education and Research System](https://ror.org/04d139241) (Nagoya, Aichi, Japan) · [Nagoya University](https://ror.org/04chrp450) (Nagoya, Aichi, Japan) · [University of Tsukuba Hospital](https://ror.org/028fz3b89) (Tsukuba, Ibaraki, Japan) · [Chiba University Hospital](https://ror.org/0126xah18) (Chiba, Japan) · [Fukushima Medical University Hospital](https://ror.org/048fx3n07) (Fukushima, Japan) · [Tokai University Hospital](https://ror.org/01gvmn480) (Isehara, Kanagawa, Japan) · [Tokai University Hachioji Hospital](https://ror.org/00gr1q288) (Tokyo, Japan) · [Hokkaido University](https://ror.org/02e16g702) (Sapporo, Hokkaido, Japan)
- **Study Location:** Fukushima, Japan
- **Origin Study Language:** `en`
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.provenance.ypipe`](./pet-image-reconstruction-bpl-deep-learning-9c799ebc54.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the original source(s). No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by the original authors, medical societies, standards bodies, or publishers is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Automated neuro-symbolic clinical symbolization provided "AS IS" without warranty of any kind; may contain extraction, formula, or threshold errors. Never use for patient diagnosis or treatment without independent verification against the primary clinical guideline by a qualified, licensed clinician.
- **Governance & Review Status:** `auto_reviewed`
- **Automated Extraction Provenance:** YPipe KnowledgeModule Extractor `v2.0.0` — model `qwen4-35b-a3b` (provider: `alibaba-cloud`)

### Acquisition Sources

- **NCBI PubMed E-utilities** (`bibliographic_metadata_and_abstract`): https://pubmed.ncbi.nlm.nih.gov/40681770/
- **NCBI PubMed Central (JATS XML)** (`full_text_jats`): https://pmc.ncbi.nlm.nih.gov/articles/PMC12378526/
- **OpenAlex Works API** (`citation_and_license_enrichment`): https://openalex.org/W4412520738
- **Open-Access Repository PDF** (`full_text_pdf`): https://link.springer.com/content/pdf/10.1007/s12149-025-02088-7.pdf

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `knowledge graph reasoning` · `Innovations in clinical PET image reconstruction: advances in Bayesian penalized likelihood algorithm and deep learning` · `medical/radiology and imaging/nuclear medicine` · `research article` · `PMID 40681770` · `10.1007/s12149-025-02088-7` · `Bayesian penalized likelihood reconstruction` · `Q.Clear BSREM` · `HYPER Iterative TVREM` · `relative difference penalty` · `penalization beta optimization` · `deep learning PET reconstruction` · `HYPER DPR hybrid reconstruction` · `Precision DL non-TOF` · `standardized uptake value` · `point spread function correction` · `time of flight` · `lesion detectability` · `dose and acquisition time reduction` · `Gibbs artifact` · `reconstruction method` · `penalization beta` · `gamma factor` · `hyper iterative beta` · `psf correction enabled` · `tof reconstruction enabled` · `protocol readiness verdict` · `reconstruction classification verdict` · `quantitative accuracy verdict` · `algorithm recommendation`
