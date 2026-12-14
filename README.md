<p align="center"><img src="nexus-logo.svg" width="130" alt="Nexus Edge logo" /></p>

<h1 align="center">Nexus Edge AI</h1>

<p align="center"><strong>Swiss-developed industrial intelligence, built for the field.</strong><br />Capture. Document. Report.</p>

<p align="center"><img src="https://img.shields.io/badge/Swiss-Made-red?style=for-the-badge" alt="Swiss Made" /> <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge" alt="Android" /> <img src="https://img.shields.io/badge/Approach-Offline--first-087E8B?style=for-the-badge" alt="Offline-first" /></p>

<p align="center"><a href="demo2_compresse.mp4"><strong>Watch the offline demonstration</strong></a> · <a href="#technical-documentation">Technical documentation</a> · <a href="#project-status-and-next-steps">Validation status</a> · <a href="#contact">Contact</a></p>

## Executive overview

Industrial technicians often reconstruct interventions from fragmented notes, photographs and timesheets. Connectivity may be unreliable, and sensitive operational information requires careful handling.

Nexus Edge AI is a working Android application in development that brings intervention tracking, multimodal capture and AI-assisted reporting into one mobile workflow. Its offline-first approach is designed to support work where continuous cloud connectivity cannot be assumed.

| Design priority | Practical purpose |
| --- | --- |
| On-device AI | Assist with text correction, translation and image analysis on compatible devices. |
| Offline-first workflow | Capture work and prepare reports without relying on a continuous connection. |
| Human review | Keep the technician responsible for technical observations and report accuracy. |
| Industrial adaptability | Provide a basis for company-specific workflows and future enterprise integration. |

**Development status:** functional developer tests and an airplane-mode device demonstration are available. Company field trials, Bluetooth mesh report transmission, synchronization and remaining biometric adjustments still require validation.

## Offline demonstration

[<img src="Screenshot_20261204-152849.png" width="220" alt="Nexus Edge AI running on an Android device" />](demo2_compresse.mp4)

**[▶ Watch the application running in airplane mode](demo2_compresse.mp4)**

This is a device demonstration, not an independent field trial or proof of offline operation for every integration.

## From intervention to report

| 01 — Capture | 02 — Document | 03 — Assist | 04 — Report |
| --- | --- | --- | --- |
| Select job and track time | Record notes, photos and events | Correct, translate and analyse | Generate and review the report |

<table>
<tr>
<td width="25%" align="center"><img src="Screenshot_20261204-152849.png" width="210" alt="Intervention overview" /><br/><sub>Intervention</sub></td>
<td width="25%" align="center"><img src="markup_17193.png" width="210" alt="Voice notes and translation" /><br/><sub>Voice and text</sub></td>
<td width="25%" align="center"><img src="Screenshot_20261204-161247.png" width="210" alt="Image analysis in progress" /><br/><sub>Visual analysis</sub></td>
<td width="25%" align="center"><img src="Screenshot_20261203-220105.png" width="210" alt="Generated report summary" /><br/><sub>AI-assisted report</sub></td>
</tr>
</table>

## Industrial applications

| Environment | Potential operational value |
| --- | --- |
| Industrial maintenance | Document equipment observations, work performed and follow-up actions. |
| Construction and installation | Record task durations, site constraints and additional work. |
| Field service | Consolidate intervention evidence and reduce duplicate data entry. |
| Technical operations | Support handovers and consistent reporting across teams. |

These are intended applications, not claims of measured customer outcomes or certified safety functions.

## Technical documentation

For reviewers and engineering teams, the following documents provide the technical context, proposed architecture and validation objectives.

| Document | English | Français |
| --- | --- | --- |
| Technical white paper | [Read PDF](Nexus_Edge_AI_Technical_White_Paper_EN.pdf) | [Read V2 — 28 pages](Nexus_Edge_AI_Technical_White_Paper_FR_V2.pdf) · [Download full PDF](https://raw.githubusercontent.com/SwissAI-Labs/Nexus-Edge-IA/main/Nexus_Edge_AI_Technical_White_Paper_FR_V2.pdf) |
| Technical presentation | [English](NexusEdge-Technical-Presentation.pdf) | [Français](NexusEdge-Presentation-Technique.pdf) |
| Functional and technical dossier | [English](Nexus_Edge_AI_Technical_Presentation_EN_V1.pdf) | [Français](Nexus_Edge_IA_Dossier_Technique_FR.pdf) |

The French V2 contains 26 chapters across 28 pages. If the GitHub preview is incomplete, download the full PDF. Proposed performance thresholds in the white paper are not measured benchmarks.

## Project status and next steps

| Area | Evidence or next milestone |
| --- | --- |
| Android application | Working application; developer functional tests reported. |
| Offline workflow | Device demonstration in airplane mode. |
| Embedded AI | Gemini Nano multimodal is the declared test model; capabilities depend on the device and runtime. |
| Bluetooth mesh and synchronization | Report transmission and synchronization remain to be verified. |
| Biometric identification | Remaining adjustments to complete. |
| Industrial deployment | Company field trial and reproducible performance and security validation remain ahead. |

## Technical overview

The public white paper describes reference architecture and proposed engineering controls. A reported static review dated 16 October 2026 identified security-related components in an Android source snapshot; their presence alone does not establish correct integration or end-to-end security. This repository contains [isolated Kotlin excerpts](extraits/), not the complete application source.

Nexus Edge AI is a companion to the distinct [Nexus AI enterprise platform](https://github.com/SwissAI-Labs/Nexus-IA). Future adaptations may include company-specific task lists, terminology, reporting templates and enterprise integrations, subject to requirements and validation.

## Detailed application previews

<details>
<summary>Explore the complete application walkthrough and screenshots</summary>


### Intervention setup and task selection

An intervention starts with its operational context: client, site, team, supervisor and type of work. The technician can select activities such as preparation, assembly, inspection or waiting and use the timer to track the intervention as it unfolds.

Keeping the task and timing information together helps relate recorded work to the right job and provides a basis for the time summary in the report.

<table>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-152849.png" height="480" alt="Intervention overview" /><br/><sub>Intervention overview</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-152904.png" height="480" alt="Client and intervention selection" /><br/><sub>Client and intervention selection</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-152914.png" height="480" alt="Task selection" /><br/><sub>Task selection</sub></td>
<td width="50%" align="center" valign="top"><img src="markup_17226.png" height="480" alt="Intervention time tracking" /><br/><sub>Intervention time tracking</sub></td>
</tr>
</table>

### Voice notes, AI correction and translation

Field notes can be entered or dictated while the work is being carried out. The note interface brings together the text, audio controls, AI correction and translation, so an observation can be captured and refined without losing its context.

Correction styles offer different levels of editing, from light spelling and phrasing adjustments to a more structured version. Translation options include English, French, German and Spanish. The operator remains responsible for checking that the resulting wording accurately reflects the work. On-device features depend on compatible hardware and available models.

<table>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-152924.png" height="480" alt="General note" /><br/><sub>General note</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-152951.png" height="480" alt="Correction styles" /><br/><sub>Correction styles</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-152958.png" height="480" alt="Translation languages" /><br/><sub>Translation languages</sub></td>
<td width="50%" align="center" valign="top"><img src="markup_17193.png" height="480" alt="Voice note and translation" /><br/><sub>Voice note and translation</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261203-220038.png" height="480" alt="Work, materials and unexpected events notes" /><br/><sub>Work, materials and unexpected events notes</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261203-220042.png" height="480" alt="Safety and intervention notes" /><br/><sub>Safety and intervention notes</sub></td>
</tr>
</table>

### Photos and on-device analysis

Photos and documents add visual evidence to an intervention: a technician can attach an image, open it and request AI analysis. The progress screen identifies the selected analysis and indicates that its result will be checked before inclusion in the report.

The example below illustrates the sequence from the attached photo to analysis in progress. Image interpretation should be reviewed in context, especially when details are unclear or the finding affects a technical decision.

<table>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-161234.png" height="480" alt="Photo preview" /><br/><sub>Photo preview</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-161247.png" height="480" alt="Photo analysis in progress" /><br/><sub>Photo analysis in progress</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-161009.png" height="480" alt="Photo analysis options" /><br/><sub>Photo analysis options</sub></td>
<td width="50%" align="center" valign="top"><img src="markup_17194.png" height="480" alt="Photo analysis example" /><br/><sub>Photo analysis example</sub></td>
</tr>
</table>

### Intervention history and reporting

The report workflow brings operational details together beyond the work itself. It includes travel, waiting and breaks, as well as missing tools or supplies, site issues and safety information. These details help explain delays and make the conditions of an intervention visible to the people reviewing it.

The intervention history provides access to previous records. At the end of the job, the operator can indicate whether work is completed, in progress, to continue or pending, and add a report summary.

<table>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-153009.png" height="480" alt="Intervention history" /><br/><sub>Intervention history</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-153022.png" height="480" alt="Completed intervention" /><br/><sub>Completed intervention</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-153033.png" height="480" alt="Report and approval" /><br/><sub>Report and approval</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-153038.png" height="480" alt="Schedule and time" /><br/><sub>Schedule and time</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-153042.png" height="480" alt="Missing materials" /><br/><sub>Missing materials</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261204-153052.png" height="480" alt="Site issues" /><br/><sub>Site issues</sub></td>
</tr>
</table>

### Report automatically generated and written with AI at the end of the intervention

The report brings the intervention context and recorded observations into a structured document. The example below shows the report details and the beginning and end of an AI-generated summary. Reviewing the final text is an important step: names, times, observations and the status of the work should match what actually happened.

**Example of an AI-generated report: report details, beginning and end of the summary**

<table>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261203-220032.png" height="480" alt="Report context" /><br/><sub>Report context</sub></td>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261203-220105.png" height="480" alt="Beginning of generated summary" /><br/><sub>Beginning of generated summary</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><img src="Screenshot_20261203-220117.png" height="480" alt="End of generated summary" /><br/><sub>End of generated summary</sub></td>
<td width="50%" align="center" valign="top"></td>
</tr>
</table>


</details>

## Contact

**Amador Perez · SwissAI-Labs · Switzerland**

Developed from an industrial perspective, with a focus on practical field workflows and sovereign, locally operated software.

For field trials, technical discussions or company-specific adaptations: [Perezamador1234@gmail.com](mailto:Perezamador1234@gmail.com).
