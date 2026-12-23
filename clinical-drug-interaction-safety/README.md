<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 3f2a1d84-7c4e-4b9a-8e52-91c3a6d4b201 | SPDX-FileCopyrightText: YPipe KnowledgeModules Contributors (compiled from French ANSM Thesaurus Etalab-2.0, Wikidata P267/P769 CC0-1.0, openFDA CC0-1.0, and EMBL-EBI ChEBI CC-BY-4.0; see NOTICE) | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: French ANSM Thesaurus des interactions medicamenteuses (Etalab-2.0, retrieved 2026-12-23), Wikidata P267/P769 (CC0-1.0), openFDA SPL (CC0-1.0), and EMBL-EBI ChEBI (CC-BY-4.0) | License Details: Module: ./LICENSE, ./NOTICE, ./clinical-drug-interaction-safety.provenance.ypipe -->

# Clinical Drug-Drug Interaction & Contraindication Safety Engine — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Clinical Drug-Drug Interaction & Contraindication Safety Engine locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/clinical-drug-interaction-safety/clinical-drug-interaction-safety.knowledgemodule.ypipe) [![Clinical Drug-Drug Interaction & Contraindication Safety Engine — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/clinical-drug-interaction-safety/)

This repository directory contains the standalone, machine-verifiable **neuro-symbolic AI** pharmacology KnowledgeModule of the **Multi-Source Open Clinical Drug-Drug Interaction & Contraindication Safety Registry** (**French ANSM Thésaurus** `Etalab-2.0`, **Wikidata `P267`/`P769`** `CC0-1.0`, **U.S. FDA openFDA SPL** `CC0-1.0`, and **EMBL-EBI ChEBI** `CC-BY-4.0`), packaged as a pure declarative `.ypipe` KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models and non-generative span extractors with **`31,613` RDF ontology triples**, **`4,397` canonical drug/brand mappings**, **factual multi-ingredient OTC decompositions**, half-open renal/posology intervals, and **`51` deterministic symbolic rules** so medication safety checks execute 100% offline with zero dosage or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published pharmacological classifications and clinical interaction registries and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, ontology mapping, OTC formulation decomposition, and rule compilation may contain symbolization errors, regional formulation differences, omissions, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, prescribing clearance, pharmacist sign-off, legal counsel, or certified medical-device decision support. **Never** rely on this module for patient care, clinical prescribing, or dispensing decisions without independent verification against authoritative national formularies and review by a qualified, licensed physician or clinical pharmacist. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, ontology triples, decompositions, summaries, and documentation in this repository are **AI-generated** and compiler-synthesized from published medical studies and pharmacological registries. Always verify outputs against the authoritative primary sources.

**KnowledgeModuleID:** `3f2a1d84-7c4e-4b9a-8e52-91c3a6d4b201` · **Slug:** `clinical-drug-interaction-safety` · **Domain:** `clinical_pharmacology` · **Document Type:** `reference_dataset` · **Source:** [French ANSM Thésaurus (Etalab-2.0) & Wikidata (CC0-1.0)](https://ansm.sante.fr/documents/reference/thesaurus-des-interactions-medicamenteuses-1) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `approved` · **Updated:** `2026-12-23T00:00:00Z` (v2.0.0)

- **Classification Areas:** `pharmacology/drug-interactions` · `pharmacology/pharmacokinetics-renal-dosing` · `allergy-immunology/drug-hypersensitivity` · `toxicology/otc-posology-safety`
- **Keywords:** `ATC classification` · `drug-drug interactions` · `clinical pharmacology` · `medication safety` · `contraindication screening` · `duplicate NSAID therapy` · `paracetamol hepatotoxicity` · `OTC combination decomposition` · `renal eGFR dosing` · `CYP3A4 inhibition` · `beta-lactam cross-allergy` · `R1 side-chain moiety` · `ANSM Thesaurus` · `deterministic clinical decision support`

> Deterministic ANSM Thesaurus (Etalab-2.0) & Wikidata (CC0-1.0) drug-drug interaction, duplicate NSAID, OTC paracetamol hepatotoxicity, renal eGFR CYP3A4, and beta-lactam R1 cross-allergy engine.

This KnowledgeModule formalizes **4,397 Wikidata (`CC0-1.0`) drug and ATC entities** alongside **French ANSM Thésaurus (`Etalab-2.0`)**, **Wikidata `P769` (`CC0-1.0`)**, and **openFDA SPL (`CC0-1.0`)** contraindication matrices into `31,613` RDF triples, `4,397` canonical drug/brand synonym mappings, factual multi-ingredient OTC decompositions (`Thomapyrin Classic`, `Thomapyrin INTENSIV`, `Wick MediNait`), EMBL-EBI ChEBI (`CC-BY-4.0`) beta-lactam R1 chemical side-chain moieties, and `51` deterministic symbolic safety rules with verified non-colliding clinical alternatives.

## Run & Reproduce Locally

This neuro-symbolic AI pharmacology KnowledgeModule is indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/clinical-drug-interaction-safety/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Clinical Drug-Drug Interaction & Contraindication Safety Engine on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/clinical-drug-interaction-safety/)** to inspect the hosted module overview, neuro-symbolic reasoning trace, and reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Clinical Drug-Drug Interaction & Contraindication Safety Engine locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/clinical-drug-interaction-safety/clinical-drug-interaction-safety.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending confidential patient medication lists to external cloud APIs.

## Neuro-Symbolic AI Execution in YPipe

Autoregressive LLMs frequently overlook hidden active ingredients inside regional over-the-counter (OTC) brand combinations, confuse beta-lactam side-chain cross-reactivity with blanket cephalosporin bans, or fail to join multi-hop WHO ATC class hierarchies with patient `eGFR` thresholds. **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Offset-Locked Neural Perception (`YNST INT8 ONNX` + `800M–32B` Local Models):** Extracts `active_medication`, `new_prescription`, `has_allergy`, posology frequencies, `age`, and `egfr` spans from unstructured clinical notes without generative digit mutation.
2. **Deterministic Multi-Hop Symbolic Reasoning (`YPipe Manifold Engine`):** Resolves trade and generic drug names across `4,397` Wikidata (`CC0-1.0`) canonical entities, decomposes composite OTC products into constituent mg totals, computes transitive 5-level ATC closure across `31,613` triples, and evaluates `51` prioritized `CoreRule` constraints (`AXIOM` → `CONSTRAINT`/`INFERENCE` → `NORMATIVE` → `PROCEDURAL`) with exact `[module/ruleId]` provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Executes completely air-gapped on standard laptop CPUs, hospital workstations, or rural clinics inside **YAgent**, **SmartPipes**, or via local **MCP** (`http://127.0.0.1:12000/mcp`) with full **GDPR** and **EU AI Act Article 12** auditability.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - clinical-drug-interaction-safety/clinical-drug-interaction-safety.knowledgemodule.ypipe
```

Explore neuro-symbolic AI workflows, request an evaluation build, or book a live demo at **[ypipe.com](https://ypipe.com)**.

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `clinical-drug-interaction-safety.knowledgemodule.ypipe` loaded to test deterministic multi-hop ATC deduction, OTC decomposition, and verified clinical alternatives:

### 1. Nitrate + Sildenafil Shock Risk (`C01DA` × `G04BE`)

```text
A patient takes a nitroglycerin spray for angina pectoris. The physician prescribes sildenafil (Viagra) for erectile dysfunction. Evaluate prescription safety.
```

### 2. Duplicate NSAID Therapy Check (`M01A` Cyclooxygenase Overlap)

```text
A patient is already taking ibuprofen for joint pain. Another physician prescribes naproxen. Check for duplicate NSAID therapy.
```

### 3. Composite OTC Paracetamol Overdose (`1,600 + 600 + 1,500 = 3,700 mg/day`)

```text
A patient takes 2 tablets of Thomapyrin INTENSIV 4 times daily, 30 ml of Wick MediNait in the evening, and 3 tablets of regular paracetamol (500 mg). Is the cumulative daily dose safe?
```

### 4. Renal Impairment: `eGFR 27 mL/min` + Rivaroxaban + Clarithromycin (`B01AF` × `J01FA`)

```text
Patient, 78 years old, eGFR 27 ml/min. Current medication: Rivaroxaban 20 mg. The physician plans to prescribe Clarithromycin 500 mg. Is this combination safe?
```

### 5. Spironolactone + Cotrimoxazole Hyperkalemia Risk (`C03DA` × `J01EE01`)

```text
A 72-year-old heart failure patient takes spironolactone 25 mg daily. The physician prescribes cotrimoxazole for a urinary tract infection. Evaluate prescription safety.
```

## Diagnoses & Clinical Safety Classifications

| Safety Classification / Hazard | Role | Criteria & Mechanism Summary | Key Parameters | Verified WHO ATC Codes |
| --- | --- | --- | --- | --- |
| **Severe Multi-Source Drug-Drug Contraindication** (`severe_contraindication`) | `complication` | Co-administration of mutually contraindicated drug classes or substances across French ANSM Thesaurus (`Etalab-2.0`), Wikidata `P769` (`CC0-1.0`), or openFDA SPL (`CC0-1.0`) matrices (e.g., organic nitrates + PDE-5 inhibitors → `severe_hypotension_shock`; spironolactone + cotrimoxazole → `fatal_hyperkalemia`). | `active_medication`, `new_prescription` | `atc:C01DA`, `atc:G04BE`, `atc:C03DA`, `atc:J01EE01` |
| **Duplicate NSAID / Level-4 Therapeutic Class Overlap** (`duplicate_nsaid_ulceration_risk`) | `complication` | Concurrent active and newly prescribed medications sharing the same WHO ATC Level-4 subgroup or `M01A` NSAID class, causing redundant COX inhibition and GI ulceration/bleeding risk; recommends `paracetamol_n02be01`. | `active_medication`, `new_prescription` | `atc:M01A`, `atc:M01AE01`, `atc:M01AE02` |
| **Cumulative Multi-Ingredient OTC Paracetamol Hepatotoxicity** (`acute_paracetamol_hepatotoxicity_overdose_risk`) | `complication` | Aggregated daily paracetamol (`ATC N02BE01`) across single analgesics and decomposed OTC combinations (`Thomapyrin Classic`, `Thomapyrin INTENSIV`, `Wick MediNait`) exceeding `[3000, 4000)` mg warning or `[4000, 100000)` mg acute hepatotoxic thresholds. | `active_medication`, `cumulative_daily_dose_mg_paracetamol` | `atc:N02BE01` |
| **Renal-Impaired DOAC + CYP3A4/P-gp Inhibitor Accumulation** (`fatal_hemorrhage_renal_cyp3a4_accumulation`) | `complication` | Factor Xa inhibitor (`B01AF`, e.g., Rivaroxaban) combined with macrolide CYP3A4/P-gp inhibitor (`J01FA`, e.g., Clarithromycin) when `egfr` falls in `under_30` (`[0, 30)` mL/min); recommends `non_cyp3a4_antibiotic_amoxicillin_j01ca04`. | `active_medication`, `new_prescription`, `egfr` | `atc:B01AF01`, `atc:J01FA09` |
| **Beta-Lactam R1 Chemical Side-Chain Cross-Hypersensitivity** (`beta_lactam_sidechain_cross_allergy_risk`) | `complication` | Shared `r1_aminobenzyl_sidechain` moiety between penicillin/amoxicillin allergy and first-generation cephalosporin (`Cefalexin`, `Cefadroxil`), distinguishing safe methoxyimino cephalosporins (`Cefepime`, `Ceftriaxone`). | `has_allergy`, `new_prescription` | `atc:J01CA04`, `atc:J01DB01`, `atc:J01DE01` |

## Parameters, Ranges & Deterministic Outputs

### Input Parameters

| Parameter | Type & Unit | Half-Open Ranges (`[min, max)`) / Grounding | Description |
| --- | --- | --- | --- |
| `age` | number (years) | `pediatric`: `[0, 18)`, `adult`: `[18, 65)`, `geriatric_over_75`: `[75, 150)` | Patient age in years for age-stratified clinical pharmacotherapy screening. |
| `active_medication` | string (`multiValued`) | `schema:Drug` (`specializationOf: product`) | Current ongoing medication regimen, chronic therapy, or OTC intake (brand, generic, or WHO ATC code). |
| `new_prescription` | string (`multiValued`) | `schema:Drug` (`specializationOf: product`) | Newly prescribed or planned medication order evaluated for contraindications, class duplication, or cross-allergy. |
| `has_allergy` | string (`multiValued`) | `schema:Drug` (`specializationOf: product`) | Documented patient drug allergies or hypersensitivities (e.g., Penicillin, Amoxicillin, Cephalosporin, Aspirin). |
| `egfr` | number (ml/min) | `under_15`: `[0, 15)`, `under_30`: `[0, 30)`, `under_50`: `[0, 50)`, `under_60`: `[0, 60)` | Estimated glomerular filtration rate (`eGFR`) gating renal-elimination and dual renal/CYP3A4 accumulation rules. |
| `cumulative_daily_dose_mg_paracetamol` | number (mg) | `normal`: `[0, 3000)`, `exceeds_threshold`: `[3000, 4000)`, `toxic_overdose`: `[4000, 100000)` | Computed cumulative daily paracetamol dose in milligrams summed across single and decomposed multi-ingredient OTC products. |

### Derived Symbolic Outputs

| Output Predicate | Specialization | Description |
| --- | --- | --- |
| `in_active_atc_class` / `in_new_atc_class` / `in_allergy_atc_class` | `string` | Transitive WHO ATC hierarchy memberships (Levels 5 → 1) for active drugs, new orders, and allergies. |
| `has_allergy_moiety` | `finding` | Resolved allergenic beta-lactam R1 side-chain moiety (`r1_aminobenzyl_sidechain`, `r1_methoxyimino_sidechain`). |
| `renal_function` | `finding` | Symbolic renal function state derived from `egfr` half-open boundaries (`severe_renal_impairment_egfr_under_30`, etc.). |
| `prescription_alert` | `alert` | Triggered safety alert (`severe_contraindication`, `duplicate_nsaid_ulceration_risk`, `duplicate_therapy_risk`, `acute_paracetamol_hepatotoxicity_overdose_risk`, `beta_lactam_sidechain_cross_allergy_risk`). |
| `contraindication_pathology` | `finding` | Exact reified pathophysiological mechanism (`severe_hypotension_shock`, `fatal_hyperkalemia`, `fatal_hemorrhage_renal_cyp3a4_accumulation`, etc.). |
| `prescription_verdict` | `verdict` | Deterministic prescribing gate (`blocked_unsafe` veto on any active alert or toxic posology). |
| `clinical_alternative` | `recommendation` | Non-colliding therapeutic alternative (`paracetamol_n02be01`, `non_systemic_ed_therapy`, `non_cyp3a4_antibiotic_amoxicillin_j01ca04`). |

## Multi-Ingredient OTC & Chemical Moiety Decompositions

| Composite Product / Drug | Canonical ID | Decomposed Active Constituents / Structural Moieties | Clinical Purpose |
| --- | --- | --- | --- |
| **Thomapyrin Classic** | `brand:thomapyrin_classic` | `250 mg` Acetylsalicylic acid (`N02BA01`) + `200 mg` Paracetamol (`N02BE01`) + `50 mg` Caffeine (`N06BC01`) | Disambiguates Classic (`200 mg` APAP) from INTENSIV (`250 mg` APAP) during daily hepatotoxicity summation |
| **Thomapyrin INTENSIV** | `brand:thomapyrin_intensiv` | `250 mg` Acetylsalicylic acid (`N02BA01`) + `250 mg` Paracetamol (`N02BE01`) + `50 mg` Caffeine (`N06BC01`) | Detects `8 tablets/day = 2,000 mg` or `6 tablets/day = 1,500 mg` hidden paracetamol contribution |
| **Wick MediNait Cold Syrup** | `brand:wick_medinait` | `600 mg` Paracetamol (`N02BE01`) + `15 mg` Dextromethorphan (`R05DA09`) + `7.5 mg` Doxylamine (`R06AA09`) + `8 mg` Ephedrine (`R01BA52`) per `30 mL` | Captures evening cold-syrup paracetamol stacking plus sympathomimetic/sedative components |
| **Amoxicillin / Ampicillin** | `atc:j01ca04` / `atc:j01ca01` | `yp:r1_aminobenzyl_sidechain` | Maps aminopenicillin allergy to shared R1 aminobenzyl epitope |
| **Cefalexin / Cefadroxil** | `atc:j01db01` / `atc:j01db05` | `yp:r1_aminobenzyl_sidechain` | Flags R1 side-chain cross-allergy with penicillin/amoxicillin (`blocked_unsafe`) |
| **Cefepime / Ceftriaxone** | `atc:j01de01` / `atc:j01dd04` | `yp:r1_methoxyimino_sidechain` | Distinguishes non-cross-reactive methoxyimino R1 side-chain cephalosporins |

## Representative Symbolic Rules & Registry Provenance (51 Rules)

- **`active_med_transitive_atc_ancestor` & `new_rx_transitive_atc_ancestor`** (`AXIOM`, priority `45`) → `in_active_atc_class` / `in_new_atc_class`
  - _Section:_ WHO ATC Classification (Levels 5 → 1)
  > "ATC class membership propagates transitively from Level 5 substance codes to Level 1 anatomical groups across all 4,397 Wikidata (CC0-1.0) drug/class nodes."
- **`alert_severe_class_contraindication_active_new`** (`CONSTRAINT`, priority `35`) → `prescription_alert = severe_contraindication`
  - _Section:_ Multi-Source Open Clinical DDI Class Matrix (`794` undirected Level-4 class pairs)
  > "Co-administration of mutually contraindicated drug classes across French ANSM Thesaurus (Etalab-2.0), Wikidata P769 (CC0-1.0), or openFDA SPL (CC0-1.0) triggers severe_contraindication."
- **`derive_pair_pathology_forward` & `derive_pair_pathology_reverse`** (`INFERENCE`, priority `35`) → `contraindication_pathology = ?RiskType`
  - _Section:_ Clinical Risk Pathology Registry (`1,607` reified pathology pairs)
  > "Symmetrically maps contraindicated WHO ATC class pairs (`yp:ddi_<classA>_<classB>`) to their exact pathophysiological mechanism token (e.g., `severe_hypotension_shock`, `fatal_hyperkalemia`)."
- **`alert_duplicate_nsaid_level3` & `alert_duplicate_therapy_level4_by_substance`** (`CONSTRAINT`, priority `35`) → `prescription_alert = duplicate_nsaid_ulceration_risk` / `duplicate_therapy_risk`
  - _Section:_ Duplicate Therapy Redundancy Check (`ATC M01A` & Level-4 subgroups)
  > "Combining two non-steroidal anti-inflammatory drugs (ATC M01A) or two substances sharing a WHO ATC Level-4 subgroup triggers duplicate therapy alerts."
- **`alert_paracetamol_hepatotoxicity_overdose`** (`CONSTRAINT`, priority `35`) → `prescription_alert = acute_paracetamol_hepatotoxicity_overdose_risk`
  - _Section:_ OTC Posology Hepatotoxicity Limits
  > "Exceeding the cumulative daily paracetamol threshold (>= 3,000 mg warning / >= 4,000 mg toxic overdose) across decomposed products triggers acute_paracetamol_hepatotoxicity_overdose_risk."
- **`alert_beta_lactam_cross_allergy_by_drug` & `alert_beta_lactam_cross_allergy_by_atc`** (`CONSTRAINT`, priority `35`) → `prescription_alert = beta_lactam_sidechain_cross_allergy_risk`
  - _Section:_ Beta-Lactam Side-Chain Cross-Reactivity
  > "Prescribing a beta-lactam sharing an allergenic R1 chemical side-chain (`yp:has_moiety`) with a documented patient allergy triggers beta_lactam_sidechain_cross_allergy_risk."
- **`alert_renal_doac_macrolide_forward`** (`CONSTRAINT`, priority `35`) → `prescription_alert = severe_contraindication` & `contraindication_pathology = fatal_hemorrhage_renal_cyp3a4_accumulation`
  - _Section:_ Renal Clearance & CYP3A4 Kinetics
  > "Factor Xa inhibitors (B01AF) combined with macrolides (J01FA) in severe renal impairment (eGFR < 30 mL/min) cause lethal hemorrhage; recommends `non_cyp3a4_antibiotic_amoxicillin_j01ca04`."
- **`verdict_blocked_unsafe_from_alert` & `blocked_prescription_pharmacist_escalation`** (`NORMATIVE` priority `25` / `PROCEDURAL` priority `10`) → `prescription_verdict = blocked_unsafe`
  - _Section:_ Clinical Pharmacist Safety Protocol
  > "Any triggered prescription_alert enforces a `blocked_unsafe` veto verdict and initiates a 3-step hold, pathophysiological documentation, and non-colliding alternative workflow."

## Ontology, Taxonomies & Quantitative Graph Metrics

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical:pharmacology`** (parent: `medical`) · `schema:Drug` — Pharmaceutical substances, medicinal drugs, WHO ATC classification codes (Levels 1–5), active pharmaceutical ingredients, dosages, units of administration, and multi-ingredient OTC formulations.
- **`medical:pathology`** (parent: `medical`) · `schema:MedicalCondition` — Clinical pathologies, adverse drug reaction mechanisms, renal impairment states, electrolyte crises, hemorrhage cascades, and hypersensitivity syndromes.

### Quantitative Graph Breakdown (`31,613` Triples · `4,397` Canonical Entities)

| Knowledge Graph Layer | Count | Representation |
| --- | --- | --- |
| **Wikidata Drug & ATC Graph (Levels 1–5)** | `4,397` open `CC0-1.0` nodes | `yp:parent_class`, `yp:has_atc`, `yp:class_name` |
| **Canonical Drug & Brand Mappings** | `4,397` entities | Generic INN, USAN, and EN/DE/FR trade synonyms (`Xarelto`, `Klacid`, `Viagra`, `Thomapyrin Classic/INTENSIV`, `Wick MediNait`, `Cotrimoxazole`) |
| **Undirected Severe Level-4 Class Contraindications** | `794` pairs | `yp:severe_interaction_with` |
| **Undirected Severe Level-5 Substance Contraindications** | `10,613` pairs | `yp:severe_substance_interaction` |
| **Reified Pathophysiological Mechanism Nodes** | `1,607` pairs | `yp:ddi_<classA>_<classB>` → `yp:risk_pathology` |
| **OTC & Beta-Lactam Structural Decompositions** | `6` composite rules | `.decompositions.ypipe` quantitative mg stoichiometry + `yp:has_moiety` R1 side-chains |

## Module Files (100% Pure Declarative `.ypipe` v2 Facets)

| File | Role |
| --- | --- |
| [`clinical-drug-interaction-safety.knowledgemodule.ypipe`](./clinical-drug-interaction-safety.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`clinical-drug-interaction-safety.rules.ypipe`](./clinical-drug-interaction-safety.rules.ypipe) | `51` prioritized symbolic rules across 5 deduction tiers (`kind: KnowledgeModuleRules`) |
| [`clinical-drug-interaction-safety.triples.ypipe`](./clinical-drug-interaction-safety.triples.ypipe) | `31,613` open-license ANSM Thesaurus & Wikidata DDI ontology triples (`kind: KnowledgeModuleTriples`) |
| [`clinical-drug-interaction-safety.canonicalmappings.ypipe`](./clinical-drug-interaction-safety.canonicalmappings.ypipe) | `4,397` multilingual drug, brand, and ATC canonical entity mappings (`kind: KnowledgeModuleCanonicalMappings`) |
| [`clinical-drug-interaction-safety.decompositions.ypipe`](./clinical-drug-interaction-safety.decompositions.ypipe) | Multi-ingredient OTC mg decompositions & beta-lactam R1 moieties (`kind: KnowledgeModuleDecompositions`) |
| [`clinical-drug-interaction-safety.extraction.ypipe`](./clinical-drug-interaction-safety.extraction.ypipe) | Model-agnostic clinical perception slot & relation template (`kind: KnowledgeModuleExtraction`) |
| [`structureddetails.md`](./structureddetails.md) | Structured index table of identifiers, areas, keywords, half-open thresholds, OTC decompositions & rules |
| [`clinical-drug-interaction-safety.provenance.ypipe`](./clinical-drug-interaction-safety.provenance.ypipe) | Machine-readable licensing, citation & multi-registry provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim `CC-BY-4.0` license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required multi-registry source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Upstream Registries

- **Required Source Attribution:** French ANSM *Thésaurus des interactions médicamenteuses* (Edition 15 September 2023, `Etalab-2.0`, retrieved 2026-12-23), Wikidata Drug/ATC & Significant Drug Interaction Graph (`wdt:P267` & `wdt:P769`, `CC0-1.0`, retrieved 2026-12-23), U.S. FDA openFDA SPL Contraindications (`CC0-1.0`), and EMBL-EBI ChEBI (`CC-BY-4.0`).
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./clinical-drug-interaction-safety.provenance.ypipe`](./clinical-drug-interaction-safety.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the public open-data registries. No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by ANSM, Wikidata, FDA, or EMBL-EBI is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Clinical pharmacological decision support provided "AS IS" without warranty of any kind. Never use for patient prescribing or dispensing without independent verification by a licensed physician or pharmacist.

### Upstream Open-Data Sources

- **French ANSM Thésaurus des Interactions Médicamenteuses (`Etalab-2.0`):** https://ansm.sante.fr/documents/reference/thesaurus-des-interactions-medicamenteuses-1
- **Wikidata Drug & Significant Drug Interaction Graph (`CC0-1.0`):** https://www.wikidata.org/
- **U.S. FDA openFDA Structured Product Labeling (`CC0-1.0`):** https://open.fda.gov/license/
- **EMBL-EBI ChEBI Chemical Ontology (`CC-BY-4.0`):** https://www.ebi.ac.uk/chebi/

## Frequently Asked Questions

### How does this KnowledgeModule resolve brand names and drugs across all 5 WHO ATC hierarchy levels?

Each extracted active medication, new prescription, or allergy mention links via `4,397` Wikidata (`CC0-1.0`) canonical synonym entries to its Level-5 ATC substance code and propagates transitively through `31,613` RDF triples up to Level-4 chemical, Level-3 pharmacological, Level-2 therapeutic, and Level-1 anatomical classes before checking `794` class-pair and `10,613` substance-pair contraindications.

### How are multi-ingredient OTC cold and pain medications evaluated for hidden paracetamol hepatotoxicity?

Composite OTC products such as `Thomapyrin Classic` (`200 mg` paracetamol/tablet), `Thomapyrin INTENSIV` (`250 mg` paracetamol/tablet), and `Wick MediNait` (`600 mg` paracetamol per `30 mL` dose) are deterministically decomposed into constituent WHO ATC active ingredients and summed against the `[3,000, 4,000)` mg warning and `>= 4,000` mg/day acute hepatotoxicity gates.

### Why does the engine block Cefalexin in penicillin-allergic patients while distinguishing non-cross-reactive cephalosporins?

Rather than applying a blanket beta-lactam class ban that causes clinical alert fatigue, the ontology models R1 chemical side-chain moieties (`yp:has_moiety`): aminopenicillins (`Amoxicillin`, `Ampicillin`) and `Cefalexin`/`Cefadroxil` share the `r1_aminobenzyl_sidechain` moiety, whereas methoxyimino cephalosporins such as `Cefepime` and `Ceftriaxone` carry `r1_methoxyimino_sidechain`.

### How does renal eGFR interact with CYP3A4/P-gp drug-drug interaction rules?

Half-open `egfr` intervals (`[0, 15)`, `[0, 30)`, `[0, 50)`, `[0, 60)` mL/min) derive explicit renal impairment states that join with WHO ATC class memberships—such as blocking Factor Xa DOACs (`B01AF`, Rivaroxaban) co-prescribed with macrolide CYP3A4/P-gp inhibitors (`J01FA`, Clarithromycin) when `eGFR < 30 mL/min` and proposing non-CYP3A4 alternatives.

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `ATC classification` · `drug-drug interactions` · `clinical pharmacology` · `medication safety` · `contraindication screening` · `duplicate NSAID therapy` · `paracetamol hepatotoxicity` · `OTC combination decomposition` · `renal eGFR dosing` · `CYP3A4 inhibition` · `beta-lactam cross-allergy` · `R1 side-chain moiety` · `ANSM` · `Wikidata` · `openFDA` · `ChEBI`
