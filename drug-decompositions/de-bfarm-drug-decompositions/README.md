<!-- KnowledgeModuleID: 1e72357a-35e7-56dd-8144-3a1e201666bf | SPDX-License-Identifier: CC-BY-4.0 | Upstream License: CC0-1.0 -->

# Germany Market Multi-Ingredient Drug & OTC Factual Decompositions (`de-bfarm-drug-decompositions`)

German multi-ingredient prescription and OTC drug formulation decompositions recording pure factual active-ingredient stoichiometry (distinguishing regional strengths such as Thomapyrin CLASSIC 200 mg vs. INTENSIV 250 mg) linked to Wikidata (CC0-1.0) identifiers.

> [!CAUTION]
> **USE AT YOUR OWN RISK — NOT MEDICAL ADVICE:** Provided **"AS IS" WITHOUT WARRANTY**. Regional brand presentations and strengths vary across package sizes and dosage forms. Always verify against official national product labeling with a licensed pharmacist or physician.

- **KnowledgeModuleID:** `1e72357a-35e7-56dd-8144-3a1e201666bf` · **Version:** `1.0.0` · **Jurisdiction:** `DE`
- **Source Version:** `2026-12-23-DE-Factual-Stoichiometry-Wikidata-CC0` · **Upstream License:** `CC0-1.0` · **Module License:** `CC-BY-4.0`
- **Total Decompositions:** `13` (DE market formulations)

## Importing via `spec.imports`

Import this decomposition module into any clinical pharmacology, DDI, or drug-allergy KnowledgeModule:

```yaml
spec:
  imports:
    - alias: "decomp_de"
      uri: "https://raw.githubusercontent.com/neurosymbolic-ai/open-medical-reasoning/main/drug-decompositions/de-bfarm-drug-decompositions/de-bfarm-drug-decompositions.knowledgemodule.ypipe"
      version: "^1.0.0"
```

## Representative DE Multi-Ingredient Formulations

| Product / Combination | Canonical Root ID | Base Unit | Constituent Active Ingredients (WHO ATC) |
| --- | --- | --- | --- |
| **Augmentan 875 mg / 125 mg Filmtabletten (DE Market Composition)** | `atc:j01cr02` | `1 tablet` (`1 tablet`) | `875 mg` Amoxicillin (`atc:j01ca04`) + `125 mg` Clavulanic acid (`atc:j01cg`) |
| **Tazobac 4 g / 0.5 g — Piperacillin / Tazobactam (DE Market Composition)** | `atc:j01cr05` | `1 vial` (`1 vial`) | `4000 mg` Piperacillin (`atc:j01ca12`) + `500 mg` Tazobactam (`atc:j01cg02`) |
| **Unacid 3 g — Ampicillin / Sulbactam (DE Market Composition)** | `atc:j01cr01` | `1 vial` (`1 vial`) | `2000 mg` Ampicillin (`atc:j01ca01`) + `1000 mg` Sulbactam (`atc:j01cg01`) |
| **Unacid PD oral 375 mg — Sultamicillin (Ampicillin + Sulbactam Mutual Prodrug)** | `atc:j01cr04` | `1 tablet` (`1 tablet`) | `220 mg` Ampicillin (`atc:j01ca01`) + `147 mg` Sulbactam (`atc:j01cg01`) |
| **Cotrim forte 800 mg / 160 mg Tabletten (DE Market Composition)** | `atc:j01ee01` | `1 tablet` (`1 tablet`) | `800 mg` Sulfamethoxazole (`atc:j01ec01`) + `160 mg` Trimethoprim (`atc:j01ea01`) |
| **Thomapyrin CLASSIC Schmerztabletten (DE Market Composition)** | `brand:thomapyrin_classic` | `1 tablet` (`1 tablet`) | `250 mg` Acetylsalicylic acid (`atc:n02ba01`) + `200 mg` Paracetamol (`atc:n02be01`) + `50 mg` Caffeine (`atc:n06bc01`) |
| **Thomapyrin INTENSIV Tabletten (DE Market Composition)** | `brand:thomapyrin_intensiv` | `1 tablet` (`1 tablet`) | `250 mg` Acetylsalicylic acid (`atc:n02ba01`) + `250 mg` Paracetamol (`atc:n02be01`) + `50 mg` Caffeine (`atc:n06bc01`) |
| **Wick MediNait Erkältungssirup für die Nacht (DE Market Composition)** | `brand:wick_medinait` | `1 ml` (`30 ml`) | `600 mg` Paracetamol (`atc:n02be01`) + `15 mg` Dextromethorphan (`atc:r05da09`) + `7.5 mg` Doxylamine (`atc:r06aa09`) + `8 mg` Ephedrine (`atc:r01ba02`) |
| **Grippostad C Hartkapseln (DE Market Composition)** | `brand:grippostad_c` | `1 capsule` (`1 capsule`) | `200 mg` Paracetamol (`atc:n02be01`) + `150 mg` Ascorbic acid (`atc:a11ga01`) + `25 mg` Caffeine (`atc:n06bc01`) + `2.5 mg` Chlorphenamine (`atc:r06ab04`) |
| **BoxaGrippal Erkältungstabletten 200 mg / 30 mg (DE Market Composition)** | `brand:boxagrippal` | `1 tablet` (`1 tablet`) | `200 mg` Ibuprofen (`atc:m01ae01`) + `30 mg` Pseudoephedrine (`atc:r01ba02`) |
| **Aspirin Complex Granulat 500 mg / 30 mg (DE Market Composition)** | `brand:aspirin_complex` | `1 sachet` (`1 sachet`) | `500 mg` Acetylsalicylic acid (`atc:n02ba01`) + `30 mg` Pseudoephedrine (`atc:r01ba02`) |
| **Gelonida / Talvosilen forte 500 mg / 30 mg Tabletten (DE Market Composition)** | `brand:gelonida` | `1 tablet` (`1 tablet`) | `500 mg` Paracetamol (`atc:n02be01`) + `30 mg` Codeine (`atc:r05da04`) |
| **Ramipril comp. 5 mg / 25 mg — Ramipril / HCT (DE Market Composition)** | `brand:ramipril_comp` | `1 tablet` (`1 tablet`) | `5 mg` Ramipril (`atc:c09aa05`) + `25 mg` Hydrochlorothiazide (`atc:c03aa03`) |

## Module Facets

- [`de-bfarm-drug-decompositions.knowledgemodule.ypipe`](./de-bfarm-drug-decompositions.knowledgemodule.ypipe) — Deployable v2 KnowledgeModule manifest
- [`de-bfarm-drug-decompositions.decompositions.ypipe`](./de-bfarm-drug-decompositions.decompositions.ypipe) — `13` deterministic ingredient decompositions
- [`de-bfarm-drug-decompositions.canonicalmappings.ypipe`](./de-bfarm-drug-decompositions.canonicalmappings.ypipe) — `13` canonical brand & combination mappings
- [`de-bfarm-drug-decompositions.provenance.ypipe`](./de-bfarm-drug-decompositions.provenance.ypipe) — Machine-readable provenance and licensing ledger
