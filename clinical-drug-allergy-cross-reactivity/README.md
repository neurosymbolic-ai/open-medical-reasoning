<!-- KnowledgeModuleID: 6da6aa4c-2067-5e81-903d-8357853f3551 | SPDX-License-Identifier: CC-BY-4.0 -->

# Clinical Drug Allergy & Beta-Lactam Cross-Reactivity Safety Engine (`clinical-drug-allergy-cross-reactivity`)

Standalone neuro-symbolic **Drug Allergy & Structural Cross-Reactivity** KnowledgeModule for **[YPipe](https://ypipe.com)**. Evaluates documented `has_allergy` histories against proposed `new_prescription` orders across **Wikidata (`CC0-1.0`) drug/ATC entities**, **J01C 6-APA penam-ring intra-class penicillin blocking**, **8 EMBL-EBI ChEBI (`CC-BY-4.0`) beta-lactam R1 acyl side-chain clusters** (AAAAI/ACAAI 2022, EAACI, Dutch SWAB), and **antimicrobial sulfonamide cross-reactivity**, while dynamically importing multi-country combination product decompositions (`US openFDA CC0-1.0`, `FR ANSM BDPM Etalab-2.0`, `DE factual stoichiometry`) via `spec.imports`.

> [!CAUTION]
> **USE AT YOUR OWN RISK — NOT MEDICAL ADVICE:** Provided **"AS IS" WITHOUT WARRANTY**. Severe delayed T-cell / SCAR reactions (SJS/TEN, DRESS, AGEP) require specialist allergist management beyond structural side-chain rules. Always verify with a licensed pharmacist or physician.

## Core Allergy Safety Guarantees

1. **Combination Ingredient Unpacking (`spec.imports`):** Automatically imports `drug-decompositions/{us,fr,de}` so multi-ingredient brands like **Augmentin / Augmentan** (`J01CR02` → `Amoxicillin J01CA04` + `Clavulanic acid`), **Zosyn / Tazobac / Tazocilline** (`J01CR05` → `Piperacillin J01CA12` + `Tazobactam J01CG02`), **Unasyn / Unacid** (`J01CR01`), and **Bactrim / Cotrim** (`J01EE01`) unpack into constituent WHO ATC substances.
2. **Shared 6-APA Penam Core Rule (`J01C × J01C`):** Any penicillin/amoxicillin (`J01C`) allergy deterministically blocks **all `J01C` penicillins and `J01CR` combinations** — closing gaps on **Augmentin (`J01CR02`)**, **Flucloxacillin (`J01CF05`)**, and **Piperacillin-tazobactam (`J01CR05`)**.
3. **Selective R1 Chemical Side-Chain Matrix (`J01C ↔ J01D`):** Blocks shared-R1 aminocephalosporins (`Cefalexin`, `Cefadroxil`, `Cefaclor`, `Cefprozil`) on aminopenicillin allergy and flags the **`Ceftazidime (J01DD02) ↔ Aztreonam (J01DF01)`** shared-R1 exception, while clearing distinct-R1 cephalosporins (`Cefazolin`, `Cefepime`, `Ceftriaxone`).
4. **Explicit `allergy_verdict` Without Cross-Module Collisions:** Always derives `allergy_verdict = blocked_unsafe` (Tier 25) or `allergy_verdict = verified_safe` (Tier 20 `none: [allergy_alert]`), executing cleanly alongside `clinical-drug-interaction-safety` (`prescription_verdict`).
