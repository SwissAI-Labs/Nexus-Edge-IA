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

## Complete application walkthrough

The following original application screenshots illustrate the field workflow in detail, from job selection to the AI-assisted intervention report. Each screen is accompanied by an explanation of its role and practical relevance. All examples are displayed directly below.

### 01 — Intervention setup and time tracking

Every intervention begins with a defined operational context. The technician selects the client, site and work activity, then records time as the job progresses. This connects the eventual report to the actual work rather than requiring the operator to reconstruct it afterwards.

<table>
<tr>
<td width="50%" align="center" valign="top"><strong>Select the intervention</strong><br/><br/><img src="Screenshot_20261204-152849.png" height="480" alt="Intervention overview" /><br/><br/><sub>The intervention overview provides a starting point for the field workflow.</sub></td>
<td width="50%" align="center" valign="top"><strong>Identify the client and job</strong><br/><br/><img src="Screenshot_20261204-152904.png" height="480" alt="Client and intervention selection" /><br/><br/><sub>Client and intervention selection associates the work with its operational context.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Choose the work activity</strong><br/><br/><img src="Screenshot_20261204-152914.png" height="480" alt="Task selection" /><br/><br/><sub>Task selection distinguishes activities such as preparation, assembly and inspection.</sub></td>
<td width="50%" align="center" valign="top"><strong>Track intervention time</strong><br/><br/><img src="markup_17226.png" height="480" alt="Intervention time tracking" /><br/><br/><sub>Time tracking provides the basis for documenting the duration of work.</sub></td>
</tr>
</table>

**Operational perspective:** A structured record of the job and its duration can support handovers and time reporting.

---

### 02 — Voice notes, correction and translation

Technicians can capture observations while working, using written or dictated notes. AI-assisted editing and translation are designed to make technical information easier to communicate while leaving the operator responsible for the accuracy of the final wording.

<table>
<tr>
<td width="50%" align="center" valign="top"><strong>Capture an observation</strong><br/><br/><img src="Screenshot_20261204-152924.png" height="480" alt="General note" /><br/><br/><sub>The general note screen brings observation capture and editing together.</sub></td>
<td width="50%" align="center" valign="top"><strong>Choose an editing style</strong><br/><br/><img src="Screenshot_20261204-152951.png" height="480" alt="Correction styles" /><br/><br/><sub>Correction styles allow different degrees of rewriting, from light corrections to more structured text.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Select a translation language</strong><br/><br/><img src="Screenshot_20261204-152958.png" height="480" alt="Translation languages" /><br/><br/><sub>English, French, German and Spanish are offered in the translation interface.</sub></td>
<td width="50%" align="center" valign="top"><strong>Dictate and translate</strong><br/><br/><img src="markup_17193.png" height="480" alt="Voice note and translation" /><br/><br/><sub>Voice capture and translation support communication across multilingual teams.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Record work and unexpected events</strong><br/><br/><img src="Screenshot_20261203-220038.png" height="480" alt="Work, materials and unexpected events notes" /><br/><br/><sub>Dedicated notes help distinguish work performed, materials and unexpected events.</sub></td>
<td width="50%" align="center" valign="top"><strong>Document safety observations</strong><br/><br/><img src="Screenshot_20261203-220042.png" height="480" alt="Safety and intervention notes" /><br/><br/><sub>Safety and intervention notes preserve operational context for subsequent review.</sub></td>
</tr>
</table>

**Operational perspective:** Capture information close to the moment it occurs, then review it before reporting. Local AI capabilities depend on compatible hardware and models.

---

### 03 — Photos and multimodal AI

Photographs provide visual context alongside written observations. The operator can open an attached image, choose an analysis action and review the resulting interpretation. The declared test model is Gemini Nano multimodal.

<table>
<tr>
<td width="50%" align="center" valign="top"><strong>Inspect the attached photo</strong><br/><br/><img src="Screenshot_20261204-161234.png" height="480" alt="Photo preview" /><br/><br/><sub>The photo preview lets the operator inspect the visual evidence.</sub></td>
<td width="50%" align="center" valign="top"><strong>Follow analysis progress</strong><br/><br/><img src="Screenshot_20261204-161247.png" height="480" alt="Photo analysis in progress" /><br/><br/><sub>The progress screen communicates that an analysis is underway.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Choose an analysis option</strong><br/><br/><img src="Screenshot_20261204-161009.png" height="480" alt="Photo analysis options" /><br/><br/><sub>Analysis options allow the operator to select the relevant action.</sub></td>
<td width="50%" align="center" valign="top"><strong>Review an analysis example</strong><br/><br/><img src="markup_17194.png" height="480" alt="Photo analysis example" /><br/><br/><sub>The example illustrates how AI-assisted interpretation can complement an observation.</sub></td>
</tr>
</table>

**Operational perspective:** Visual analysis is an aid to documentation, not a certified technical diagnosis. Findings require human review.

---

### 04 — Intervention history and operational reporting

The application records more than the technical task itself. Travel, waiting, breaks, missing materials and site constraints can all influence an intervention. Bringing these elements together helps explain the circumstances of the work and supports a more complete report.

<table>
<tr>
<td width="50%" align="center" valign="top"><strong>Consult intervention history</strong><br/><br/><img src="Screenshot_20261204-153009.png" height="480" alt="Intervention history" /><br/><br/><sub>Previous interventions remain accessible through the history interface.</sub></td>
<td width="50%" align="center" valign="top"><strong>Review a completed intervention</strong><br/><br/><img src="Screenshot_20261204-153022.png" height="480" alt="Completed intervention" /><br/><br/><sub>The completed intervention screen illustrates the recorded job status.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Prepare and approve the report</strong><br/><br/><img src="Screenshot_20261204-153033.png" height="480" alt="Report and approval" /><br/><br/><sub>The report and approval interface supports review of the intervention record.</sub></td>
<td width="50%" align="center" valign="top"><strong>Review schedule and time</strong><br/><br/><img src="Screenshot_20261204-153038.png" height="480" alt="Schedule and time" /><br/><br/><sub>Schedule and time information helps explain the allocation of working time.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Record missing materials</strong><br/><br/><img src="Screenshot_20261204-153042.png" height="480" alt="Missing materials" /><br/><br/><sub>Missing materials can be documented as a factor affecting progress.</sub></td>
<td width="50%" align="center" valign="top"><strong>Document site issues</strong><br/><br/><img src="Screenshot_20261204-153052.png" height="480" alt="Site issues" /><br/><br/><sub>Site issues can be recorded alongside the work performed.</sub></td>
</tr>
</table>

**Operational perspective:** The intended benefit is a clearer operational record for technicians and supervisors, including factors that may explain delays.

---

### 05 — Automatically generated intervention report

At the end of an intervention, Nexus Edge AI is designed to generate an AI-written report from the recorded context and observations. The following three screenshots illustrate the report details and the beginning and end of a generated summary.

<table>
<tr>
<td width="50%" align="center" valign="top"><strong>Review report context</strong><br/><br/><img src="Screenshot_20261203-220032.png" height="480" alt="Report context" /><br/><br/><sub>The report context identifies the intervention to which the summary belongs.</sub></td>
<td width="50%" align="center" valign="top"><strong>Read the generated summary</strong><br/><br/><img src="Screenshot_20261203-220105.png" height="480" alt="Beginning of generated summary" /><br/><br/><sub>The opening of the generated summary illustrates how recorded information is organised into prose.</sub></td>
</tr>
<tr>
<td width="50%" align="center" valign="top"><strong>Review the end of the report</strong><br/><br/><img src="Screenshot_20261203-220117.png" height="480" alt="End of generated summary" /><br/><br/><sub>The final portion illustrates the continuation and conclusion of the generated report.</sub></td>
<td width="50%" valign="top"></td>
</tr>
</table>

**Operational perspective:** The operator must verify names, times, technical facts and work status before approving or sharing the report. The screenshots demonstrate the interface, not independently measured report quality.

---

## Contact

**Amador Perez · SwissAI-Labs · Switzerland**

Developed from an industrial perspective, with a focus on practical field workflows and sovereign, locally operated software.

For field trials, technical discussions or company-specific adaptations: [Perezamador1234@gmail.com](mailto:Perezamador1234@gmail.com).
