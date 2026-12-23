<!-- KnowledgeModuleID: d1a863e1-46c7-5aa7-89e5-5c8e65459aa0 | SPDX-License-Identifier: CC-BY-4.0 | Upstream License: CC0-1.0 -->

# US openFDA Multi-Ingredient Drug & Brand Decompositions (`us-openfda-drug-decompositions`)

United States multi-ingredient prescription and OTC drug formulation decompositions compiled from official openFDA NDC active-ingredient stoichiometry (CC0-1.0) and Wikidata drug identifiers (CC0-1.0).

> [!CAUTION]
> **USE AT YOUR OWN RISK — NOT MEDICAL ADVICE:** Provided **"AS IS" WITHOUT WARRANTY**. Regional brand presentations and strengths vary across package sizes and dosage forms. Always verify against official national product labeling with a licensed pharmacist or physician.

- **KnowledgeModuleID:** `d1a863e1-46c7-5aa7-89e5-5c8e65459aa0` · **Version:** `1.0.0` · **Jurisdiction:** `US`
- **Source Version:** `2026-12-23-openFDA-NDC-CC0` · **Upstream License:** `CC0-1.0` · **Module License:** `CC-BY-4.0`
- **Total Decompositions:** `156` (US market formulations)

## Importing via `spec.imports`

Import this decomposition module into any clinical pharmacology, DDI, or drug-allergy KnowledgeModule:

```yaml
spec:
  imports:
    - alias: "decomp_us"
      uri: "https://raw.githubusercontent.com/neurosymbolic-ai/open-medical-reasoning/main/drug-decompositions/us-openfda-drug-decompositions/us-openfda-drug-decompositions.knowledgemodule.ypipe"
      version: "^1.0.0"
```

## Representative US Multi-Ingredient Formulations

| Product / Combination | Canonical Root ID | Base Unit | Constituent Active Ingredients (WHO ATC) |
| --- | --- | --- | --- |
| **Augmentin 875 mg / 125 mg Tablet (US FDA NDC)** | `atc:j01cr02` | `1 tablet` (`1 tablet`) | `875 mg` Amoxicillin (`atc:j01ca04`) + `125 mg` Clavulanic acid (`atc:j01cg`) |
| **Zosyn 3.375 g Vial — Piperacillin / Tazobactam (US FDA NDC)** | `atc:j01cr05` | `1 vial` (`1 vial`) | `3000 mg` Piperacillin (`atc:j01ca12`) + `375 mg` Tazobactam (`atc:j01cg02`) |
| **Unasyn 3 g Vial — Ampicillin / Sulbactam (US FDA NDC)** | `atc:j01cr01` | `1 vial` (`1 vial`) | `2000 mg` Ampicillin (`atc:j01ca01`) + `1000 mg` Sulbactam (`atc:j01cg01`) |
| **Bactrim DS Tablet — Sulfamethoxazole / Trimethoprim (US FDA NDC)** | `atc:j01ee01` | `1 tablet` (`1 tablet`) | `800 mg` Sulfamethoxazole (`atc:j01ec01`) + `160 mg` Trimethoprim (`atc:j01ea01`) |
| **Excedrin Extra Strength Caplet (US FDA NDC)** | `brand:excedrin_extra_strength` | `1 tablet` (`1 tablet`) | `250 mg` Paracetamol (`atc:n02be01`) + `250 mg` Acetylsalicylic acid (`atc:n02ba01`) + `65 mg` Caffeine (`atc:n06bc01`) |
| **Vicks NyQuil Cold & Flu Liquid (US FDA NDC)** | `brand:nyquil_cold_flu` | `1 ml` (`30 ml`) | `650 mg` Paracetamol (`atc:n02be01`) + `20 mg` Dextromethorphan (`atc:r05da09`) + `12.5 mg` Doxylamine (`atc:r06aa09`) |
| **Vicks DayQuil Cold & Flu Liquid (US FDA NDC)** | `brand:dayquil_cold_flu` | `1 ml` (`30 ml`) | `650 mg` Paracetamol (`atc:n02be01`) + `20 mg` Dextromethorphan (`atc:r05da09`) + `10 mg` Phenylephrine (`atc:r01ba03`) |
| **Tylenol PM Extra Strength Caplet (US FDA NDC)** | `brand:tylenol_pm` | `1 tablet` (`1 tablet`) | `500 mg` Paracetamol (`atc:n02be01`) + `25 mg` Diphenhydramine (`atc:r06aa02`) |
| **Percocet 5 mg / 325 mg Tablet (US FDA NDC)** | `brand:percocet_5_325` | `1 tablet` (`1 tablet`) | `5 mg` Oxycodone (`atc:n02aa05`) + `325 mg` Paracetamol (`atc:n02be01`) |
| **Norco 5 mg / 325 mg Tablet (US FDA NDC)** | `brand:norco_5_325` | `1 tablet` (`1 tablet`) | `5 mg` Hydrocodone (`atc:n02aa08`) + `325 mg` Paracetamol (`atc:n02be01`) |
| **Paxlovid Co-Packaged Dose — Nirmatrelvir / Ritonavir (US FDA NDC)** | `brand:paxlovid` | `1 dose` (`1 dose`) | `300 mg` Nirmatrelvir (`atc:j05ae30`) + `100 mg` Ritonavir (`atc:j05ae03`) |
| **Janumet 50 mg / 1000 mg Tablet (US FDA NDC)** | `brand:janumet` | `1 tablet` (`1 tablet`) | `50 mg` Sitagliptin (`atc:a10bh01`) + `1000 mg` Metformin (`atc:a10ba02`) |

## Module Facets

- [`us-openfda-drug-decompositions.knowledgemodule.ypipe`](./us-openfda-drug-decompositions.knowledgemodule.ypipe) — Deployable v2 KnowledgeModule manifest
- [`us-openfda-drug-decompositions.decompositions.ypipe`](./us-openfda-drug-decompositions.decompositions.ypipe) — `156` deterministic ingredient decompositions
- [`us-openfda-drug-decompositions.canonicalmappings.ypipe`](./us-openfda-drug-decompositions.canonicalmappings.ypipe) — `156` canonical brand & combination mappings
- [`us-openfda-drug-decompositions.provenance.ypipe`](./us-openfda-drug-decompositions.provenance.ypipe) — Machine-readable provenance and licensing ledger
