<!-- Risk & Liability: Automated neuro-symbolic symbolization provided "AS IS" FOR USE AT YOUR OWN RISK without warranty; not medical, legal, financial, or professional advice. | KnowledgeModuleID: 103373e4-4a21-3ff2-9fd9-b9aa9cb48773 | SPDX-FileCopyrightText: 2025 Sebastián Tenorio, Luis Alfonso Valderrama, José Javier Arango-Álvarez et al.. Sistema de apoyo a las decisiones clínicas basado en el conocimiento para clasificar automáticamente la anemia de pacientes en hemodiálisis. Biomédica (2025). DOI: 10.7705/biomedica.7945. License: CC-BY-4.0 | SPDX-License-Identifier: CC-BY-4.0 | Source Attribution: Sebastián Tenorio, Luis Alfonso Valderrama, José Javier Arango-Álvarez et al.. Sistema de apoyo a las decisiones clínicas basado en el conocimiento para clasificar automáticamente la anemia de pacientes en hemodiálisis. Biomédica (2025). DOI: 10.7705/biomedica.7945. License: CC-BY-4.0 | License Details: Module: ./LICENSE, ./NOTICE, ./cdss-anemia-classification-hemodialysis-fd59a8a9f7.provenance.ypipe -->

# Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients — Neuro-Symbolic AI KnowledgeModule for YPipe

[![Run Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients locally in YPipe](https://img.shields.io/badge/Run_Locally_in_YPipe-Launch_YAgent-0F62FE?style=for-the-badge&logo=rocket&logoColor=white)](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/cdss-anemia-classification-hemodialysis-fd59a8a9f7/cdss-anemia-classification-hemodialysis-fd59a8a9f7.knowledgemodule.ypipe) [![Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients — Study Detail Page on ypipe.com](https://img.shields.io/badge/Study_Detail_Page-ypipe.com%2Freasoning-1F2937?style=for-the-badge&logo=bookstack&logoColor=white)](https://ypipe.com/reasoning/open-medical-reasoning/cdss-anemia-classification-hemodialysis-fd59a8a9f7/) [![Download YPipe Free for macOS, Windows, and Linux](https://img.shields.io/badge/Download_YPipe-macOS_%C2%B7_Win_%C2%B7_Linux-C7123A?style=for-the-badge&logo=download&logoColor=white)](https://ypipe.com/download)

This repository directory contains the machine-verifiable **neuro-symbolic AI** symbolization of **Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients** (_Biomédica_, 2025, PMID: [41410330](https://pubmed.ncbi.nlm.nih.gov/41410330/), DOI: [10.7705/biomedica.7945](https://doi.org/10.7705/biomedica.7945)), packaged as an executable KnowledgeModule for **[YPipe](https://ypipe.com)** — **The Sovereign AI Platform**. Built for the **neuro-symbolic YPipe Manifold Engine**, this module combines local and on-premise **800M–32B** language models with deterministic symbolic rules, half-open parameter ranges, algebraic formulas, and RDF/SKOS ontology triples so domain thresholds execute with zero arithmetic or threshold hallucination.

> [!CAUTION]
> **USE AT YOUR OWN RISK — AUTOMATED NEURO-SYMBOLIC SYMBOLIZATION & NO MEDICAL, LEGAL, FINANCIAL, OR PROFESSIONAL ADVICE**
>
> This KnowledgeModule is an automated and/or editor-assisted neuro-symbolic symbolization of published literature, guidelines, or technical specifications and is provided **"AS IS" AND "AS AVAILABLE" WITHOUT WARRANTY OF ANY KIND**, express or implied. Automated extraction, formula translation, ontology mapping, and rule compilation may contain symbolization errors, omissions, simplifications, or outdated thresholds.
>
> Nothing in this repository or KnowledgeModule constitutes medical advice, clinical diagnosis, treatment recommendation, legal counsel, financial or tax advice, or certified engineering sign-off. **Never** rely on this module for patient care, clinical decision-making, regulatory compliance, financial transactions, or safety-critical operations without independent verification against the authoritative primary source and review by a qualified, licensed professional. Use of this KnowledgeModule is **strictly at your own risk**.

> [!NOTE]
> **AI-Generated Content Notice:** All KnowledgeModules, symbolic rules, formulas, ontology triples, summaries, and documentation in this repository are **AI-generated** via automated symbolization of published medical studies and clinical guidelines. Always verify outputs against the authoritative primary publication.

**KnowledgeModuleID:** `103373e4-4a21-3ff2-9fd9-b9aa9cb48773` · **Slug:** `cdss-anemia-classification-hemodialysis-fd59a8a9f7` · **Domain:** `medical/renal/chronic_kidney_disease` · **Document Type:** `research_article` · **PMID:** [41410330](https://pubmed.ncbi.nlm.nih.gov/41410330/) · **DOI:** [10.7705/biomedica.7945](https://doi.org/10.7705/biomedica.7945) · **License:** `CC-BY-4.0` · **Status:** `active` · **Review:** `draft` · **Extracted:** `2026-12-24T17:44:03.175925689Z` (v2.0.0)

- **Domains:** `medical/renal/chronic_kidney_disease` · `medical/hematologic/anemia` · `medical/endocrine/hyperparathyroidism` · `medical/informatics/clinical_decision_support`
- **Domain Classifications:** **schemaOrg:** `https://schema.org/Renal`, `https://schema.org/Hematologic`, `https://schema.org/Endocrine` · **mesh:** `http://id.nlm.nih.gov/mesh/D006435`, `http://id.nlm.nih.gov/mesh/D020000`, `http://id.nlm.nih.gov/mesh/D000740`, `http://id.nlm.nih.gov/mesh/D051188`
- **Keywords:** `anemia classification` · `hemodialysis` · `iron deficiency` · `ferritin` · `transferrin saturation` · `secondary hyperparathyroidism` · `erythropoiesis-stimulating agents` · `clinical decision support system` · `rule-based algorithm` · `chronic kidney disease`

> Rule-based CDSS classifies anemia in hemodialysis patients: ferritin <200 ng/mL + TSAT <20% = absolute iron deficiency; ferritin 200-500 + TSAT <20% = functional deficiency; PTH >800 pg/mL flags severe hyperparathyroidism.

Retrospective observational study implementing a rule-based CDSS (AlinIQCDS with ripple-down rules engine) to automatically classify anemia in 883 prevalent hemodialysis patients using hemoglobin (<12 g/dL), ferritin (<200 ng/mL = absolute deficiency; 200–500 ng/mL with TSAT <20% = functional deficiency; 200–500 ng/mL with TSAT 20–30% = IV iron trial candidate), and PTH (>800 pg/mL = severe secondary hyperparathyroidism alert). The system integrates with laboratory information systems via HL7/LOINC standards and generates automated clinical recommendations stratifying patients into distinct pathophysiological subgroups.

## Run & Reproduce Locally

This neuro-symbolic AI study and its underlying knowledge module are indexed on the **[YPipe Reasoning Hub](https://ypipe.com/reasoning/open-medical-reasoning/cdss-anemia-classification-hemodialysis-fd59a8a9f7/)**.

- **Study Detail Page & Reasoning Trace:** Browse **[Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients on ypipe.com/reasoning](https://ypipe.com/reasoning/open-medical-reasoning/cdss-anemia-classification-hemodialysis-fd59a8a9f7/)** to inspect the hosted study overview, neuro-symbolic reasoning trace, and benchmark reproducibility notes.
- **Direct Launch & Local Execution:** **[Run Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients locally in YPipe / YAgent](https://ypipe.com/reasoning/?knowledgemodule=https://github.com/neurosymbolic-ai/open-medical-reasoning/blob/main/cdss-anemia-classification-hemodialysis-fd59a8a9f7/cdss-anemia-classification-hemodialysis-fd59a8a9f7.knowledgemodule.ypipe)** to pre-load and execute this module directly in the local YPipe desktop runtime (`llama.cpp` + deterministic symbolic verification) without sending data to external cloud APIs.
- **Download YPipe (Free Community Edition):** Install **[YPipe for macOS, Windows, or Linux](https://ypipe.com/download)** to evaluate inputs 100% locally.
- **Connect Claude, ChatGPT, Cursor & AI Agents (MCP):** Inspect `knowledgemodule: "cdss-anemia-classification-hemodialysis-fd59a8a9f7"` via **[YPipe MCP Server (`https://ypipe.com/mcp`)](https://ypipe.com/mcp/)** (`ypipe_inspect_module`), and upgrade your `"ypipe"` MCP URL in-place to `http://127.0.0.1:12000/mcp` once YPipe is running locally for full deterministic `ypipe_evaluate` execution.

### Verification Summary

- **Verification Gate:** **FAILED** (`30/30` simulation tests passed · `1746` ontology triples · `45` symbolic rules)

## Neuro-Symbolic AI Execution in YPipe

This study implemented a knowledge-based clinical decision support system using ripple-down rules to automatically classify anemia in 883 hemodialysis patients based on hemoglobin, ferritin, transferrin saturation, and PTH thresholds from SLANH, KDIGO, and NICE guidelines. The system identified functional iron deficiency (39.2%), severe hyperparathyroidism (26.7%), absolute iron deficiency (17.7%), and IV iron trial candidates (16.4%), with a high-risk subgroup showing both functional deficiency and elevated PTH suggesting ESA resistance.

Unlike prompt-only RAG pipelines that approximate numeric cutoffs and multi-condition exclusions with token probabilities, **[YPipe](https://ypipe.com)** (*The Sovereign AI Platform*) executes this KnowledgeModule neuro-symbolically:

1. **Neural Perception (`800M–32B` Local Models):** Extracts structured parameter values and canonical entity synonyms from unstructured notes, documents, or conversation turns.
2. **Deterministic Symbolic Reasoning (`YPipe Manifold Engine`):** Evaluates deterministic formulas, half-open `[min, max)` parameter ranges, RDF/SKOS class hierarchies (`.triples.ypipe`), and prioritized `CoreRule` logic (`.rules.ypipe`) with verbatim `[module/ruleId]` evidence provenance.
3. **100% Sovereign Local & On-Premise Deployment:** Runs locally or on-premise inside **YAgent** conversational agents and **SmartPipes** visual workflows with full **GDPR** and **EU AI Act** data sovereignty — zero sensitive data leaves your infrastructure.

Attach this module to a YPipe `YAgent` or `SmartPipes` workflow manifest:

```yaml
spec:
  knowledgeModules:
    - uri: "./cdss-anemia-classification-hemodialysis-fd59a8a9f7/cdss-anemia-classification-hemodialysis-fd59a8a9f7.knowledgemodule.ypipe"
      version: "latest"
```

Download **[YPipe Free (macOS, Windows, Linux)](https://ypipe.com/download)** or connect your AI assistant via the **[YPipe MCP Server](https://ypipe.com/mcp/)** (`https://ypipe.com/mcp` → local `http://127.0.0.1:12000/mcp`).

## Ready-to-Run Prompts in YPipe

Use these example prompts in **[YPipe](https://ypipe.com)** (`YAgent` or `SmartPipes`) with `cdss-anemia-classification-hemodialysis-fd59a8a9f7.knowledgemodule.ypipe` loaded to test deterministic rule firing and verbatim source citations:

### 1. Screen Anemia Eligibility

```text
A 57-year-old adult male patient on prevalent hemodialysis for 180 consecutive days presents with the following laboratory results from the WinsisLab LIS system in 2023: hemoglobin 10.2 g/dL, serum ferritin 118.7 ng/mL, transferrin saturation 11.3%, and parathyroid hormone not measured. The patient has chronic kidney disease stage 5 and is being evaluated through the AlinIQCDS clinical decision support system for automated anemia classification.
```

### 2. Screen Anemia Eligibility — Excluded Pediatric

```text
Evaluate patient with age years 14 years, hemoglobin 9.5 g/dL, serum ferritin 350 ng/mL, transferrin saturation 15 %, parathyroid hormone 1000 pg/mL.
```

### 3. Screen Anemia Eligibility — Excluded Not Anemic

```text
A 45-year-old adult female patient on prevalent hemodialysis for 200 days has routine laboratory results showing hemoglobin 13.5 g/dL, serum ferritin 300 ng/mL, and transferrin saturation 25%. Although she meets age and dialysis duration criteria, her hemoglobin level is above the anemia threshold of 12 g/dL.
```

### 4. Screen Anemia Eligibility — Unique Lab Record Required

```text
Evaluate patient with age years 47 years, hemoglobin 10.4 g/dL, serum ferritin 310 ng/mL, transferrin saturation 15 %, parathyroid hormone 1378 pg/mL, dialysis duration days 365 days.
```

## Diagnoses & Clinical Classifications

| Condition / Classification | Role | Criteria & Threshold Summary | Key Parameters | Verified Codes |
| --- | --- | --- | --- | --- |
| **Absolute Iron Deficiency Anemia** (`absolute_iron_deficiency`) | `subtype` | Ferritin <200 ng/mL AND transferrin saturation <20% in anemic hemodialysis patient (Hb <12 g/dL). | `serum_ferritin`, `transferrin_saturation`, `hemoglobin`, `age_years` | `mesh:D000740` |
| **Functional Iron Deficiency Anemia** (`functional_iron_deficiency`) | `subtype` | Ferritin 200–500 ng/mL AND transferrin saturation <20% in anemic hemodialysis patient (Hb <12 g/dL). | `serum_ferritin`, `transferrin_saturation`, `hemoglobin`, `age_years` | `mesh:D000740` |
| **Candidate for Intravenous Iron Therapeutic Trial** (`iv_iron_trial_candidate`) | `target_state` | Ferritin 200–500 ng/mL AND transferrin saturation 20–30% in anemic hemodialysis patient (Hb <12 g/dL). | `serum_ferritin`, `transferrin_saturation`, `hemoglobin`, `age_years` | — |
| **Suspected Severe Secondary Hyperparathyroidism** (`severe_secondary_hyperparathyroidism`) | `complication` | PTH >800 pg/mL in hemodialysis patient; associated with potential erythropoiesis-stimulating agent resistance. | `parathyroid_hormone` | `mesh:D006962` |
| **Anemia of Chronic Kidney Disease** (`anemia_of_chronic_kidney_disease`) | `primary` | Hemoglobin <12 g/dL in adult patient with chronic kidney disease undergoing hemodialysis. | `hemoglobin` | `mesh:D000740`, `wd:Q5445` |
| **Erythropoiesis-Stimulating Agent Resistance** (`esa_resistance`) | `complication` | Poor response to erythropoiesis-stimulating agents, potentially caused by severe secondary hyperparathyroidism, inflammation, or iron deficiency. | `parathyroid_hormone`, `hemoglobin`, `serum_ferritin`, `transferrin_saturation` | — |
| **Erythropoiesis-Stimulating Agent Resistance Risk** (`esa_resistance_risk`) | `complication` | Co-occurrence of functional iron deficiency (ferritin 200–500 ng/mL, TSAT <20%) with PTH >800 pg/mL; identifies high-risk subgroup potentially resistant to ESAs due to combined inflammation and secondary hyperparathyroidism. | `serum_ferritin`, `transferrin_saturation`, `parathyroid_hormone` | — |
| **Anemia of Chronic Kidney Disease** (`anemia_of_ckd`) | `primary` | Typically normocytic and normochromic; must be considered a diagnosis of exclusion as it may coexist with other hematological causes. Hemoglobin declines progressively with decreasing GFR per KDIGO 2024, especially in patients >65 years with GFR <15 mL/min/1.73 m². Iron deficiency (absolute or functional) is one of the principal modifiable causes. | `hemoglobin`, `age_years` | `mesh:D000740`, `wd:Q5445` |
| **Erythropoiesis-Stimulating Agent Hyporesponsiveness** (`esa_hyporesponsiveness`) | `complication` | KDIGO-defined poor initial or subsequent hemoglobin response to standard ESA dose; causes include iron deficiency, inflammation, infections, secondary hyperparathyroidism, and malnutrition. | `hemoglobin`, `parathyroid_hormone`, `serum_ferritin`, `transferrin_saturation` | — |
| **Combined Risk: Functional Iron Deficiency with Elevated PTH** (`esa_resistance_combined_risk`) | `complication` | Co-occurrence of functional iron deficiency classification AND PTH >800 pg/mL, suggesting potential erythropoiesis-stimulating agent resistance. | `serum_ferritin`, `transferrin_saturation`, `parathyroid_hormone` | — |

## Parameters, Ranges & Deterministic Formulas

| Parameter | Type & Unit | Ranges / Enum / Formula | Description |
| --- | --- | --- | --- |
| `age_years` | number (years) | `pediatric_excluded`: [0.0, 18.0), `adult_eligible`: [18.0, 150.0); Enum: `pediatric_excluded`, `adult_eligible` | Patient age at time of laboratory registration; adult inclusion requires ≥18 years. |
| `hemoglobin` | number (g/dL) | `anemic`: [0.0, 12.0), `non_anemic`: [12.0, 25.0); Enum: `anemic`, `non_anemic` | Hemoglobin concentration; anemia defined as <12 g/dL per inclusion criteria. |
| `serum_ferritin` | number (ng/mL) | `absolute_deficiency`: [0.0, 200.0), `intermediate_or_functional`: [200.0, 500.0), `high`: [500.0, 10000.0); Enum: `absolute_deficiency`, `intermediate_or_functional`, `high` | Serum ferritin concentration reflecting iron stores; acute-phase reactant that may be elevated in inflammation masking functional deficiency. |
| `transferrin_saturation` | number (%) | `low_deficiency`: [0.0, 20.0), `intermediate_trial_candidate`: [20.0, 30.0), `adequate`: [30.0, 100.0); Enum: `low_deficiency`, `intermediate_trial_candidate`, `adequate` | Transferrin saturation percentage (TSAT); reflects circulating iron availability for erythropoiesis. |
| `parathyroid_hormone` | number (pg/mL) | `normal`: [0.0, 800.0), `severe_hyperparathyroidism`: [800.0, 2000.0); Enum: `normal`, `severe_hyperparathyroidism` | Intact parathyroid hormone concentration; >800 pg/mL indicates suspected severe secondary hyperparathyroidism. |
| `dialysis_duration_days` | number (days) | `incident`: [0.0, 90.0), `prevalent`: [90.0, 100000.0); Enum: `incident`, `prevalent` | Continuous duration of hemodialysis treatment; prevalent hemodialysis defined as >90 consecutive days in program. |

## Extracted Symbolic Rules & Evidence Provenance

- **`exclude_pediatric_patient`** (`CONSTRAINT`, priority `30`) → `eligible_for_classification = excluded_pediatric`
  - _Section:_ Abstract (Part 1/2)
  > "This retrospective observational study included 883 adult patients receiving prevalent hemodialysis during 2023."
- **`exclude_non_anemic_patient`** (`CONSTRAINT`, priority `30`) → `eligible_for_classification = excluded_not_anemic`
  - _Section:_ Abstract (Part 1/2)
  > "An algorithm was developed based on established clinical guidelines [Sociedad Latinoamericana de Nefrología e Hipertensión (SLANH)], KDIGO, NICE to classify patients with hemoglobin below 12 g/dl into three categories: absolute iron deficiency, functional iron deficiency, and candidates for therapeutic trial with intravenous iron."
- **`confirm_adult_anemic_eligible`** (`INFERENCE`, priority `20`) → `eligible_for_classification = true`
  - _Section:_ Abstract (Part 1/2)
  > "An algorithm was developed based on established clinical guidelines [Sociedad Latinoamericana de Nefrología e Hipertensión (SLANH)], KDIGO, NICE to classify patients with hemoglobin below 12 g/dl into three categories: absolute iron deficiency, functional iron deficiency, and candidates for therapeutic trial with intravenous iron."
- **`detect_severe_secondary_hyperparathyroidism`** (`EQUATION`, priority `22`) → `severe_hyperparathyroidism_detected = true`
  - _Section:_ Abstract (Part 1/2)
  > "The system also flagged cases with suspected severe secondary hyperparathyroidism (PTH > 800 pg/ml)."
- **`identify_combined_risk_esa_resistance`** (`INFERENCE`, priority `20`) → `combined_risk_alert = true`
  - _Section:_ Abstract (Part 1/2)
  > "A subgroup (9.5% within the functional iron deficiency group) also showed elevated PTH levels, suggesting potential resistance to erythropoiesis-stimulating agents."
- **`classify_absolute_iron_deficiency_subtype`** (`EQUATION`, priority `22`) → `anemia_subtype_verdict = absolute_iron_deficiency`
  - _Section:_ Abstract (Part 1/2)
  > "An algorithm was developed based on established clinical guidelines [Sociedad Latinoamericana de Nefrología e Hipertensión (SLANH)], KDIGO, NICE to classify patients with hemoglobin below 12 g/dl into three categories: absolute iron deficiency, functional iron deficiency, and candidates for therapeutic trial with intravenous iron."
- **`classify_iv_iron_trial_candidate_subtype`** (`EQUATION`, priority `22`) → `anemia_subtype_verdict = iv_iron_trial_candidate`
  - _Section:_ Abstract (Part 1/2)
  > "An algorithm was developed based on established clinical guidelines [Sociedad Latinoamericana de Nefrología e Hipertensión (SLANH)], KDIGO, NICE to classify patients with hemoglobin below 12 g/dl into three categories: absolute iron deficiency, functional iron deficiency, and candidates for therapeutic trial with intravenous iron."
- **`route_absolute_deficiency_to_iv_iron`** (`NORMATIVE`, priority `18`) → `management_pathway = iv_iron_supplementation`
  - _Section:_ Abstract (Part 1/2)
  > "Accurate classification is essential to optimize treatment with intravenous iron and erythropoiesis-stimulating agents."
- **`recommend_iv_iron_trial_intermediate_status`** (`NORMATIVE`, priority `18`) → `therapy_recommendation = intravenous_iron_therapeutic_trial`
  - _Section:_ Abstract (Part 1/2)
  > "candidates for therapeutic trial with intravenous iron"
- **`exclude_incomplete_laboratory_data`** (`CONSTRAINT`, priority `30`) → `eligible_for_classification = excluded_incomplete_lab_data`
  - _Section:_ Población y muestra
  > "Se aplicaron los siguientes criterios de exclusión: pacientes menores de 18 años, con hemoglobina mayor de 12 g/dl o con registros incompletos en las variables clave para la clasificación automatizada (hemoglobina, ferritina y saturación de transferrina)."
- **`ineligible_incomplete_data_fallthrough`** (`INFERENCE`, priority `20`) → `eligible_for_classification = excluded_incomplete_lab_data`
  - _Section:_ Población y muestra
  > "Se aplicaron los siguientes criterios de exclusión: pacientes menores de 18 años, con hemoglobina mayor de 12 g/dl o con registros incompletos en las variables clave para la clasificación automatizada (hemoglobina, ferritina y saturación de transferrina)."
- **`axiom_prevalent_hemodialysis_eligibility`** (`AXIOM`, priority `25`) → `eligible_for_classification = prevalent_hemodialysis_confirmed`
  - _Section:_ Diseño del estudio
  > "Se llevó a cabo un estudio observacional y retrospectivo, cuyo objetivo fue describir el desarrollo e implementación de un sistema de apoyo a las decisiones basado en el conocimiento (Clinical Decision Support Systems, CDSS), aplicado al diagnóstico y subsecuente clasificación de la anemia de los pacientes adultos con enfermedad renal crónica en tratamiento con hemodiálisis prevalente (por más de 90 días continuos en el programa)."
- **`confirm_adult_ckd5_hemodialysis_cohort`** (`INFERENCE`, priority `20`) → `eligible_for_classification = true`
  - _Section:_ Contexto del estudio y del equipo investigador
  > "La cohorte analizada corresponde a personas mayores de edad con enfermedad renal crónica en estadio 5, en tratamiento sustitutivo mediante hemodiálisis, bajo esquemas de atención integral regidos por normas nacionales."
- **`no_classification_indicated_complete_criteria_absent`** (`INFERENCE`, priority `10`) → `eligible_for_classification = not_eligible_no_classification`
  - _Section:_ Población y muestra
  > "Se aplicaron los siguientes criterios de exclusión: pacientes menores de 18 años, con hemoglobina mayor de 12 g/dl o con registros incompletos en las variables clave para la clasificación automatizada (hemoglobina, ferritina y saturación de transferrina)."
- **`proc_automated_anemia_classification_workflow`** (`PROCEDURAL`, priority `15`)
  - _Section:_ Población y muestra / Diseño del estudio
  > "Se aplicaron los siguientes criterios de exclusión: pacientes menores de 18 años, con hemoglobina mayor de 12 g/dl o con registros incompletos en las variables clave para la clasificación automatizada (hemoglobina, ferritina y saturación de transferrina). La identificación y la depuración de la muestra se llevaron a cabo mediante un filtro automatizado en el Sistema de Información de Laboratorio enlazado con el sistema de apoyo a las decisiones clínicas. Tras aplicar estos criterios, la muestra final quedó conformada por 883 pacientes, todos en tratamiento de hemodiálisis prevalente. Estos pacientes fueron clasificados automáticamente por el algoritmo del sistema de apoyo a las decisiones clínicas según los criterios diagnósticos establecidos."
- **`proc_cdss_realtime_classification_pipeline`** (`PROCEDURAL`, priority `15`)
  - _Section:_ Definición del algoritmo del sistema de apoyo a las decisiones clínicas
  > "Gracias a esta arquitectura, el sistema de apoyo a las decisiones clínicas puede recibir los datos de laboratorio en tiempo real, evaluarlos automáticamente bajo las indicaciones clínicas establecidas y emitir recomendaciones o alertas personalizadas."
- **`axiom_guideline_validated_classification_basis`** (`AXIOM`, priority `28`) → `eligible_for_classification = guideline_validated_slanh_kdigo_nice`
  - _Section:_ Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "El motor de indicaciones del sistema de apoyo a las decisiones clínicas, fue construido a partir de las guías vigentes de práctica clínica (SLANH 2018, KDIGO 2012, NICE 2015) y fue ajustado mediante el consenso de expertos."
- **`constraint_unique_laboratory_record_no_duplicates`** (`CONSTRAINT`, priority `30`) → `eligible_for_classification = unique_lab_record_required`
  - _Section:_ Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "Estas recomendaciones fueron codificadas e implementadas dentro del sistema de apoyo a las decisiones clínicas que, después fue aplicado de forma automática a registros únicos de laboratorio clínico, permitiendo la clasificación y la emisión de alertas clínicas específicas."
- **`normative_complete_case_analysis_no_imputation`** (`NORMATIVE`, priority `18`) → `eligible_for_classification = complete_case_analysis_required`
  - _Section:_ Manejo de datos faltantes
  > "Se utilizó un enfoque de análisis por casos completos. Aquellos pacientes con registros faltantes en alguna de las variables esenciales para la clasificación (hemoglobina, ferritina o saturación de transferrina), fueron excluidos del análisis. No se aplicaron métodos de imputación dado que el sistema de apoyo a las decisiones clínicas requiere información completa para generar sus recomendaciones."
- **`axiom_expert_consensus_validation_prerequisite`** (`AXIOM`, priority `27`) → `anemia_subtype_verdict = expert_validated_algorithm_applied`
  - _Section:_ Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "Las recomendaciones fueron expresadas mediante lógica condicional estructurada, evaluando los parámetros de laboratorio de pacientes adultos con valores de hemoglobina menores de 12 g/dl."
- **`proc_lis_cdss_consolidation_workflow`** (`PROCEDURAL`, priority `15`)
  - _Section:_ Recolección y gestión de los datos / Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "Los datos fueron extraídos de dos fuentes principales: 1 el sistema de información de laboratorio llamado WinsisLab, versión 7, que proporcionó los resultados de hemoglobina, ferritina, saturación de transferrina y PTH; y 2 el sistema de apoyo a las decisiones clínicas llamado AlinIQCDS, versión 8.2.10, que generó automáticamente las recomendaciones. Posteriormente, ambas fuentes fueron consolidadas en una única base de datos, previa verificación de correspondencia entre el paciente y la fecha de recolección. Se llevó a cabo un control de calidad mediante la revisión manual del 10 % de los registros seleccionados aleatoriamente, con validación extendida en caso de discrepancias."
- **`proc_descriptive_statistics_classified_cohort`** (`PROCEDURAL`, priority `14`)
  - _Section:_ Análisis estadístico
  > "Se hizo un análisis descriptivo. Las variables cuantitativas se resumieron mediante la media y su desviación estándar, la mediana y rangos intercuartílicos. Las variables categóricas se expresaron como frecuencias absolutas y proporciones. No se hicieron análisis inferenciales dado que el objetivo del estudio fue caracterizar la clasificación generada por el sistema de apoyo a las decisiones clínicas sin establecer asociaciones causales."
- **`infer_severe_hpt_comparable_hemoglobin_profile`** (`INFERENCE`, priority `20`) → `severe_hyperparathyroidism_detected = true`
  - _Section:_ Resultados (Part 1/2)
  > "El grupo con sospecha de hiperparatiroidismo secundario grave presentó concentraciones de hemoglobina comparables a la de los otros subgrupos, pero con niveles elevados de hormona paratiroidea y una mayor dispersión de los valores."
- **`normative_cdss_combined_risk_detection_capability`** (`NORMATIVE`, priority `18`) → `combined_risk_alert = true`
  - _Section:_ Resultados (Part 1/2)
  > "se identificó un subconjunto de 33 pacientes (9,5 % del grupo con déficit funcional de hierro) que también presentaba niveles elevados de PTH (mayor de 800 pg/ml). Esta coocurrencia podría indicar una interacción clínica relevante entre inflamación, metabolismo mineral alterado y resistencia a la eritropoyetina"
- **`normative_cdss_atypical_combination_alert`** (`NORMATIVE`, priority `17`) → `management_pathway = integrated_risk_alert_reevaluation`
  - _Section:_ Resultados (Part 1/2)
  > "la automatización y el análisis sistemático que ofrece este sistema de apoyo permite detectar patrones relevantes de riesgo clínico y generar alertas integradas que apoyan la toma individualizada y proactiva de decisiones, lo cual facilita intervenciones más oportunas en situaciones complejas"
- **`constraint_anemia_diagnosis_of_exclusion`** (`CONSTRAINT`, priority `30`) → `anemia_subtype_verdict = differential_exclusion_required`
  - _Section:_ Discusión (Part 1/5)
  > "Aunque típicamente es normocítica y normocrómica, debe considerarse como un diagnóstico de exclusión, ya que puede coexistir con otras causas hematológicas"
- **`axiom_ferritin_acute_phase_masking_functional_deficiency`** (`AXIOM`, priority `25`) → `anemia_subtype_verdict = functional_iron_deficiency`
  - _Section:_ Discusión (Part 1/5)
  > "La ferritina es una proteína de fase aguda cuyo valor puede elevarse sin reflejar reservas reales de hierro, lo cual dificulta la diferenciación entre los pacientes con déficit absoluto y aquellos con déficit funcional de hierro"
- **`axiom_multi_parameter_evaluation_over_single_biomarker`** (`AXIOM`, priority `25`) → `anemia_subtype_verdict = functional_iron_deficiency_confirmed_multiparameter`
  - _Section:_ Discusión (Part 1/5)
  > "El sistema de apoyo a las decisiones clínicas contribuye a resolver esta ambigüedad, al no basar sus recomendaciones en un único parámetro, sino en la evaluación conjunta de múltiples indicadores, como la saturación de transferrina, la ferritina, la hemoglobina y, cuando corresponde, la proteína C reactiva."
- **`infer_functional_deficiency_with_elevated_pth_esa_risk`** (`INFERENCE`, priority `20`) → `combined_risk_alert = functional_deficiency_with_esa_resistance_risk`
  - _Section:_ Discusión (Part 1/5)
  > "La identificación de 33 pacientes (9,5 % del grupo con déficit funcional de hierro) que presentaban niveles elevados de PTH (mayor de 800 pg/ml) representa un subgrupo de alto riesgo clínico, dado que el hiperparatiroidismo favorece la resistencia a los agentes estimulantes de la eritropoyesis, una causa frecuentemente subestimada en la práctica clínica"
- **`normative_subcutaneous_esa_route_cardiovascular_caution`** (`NORMATIVE`, priority `17`) → `management_pathway = prefer_intravenous_esa_route`
  - _Section:_ Discusión (Part 1/5)
  > "Kim et al. i observaron que la vía de administración subcutánea de la eritropoyetina, en comparación con la vía intravenosa, se asocia con mayor variabilidad de los niveles de hemoglobina y un riesgo incrementado de eventos cardiovasculares, lo que resalta la importancia de una adecuada selección de la vía de administración"
- **`normative_functional_deficiency_pattern_recognition_despite_normal_ferritin`** (`NORMATIVE`, priority `18`) → `anemia_subtype_verdict = functional_iron_deficiency_inflammation_pattern`
  - _Section:_ Discusión (Part 1/5)
  > "Las recomendaciones clínicas implementadas están diseñadas para reconocer patrones compatibles con un déficit funcional de hierro, incluso si la ferritina está aparentemente normal o elevada y la saturación de transferrina está reducida."
- **`no_classification_indicated_section7_fallthrough`** (`INFERENCE`, priority `10`) → `eligible_for_classification = not_eligible_no_classification`
  - _Section:_ Discusión (Part 1/5)
  > "La aplicación del algoritmo permitió una estratificación automática de los pacientes en perfiles clínicos diferenciados, lo que facilita la toma de decisiones terapéuticas personalizadas en entornos de gran complejidad."
- **`proc_three_module_cdss_operational_pipeline`** (`PROCEDURAL`, priority `16`)
  - _Section:_ Resultados (Part 2/2)
  > "el sistema implementado está compuesto de tres módulos principales: 1) el LIS WinsisLab®, que recopila y almacena los resultados de laboratorio de cada paciente en un formato estructurado; 2) el sistema de apoyo a las decisiones clínicas AlinIQCDS (Abbott Diagnostics, tecnología rippledown), que recibe automáticamente estos datos a través de mensajes HL7 y mapeo de identificadores de pruebas, y 3) el módulo de notificación, encargado de enviar por correo electrónico seguro las alertas y las recomendaciones generadas por el sistema de apoyo a las decisiones clínicas al equipo clínico. El flujo operativo consiste en la extracción programada de los datos del Sistema de información de laboratorio, su procesamiento en tiempo real por el motor de reglas del sistema de apoyo a las decisiones clínicas, la generación de las recomendaciones clínicas individualizadas y el envío automatizado de reportes al equipo médico."
- **`proc_descriptive_statistics_classified_subgroups`** (`PROCEDURAL`, priority `14`)
  - _Section:_ Discusión (Part 1/5)
  > "El sistema de apoyo a las decisiones clínicas permitió establecer que el 39,2 % de los pacientes presentaba déficit funcional de hierro, seguido de sospecha de hiperparatiroidismo secundario grave (26,7 %) y déficit absoluto de hierro (17,7 %); el 16,4 % resultó candidato a la prueba terapéutica con hierro intravenoso. Estas proporciones reflejan la gran carga de inflamación crónica y alteraciones del metabolismo mineral en esta población."
- **`normative_pivotal_proactive_iv_iron_no_cv_risk`** (`NORMATIVE`, priority `17`) → `management_pathway = proactive_high_dose_iv_iron_safe`
  - _Section:_ Discusión (Part 2/5)
  > "Estos puntos de corte han sido validados en ensayos como el estudio PIVOTAL, en el cual la administración proactiva de hierro intravenoso en dosis altas redujo la necesidad de usar estimulantes de la eritropoyesis, las transfusiones y los eventos adversos, sin aumentar el riesgo cardiovascular 20."
- **`normative_iron_sucrose_intradialytic_hypertension_monitoring`** (`NORMATIVE`, priority `17`) → `therapy_recommendation = iron_sucrose_continuous_bp_monitoring`
  - _Section:_ Discusión (Part 2/5)
  > "Finalmente, Singh et al. evaluaron el efecto de la sacarosa férrica sobre la presión arterial intradialítica. Los autores observaron que dosis de 100 mg o más se asociaban con una menor incidencia de hipotensión, aunque con un incremento de episodios de hipertensión durante la diálisis, lo que evidencia sus efectos hemodinámicos y la necesidad de monitoreo continuo 24."
- **`infer_functional_deficiency_inflammation_sequestration_alert`** (`INFERENCE`, priority `20`) → `anemia_subtype_verdict = functional_iron_deficiency_inflammation_sequestration`
  - _Section:_ Discusión (Part 2/5)
  > "Por ejemplo, un paciente con hemoglobina de 10,5 g/dl, ferritina de 450 ng/ml y saturación de transferrina del 18 %, activa una regla compatible con el déficit funcional de hierro, lo que sugiere un cuadro inflamatorio con secuestro férrico."
- **`normative_functional_deficiency_reevaluate_inflammation_esa_adjustment`** (`NORMATIVE`, priority `18`) → `management_pathway = reevaluate_inflammation_iron_supplementation_esa_adjustment`
  - _Section:_ Discusión (Part 2/5)
  > "Estos parámetros generan una alerta para reevaluar el estado inflamatorio, la necesidad y el tipo de suplementación férrica, y el ajuste de los agentes estimulantes de la eritropoyesis."
- **`infer_absolute_deficiency_direct_iv_iron_replacement`** (`INFERENCE`, priority `20`) → `anemia_subtype_verdict = absolute_iron_deficiency_direct_iv_iron`
  - _Section:_ Discusión (Part 2/5)
  > "Por otro lado, un paciente con hemoglobina de 11,8 g/dl, ferritina de 120 ng/ml y saturación de transferrina del 14 %, activa una regla compatible con déficit absoluto de hierro, para el cual se sugiere la reposición directa con hierro intravenoso."
- **`infer_combined_alert_low_hb_elevated_pth_esa_resistance`** (`INFERENCE`, priority `20`) → `combined_risk_alert = severe_hpt_esa_resistance_risk_alert`
  - _Section:_ Discusión (Part 2/5)
  > "Asimismo, si un tercer paciente presenta hemoglobina baja y PTH mayor de 800 pg/ml, el sistema genera una alerta combinada que señala el riesgo de hiperparatiroidismo secundario grave, potencialmente asociado a la resistencia a la eritropoyetina."
- **`normative_esa_hyporesponsiveness_multidisciplinary_management`** (`NORMATIVE`, priority `18`) → `management_pathway = intensive_multidisciplinary_esa_hyporesponsiveness_management`
  - _Section:_ Discusión (Part 2/5)
  > "Persisten desafíos asociados con la poca respuesta al tratamiento. Las guías KDIGO definen la poca respuesta inicial y subsecuente según los cambios esperados de los niveles de hemoglobina una vez se administre la dosis estándar de agentes estimulantes de la eritropoyesis. Entre las causas, se destacan el déficit de hierro, la inflamación, las infecciones, el hiperparatiroidismo secundario y la malnutrición 15. En este sentido, la incorporación de un sistema de apoyo a las decisiones clínicas permite identificar el tipo de déficit y, también, alertar sobre condiciones comórbidas como el hiperparatiroidismo secundario grave, que podrían condicionar un manejo más intensivo y multidisciplinario."
- **`axiom_cdss_individualized_conditional_parameter_evaluation`** (`AXIOM`, priority `25`) → `eligible_for_classification = individualized_multiparameter_realtime_evaluation`
  - _Section:_ Discusión (Part 2/5)
  > "En este sistema, la individualización se logra mediante la aplicación de parámetros condicionales que combinan múltiples variables clínicas y de laboratorio específicas por paciente (hemoglobina, ferritina, saturación de transferrina y PTH), evaluadas en tiempo real."
- **`formal_algorithm_absolute_iron_deficiency_full_conjunction`** (`EQUATION`, priority `22`) → `anemia_subtype_verdict = absolute_iron_deficiency`
  - _Section:_ Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "(Edad ≥ 18) AND (Hemoglobina < 12) AND (TSAT < 20) AND (Ferritina < 200)"
- **`formal_algorithm_functional_iron_deficiency_full_conjunction`** (`EQUATION`, priority `22`) → `anemia_subtype_verdict = functional_iron_deficiency`
  - _Section:_ Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "(Edad ≥ 18) AND (Hemoglobina < 12) AND (TSAT < 20) AND (Ferritina ≥ 200 AND Ferritina ≤ 500)"
- **`formal_algorithm_iv_iron_trial_candidate_full_conjunction`** (`EQUATION`, priority `22`) → `anemia_subtype_verdict = iv_iron_trial_candidate`
  - _Section:_ Descripción formal de las recomendaciones implementadas por el sistema de apoyo a las decisiones clínicas
  > "(Edad ≥ 18) AND (Hemoglobina < 12) AND (TSAT ≥ 20 AND TSAT ≤ 30) AND (Ferritina ≥ 200 AND Ferritina ≤ 500)"

## Ontology, Taxonomies & Grounded Concepts

### Domain Taxonomies (`yp:DomainTaxonomy`)

- **`medical/renal/chronic_kidney_disease`** (parent: `medical`) · `schema:MedicalSpecialty` — Specialty addressing kidney disease staging, dialysis management, and complications including anemia and mineral bone disorder.
- **`medical/hematologic/anemia`** (parent: `medical`) · `schema:MedicalSpecialty` — Specialty addressing classification and management of anemia subtypes including iron deficiency states in chronic disease contexts.
- **`medical/endocrine/hyperparathyroidism`** (parent: `medical`) · `schema:MedicalSpecialty` — Specialty addressing disorders of parathyroid hormone secretion including secondary hyperparathyroidism in CKD.
- **`medical/informatics/clinical_decision_support`** (parent: `medical:informatics`) · `schema:MedicalSpecialty` — Domain focused on development and implementation of knowledge-based rule engines and CDSS for automated clinical classification and therapeutic guidance.
- **`medical:nephrology:anemia_management`** (parent: `medical:nephrology`) — Specialty focused on diagnosis and classification of anemia in chronic kidney disease and hemodialysis patients, including iron deficiency subtyping and ESA optimization.

### Grounded Entities (Top 25 of 122)

| Entity ID | Label | Broader (`skos:broader`) | Verified External Codes / Links |
| --- | --- | --- | --- |
| `anemia_of_ckd` | Anemia of Chronic Kidney Disease | — | `mesh:D000740`, `wd:Q5445` |
| `chronic_kidney_disease_stage_5` | Chronic Kidney Disease Stage 5 | — | `mesh:D051436`, `mesh:D007674`, `wd:Q1054718` |
| `hemodialysis` | Hemodialysis | — | `mesh:D006435`, `wd:Q391744` |
| `prevalent_hemodialysis` | Prevalent Hemodialysis | `hemodialysis` | `mesh:D006435` |
| `clinical_decision_support_system` | Clinical Decision Support System | — | `mesh:D020000`, `wd:Q5133829` |
| `intravenous_iron` | Intravenous Iron | — | `mesh:D006397` |
| `erythropoiesis_stimulating_agents` | Erythropoiesis-Stimulating Agents | — | `mesh:D006397` |
| `secondary_hyperparathyroidism` | Secondary Hyperparathyroidism | — | `mesh:D006962`, `icd10:E21.1`, `wd:Q3622611` |
| `esa_resistance` | ESA Resistance | — | — |
| `laboratory_information_system` | Laboratory Information System | — | `wd:Q1798149` |
| `absolute_iron_deficiency_entity` | Absolute Iron Deficiency | — | — |
| `functional_iron_deficiency_entity` | Functional Iron Deficiency | — | — |
| `esa_resistance_entity` | Erythropoiesis-Stimulating Agent Resistance | — | — |
| `rippledown_rules_engine` | Ripple-Down Rules Engine | — | — |
| `slanh_guideline` | SLANH Anemia Guideline 2018 | — | — |
| `kdigo_guideline` | KDIGO Clinical Practice Guideline | — | — |
| `nice_guideline` | NICE Clinical Guideline | — | — |
| `serum_ferritin_concept` | Serum Ferritin Concentration | — | — |
| `transferrin_saturation_concept` | Transferrin Saturation Percentage | — | — |
| `parathyroid_hormone_concept` | Parathyroid Hormone Concentration | — | `mesh:D010281`, `wd:Q202476` |
| `hemoglobin_concept` | Hemoglobin Concentration | — | `mesh:D006454`, `wd:Q10431462` |
| `absolute_iron_deficiency` | Absolute Iron Deficiency | `anemia_of_ckd` | `mesh:D000740` |
| `functional_iron_deficiency` | Functional Iron Deficiency | `anemia_of_ckd` | — |
| `iv_iron_trial_candidate` | IV Iron Trial Candidate | `anemia_of_ckd` | — |
| `severe_secondary_hyperparathyroidism` | Severe Secondary Hyperparathyroidism | `secondary_hyperparathyroidism` | `mesh:D006962` |

## Module Files

| File | Role |
| --- | --- |
| [`cdss-anemia-classification-hemodialysis-fd59a8a9f7.knowledgemodule.ypipe`](./cdss-anemia-classification-hemodialysis-fd59a8a9f7.knowledgemodule.ypipe) | Primary deployable KnowledgeModule manifest (`apiVersion: ypipe.com/v2`, `kind: KnowledgeModule`) |
| [`cdss-anemia-classification-hemodialysis-fd59a8a9f7.rules.ypipe`](./cdss-anemia-classification-hemodialysis-fd59a8a9f7.rules.ypipe) | Prioritized symbolic rules with verbatim source quotes (`kind: KnowledgeModuleRules`) |
| [`cdss-anemia-classification-hemodialysis-fd59a8a9f7.triples.ypipe`](./cdss-anemia-classification-hemodialysis-fd59a8a9f7.triples.ypipe) | RDF4J-validated SKOS/Schema.org ontology entities & `CoreRelation` mappings (`kind: KnowledgeModuleTriples`) |
| [`structureddetails.md`](./structureddetails.md) | Structured human-readable index table of identifiers (PMID/DOI), domains, keywords, thresholds, diagnoses & direct `.rules.ypipe` links |
| [`cdss-anemia-classification-hemodialysis-fd59a8a9f7.provenance.ypipe`](./cdss-anemia-classification-hemodialysis-fd59a8a9f7.provenance.ypipe) | Machine-readable licensing, citation & multi-source acquisition provenance (`kind: KnowledgeModuleProvenance`) |
| [`LICENSE`](./LICENSE) | Full verbatim SPDX / custom license text governing this KnowledgeModule |
| [`NOTICE`](./NOTICE) | Per-module copyright, required source attribution, modifications, no-endorsement & risk notice |

## Attribution, License & Acquisition Sources

- **Required Source Attribution:** Sebastián Tenorio, Luis Alfonso Valderrama, José Javier Arango-Álvarez et al.. Sistema de apoyo a las decisiones clínicas basado en el conocimiento para clasificar automáticamente la anemia de pacientes en hemodiálisis. Biomédica (2025). DOI: 10.7705/biomedica.7945. License: CC-BY-4.0
- **Source Institutions:** [Asociación Colombiana de Medicina Interna](https://ror.org/05rnq2307) (Bogotá, Bogota D.C., Colombia)
- **Study Location:** Bogotá, Bogota D.C., Colombia
- **Origin Study Language:** `en`
- **Module Output License (`SPDX-License-Identifier`):** `CC-BY-4.0` — [License Terms](https://creativecommons.org/licenses/by/4.0/)
- **Legal & Provenance Files:** [Module `./LICENSE`](./LICENSE) · [Module `./NOTICE`](./NOTICE) · [Module `./cdss-anemia-classification-hemodialysis-fd59a8a9f7.provenance.ypipe`](./cdss-anemia-classification-hemodialysis-fd59a8a9f7.provenance.ypipe)
- **No Endorsement:** Attribution is provided solely to credit the original source(s). No endorsement of [YPipe](https://ypipe.com) or this derived KnowledgeModule by the original authors, medical societies, standards bodies, or publishers is implied.
- **Domain Disclaimer:** USE AT YOUR OWN RISK — NOT MEDICAL ADVICE: Automated neuro-symbolic clinical symbolization provided "AS IS" without warranty of any kind; may contain extraction, formula, or threshold errors. Never use for patient diagnosis or treatment without independent verification against the primary clinical guideline by a qualified, licensed clinician.
- **Governance & Review Status:** `draft`
- **Software / Spec Versions:** AlinIQCDS v8.2.10, WinsisLab v7
- **Jurisdiction:** Colombia
- **Automated Extraction Provenance:** YPipe KnowledgeModule Extractor `v2.0.0` — model `qwen4-35b-a3b` (provider: `alibaba-cloud`)

### Acquisition Sources

- **NCBI PubMed E-utilities** (`bibliographic_metadata_and_abstract`): https://pubmed.ncbi.nlm.nih.gov/41410330/
- **NCBI PubMed Central (JATS XML)** (`full_text_jats`): https://pmc.ncbi.nlm.nih.gov/articles/PMC12970531/
- **OpenAlex Works API** (`citation_and_license_enrichment`): https://openalex.org/W4417460610
- **Open-Access Repository PDF** (`full_text_pdf`): https://revistabiomedica.org/index.php/biomedica/article/download/7945/5841

## Frequently Asked Questions

### What ferritin and TSAT thresholds define absolute iron deficiency in hemodialysis patients?

Absolute iron deficiency is defined as serum ferritin <200 ng/mL AND transferrin saturation (TSAT) <20%, per SLANH 2018 guidelines implemented in the CDSS algorithm.

### At what PTH level does the CDSS flag severe secondary hyperparathyroidism?

PTH >800 pg/mL triggers an automated alert for suspected severe secondary hyperparathyroidism, which may indicate potential resistance to erythropoiesis-stimulating agents.

### Which patients qualify as candidates for intravenous iron therapeutic trial?

Patients with ferritin 200-500 ng/mL AND TSAT 20-30% are classified as candidates for therapeutic trial with intravenous iron, representing an intermediate iron status profile.

## Index Terms & Topics

`neuro-symbolic AI` · `neurosymbolic AI` · `YPipe` · `ypipe.com` · `Sovereign AI Platform` · `YPipe Manifold Engine` · `local-first AI` · `on-premise AI` · `deterministic AI rules` · `verifiable AI` · `knowledge graph reasoning` · `Knowledge-Based Clinical Decision Support System for Automated Classification of Anemia in Hemodialysis Patients` · `medical/renal/chronic kidney disease` · `research article` · `PMID 41410330` · `10.7705/biomedica.7945` · `anemia classification` · `hemodialysis` · `iron deficiency` · `ferritin` · `transferrin saturation` · `secondary hyperparathyroidism` · `erythropoiesis-stimulating agents` · `clinical decision support system` · `rule-based algorithm` · `chronic kidney disease` · `age years` · `hemoglobin` · `serum ferritin` · `parathyroid hormone` · `dialysis duration days` · `eligible for classification` · `anemia subtype verdict` · `severe hyperparathyroidism detected` · `combined risk alert`
