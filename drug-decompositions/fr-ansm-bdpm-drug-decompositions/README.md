<!-- KnowledgeModuleID: 8f43f195-daf1-57fa-9b3a-1a2a85d2deff | SPDX-License-Identifier: CC-BY-4.0 | Upstream License: Etalab-2.0 -->

# France ANSM BDPM Multi-Ingredient Drug & Brand Decompositions (`fr-ansm-bdpm-drug-decompositions`)

French multi-ingredient prescription and OTC medicinal product decompositions compiled directly from official ANSM BDPM quantitative active-substance compositions (Etalab-2.0) and Wikidata drug identifiers (CC0-1.0).

> [!CAUTION]
> **USE AT YOUR OWN RISK — NOT MEDICAL ADVICE:** Provided **"AS IS" WITHOUT WARRANTY**. Regional brand presentations and strengths vary across package sizes and dosage forms. Always verify against official national product labeling with a licensed pharmacist or physician.

- **KnowledgeModuleID:** `8f43f195-daf1-57fa-9b3a-1a2a85d2deff` · **Version:** `1.0.0` · **Jurisdiction:** `FR`
- **Source Version:** `2026-12-23-ANSM-BDPM-Etalab2` · **Upstream License:** `Etalab-2.0` · **Module License:** `CC-BY-4.0`
- **Total Decompositions:** `260` (FR market formulations)

## Importing via `spec.imports`

Import this decomposition module into any clinical pharmacology, DDI, or drug-allergy KnowledgeModule:

```yaml
spec:
  imports:
    - alias: "decomp_fr"
      uri: "https://raw.githubusercontent.com/neurosymbolic-ai/open-medical-reasoning/main/drug-decompositions/fr-ansm-bdpm-drug-decompositions/fr-ansm-bdpm-drug-decompositions.knowledgemodule.ypipe"
      version: "^1.0.0"
```

## Representative FR Multi-Ingredient Formulations

| Product / Combination | Canonical Root ID | Base Unit | Constituent Active Ingredients (WHO ATC) |
| --- | --- | --- | --- |
| **Augmentin 1 g / 125 mg Sachet-Dose Adulte (FR ANSM BDPM)** | `atc:j01cr02` | `1 sachet` (`1 sachet`) | `1000 mg` Amoxicillin (`atc:j01ca04`) + `125 mg` Clavulanic acid (`atc:j01cg`) |
| **Tazocilline 4 g / 0.5 g Flacon (FR ANSM BDPM)** | `atc:j01cr05` | `1 vial` (`1 vial`) | `4000 mg` Piperacillin (`atc:j01ca12`) + `500 mg` Tazobactam (`atc:j01cg02`) |
| **Unacim 2 g / 1 g Injectable — Ampicilline / Sulbactam (FR ANSM BDPM)** | `atc:j01cr01` | `1 vial` (`1 vial`) | `2000 mg` Ampicillin (`atc:j01ca01`) + `1000 mg` Sulbactam (`atc:j01cg01`) |
| **Bactrim Forte 800 mg / 160 mg Comprimé (FR ANSM BDPM)** | `atc:j01ee01` | `1 tablet` (`1 tablet`) | `800 mg` Sulfamethoxazole (`atc:j01ec01`) + `160 mg` Trimethoprim (`atc:j01ea01`) |
| **Birodogyl Comprimé — Spiramycine / Métronidazole (FR ANSM BDPM)** | `brand:birodogyl` | `1 tablet` (`1 tablet`) | `500 mg` Spiramycin (`atc:j01fa02`) + `250 mg` Metronidazole (`atc:p01ab01`) |
| **Fervex État Grippal Adulte Sachet (FR ANSM BDPM)** | `brand:fervex_adulte` | `1 sachet` (`1 sachet`) | `500 mg` Paracetamol (`atc:n02be01`) + `200 mg` Ascorbic acid (`atc:a11ga01`) + `25 mg` Pheniramine (`atc:r06ab05`) |
| **Dolirhume Paracétamol et Pseudoéphédrine 500 mg / 30 mg (FR ANSM BDPM)** | `brand:dolirhume` | `1 tablet` (`1 tablet`) | `500 mg` Paracetamol (`atc:n02be01`) + `30 mg` Pseudoephedrine (`atc:r01ba02`) |
| **Ixprim 37.5 mg / 325 mg Comprimé — Tramadol / Paracétamol (FR ANSM BDPM)** | `brand:ixprim` | `1 tablet` (`1 tablet`) | `37.5 mg` Tramadol (`atc:n02ax02`) + `325 mg` Paracetamol (`atc:n02be01`) |
| **Lamaline Gélule — Paracétamol / Opium / Caféine (FR ANSM BDPM)** | `brand:lamaline` | `1 capsule` (`1 capsule`) | `300 mg` Paracetamol (`atc:n02be01`) + `10 mg` Opium (`atc:n02aa02`) + `30 mg` Caffeine (`atc:n06bc01`) |
| **Klipal Codéine 600 mg / 50 mg Comprimé (FR ANSM BDPM)** | `brand:klipal_codeine` | `1 tablet` (`1 tablet`) | `600 mg` Paracetamol (`atc:n02be01`) + `50 mg` Codeine (`atc:r05da04`) |

## Module Facets

- [`fr-ansm-bdpm-drug-decompositions.knowledgemodule.ypipe`](./fr-ansm-bdpm-drug-decompositions.knowledgemodule.ypipe) — Deployable v2 KnowledgeModule manifest
- [`fr-ansm-bdpm-drug-decompositions.decompositions.ypipe`](./fr-ansm-bdpm-drug-decompositions.decompositions.ypipe) — `260` deterministic ingredient decompositions
- [`fr-ansm-bdpm-drug-decompositions.canonicalmappings.ypipe`](./fr-ansm-bdpm-drug-decompositions.canonicalmappings.ypipe) — `260` canonical brand & combination mappings
- [`fr-ansm-bdpm-drug-decompositions.provenance.ypipe`](./fr-ansm-bdpm-drug-decompositions.provenance.ypipe) — Machine-readable provenance and licensing ledger
