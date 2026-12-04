![Nexus logo](nexus-logo.svg)

# Nexus Edge IA

![Swiss Made](https://img.shields.io/badge/Swiss-Made-red?style=for-the-badge)

### Swiss-developed, sovereign field intelligence

Nexus Edge IA is an Android application developed in Switzerland for intelligent intervention tracking and data capture. Designed for local and offline use, it advances a vision of sovereign, tailor-made software as an alternative to the exclusively SaaS model. It is a companion to the [Nexus IA platform](https://github.com/perezamador1234-art/Nexus-IA).

**Status:** a working application in development. Field trials and certain biometric identification adjustments remain to be completed.

## Field workflows

- Track intervention and task time.
- Record voice notes, correct and translate text offline, subject to device and model availability.
- Analyse images and compare before-and-after photos.
- Generate an AI-written intervention report automatically when the intervention ends.

## Offline demonstration

[Watch the offline demonstration video](Nexus-Edge-offline-demo.mp4) — a field workflow shown in airplane mode.

## Application previews

### Intervention setup and task selection

Select a client, site, team and supervisor, then choose the work to perform and start the intervention timer.

| | |
|:---:|:---:|
| <img src="Screenshot_20261204-152849.png" width="300" align="top" alt="Intervention overview" /> | <img src="Screenshot_20261204-152904.png" width="300" align="top" alt="Client and intervention selection" /> |
| <img src="Screenshot_20261204-152914.png" width="300" align="top" alt="Task selection" /> | <img src="markup_17226.png" width="300" align="top" alt="Intervention time tracking" /> |

### Voice notes, AI correction and translation

Capture a note and choose a correction style or translation language. On-device features depend on compatible hardware and available models.

| | |
|:---:|:---:|
| <img src="Screenshot_20261204-152924.png" width="300" align="top" alt="General note" /> | <img src="Screenshot_20261204-152951.png" width="300" align="top" alt="Correction styles" /> |
| <img src="Screenshot_20261204-152958.png" width="300" align="top" alt="Translation languages" /> | <img src="markup_17193.png" width="300" align="top" alt="Voice note and translation" /> |
| <img src="Screenshot_20261203-220038.png" width="300" align="top" alt="Work, materials and unexpected events notes" /> | <img src="Screenshot_20261203-220042.png" width="300" align="top" alt="Safety and intervention notes" /> |

### Photos and on-device analysis

Attach photos and documents and review image analysis before its result is added to the report.

| | |
|:---:|:---:|
| <img src="Screenshot_20261204-161234.png" width="300" align="top" alt="Photo preview" /> | <img src="Screenshot_20261204-161247.png" width="300" align="top" alt="Photo analysis in progress" /> |
| <img src="Screenshot_20261204-161009.png" width="300" align="top" alt="Photo analysis options" /> | <img src="markup_17194.png" width="300" align="top" alt="Photo analysis example" /> |

### Intervention history and reporting

Review interventions and record travel, waiting, breaks, missing materials and site issues before choosing the report status.

| | |
|:---:|:---:|
| <img src="Screenshot_20261204-153009.png" width="300" align="top" alt="Intervention history" /> | <img src="Screenshot_20261204-153022.png" width="300" align="top" alt="Completed intervention" /> |
| <img src="Screenshot_20261204-153033.png" width="300" align="top" alt="Report and approval" /> | <img src="Screenshot_20261204-153038.png" width="300" align="top" alt="Schedule and time" /> |
| <img src="Screenshot_20261204-153042.png" width="300" align="top" alt="Missing materials" /> | <img src="Screenshot_20261204-153052.png" width="300" align="top" alt="Site issues" /> |

### Report automatically generated and written with AI at the end of the intervention

**Example of an AI-generated report: report details, beginning and end of the summary**

| | |
|:---:|:---:|
| <img src="Screenshot_20261203-220032.png" width="300" align="top" alt="Report context" /> | <img src="Screenshot_20261203-220105.png" width="300" align="top" alt="Beginning of generated summary" /> |
| <img src="Screenshot_20261203-220117.png" width="300" align="top" alt="End of generated summary" /> |  |

## Technical overview

A static review of an Android source snapshot dated 16 October 2026 identified SQLCipher, Android Keystore, AES-GCM, HTTPS and libsignal, alongside BLE, WireGuard configuration and Kyber pre-key components. Their presence alone does not establish end-to-end security or prove every feature works in every configuration. Field testing remains to be completed.

This repository contains [isolated Kotlin excerpts](extraits/), not the complete application or its interface source. Rights and licences for reused material should be checked before redistribution.

## Technical documentation

- [Technical white paper — English](Nexus_Edge_AI_Technical_White_Paper_EN.pdf)
- [Livre blanc technique — français, V2](Nexus_Edge_AI_Technical_White_Paper_FR_V2.pdf)
- [Technical presentation — English, V1](Nexus_Edge_AI_Technical_Presentation_EN_V1.pdf)
- [Dossier technique — français](Nexus_Edge_IA_Dossier_Technique_FR.pdf)

## Presentations

- [Technical presentation in English](NexusEdge-Technical-Presentation.pdf)
- [Technical presentation in French](NexusEdge-Presentation-Technique.pdf)

## Contact

**Amador Perez** · [Perezamador1234@gmail.com](mailto:Perezamador1234@gmail.com)

Open to discussions with companies interested in custom industrial software and AI.
