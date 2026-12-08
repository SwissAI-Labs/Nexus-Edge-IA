<p align="center"><img src="nexus-logo.svg" width="130" alt="Nexus Edge logo" /></p>

<h1 align="center">Nexus Edge AI</h1>

<p align="center"><strong>Swiss-developed field intelligence for intervention teams</strong><br />Capture. Document. Report.</p>

<p align="center"><img src="https://img.shields.io/badge/Swiss-Made-red?style=for-the-badge" alt="Swiss Made" /> <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge" alt="Android" /> <img src="https://img.shields.io/badge/Approach-Offline--first-087E8B?style=for-the-badge" alt="Offline-first approach" /></p>

Nexus Edge AI is an Android application developed in Switzerland for intelligent intervention tracking and data capture. Designed for local and offline use, it advances a vision of sovereign, tailor-made software as an alternative to the exclusively SaaS model. It is a companion to the [Nexus AI platform](https://github.com/SwissAI-Labs/Nexus-IA).

**Status:** a working Android application in development. The developer has already carried out functional tests. On-site company trials, report transmission over the Bluetooth mesh network and synchronization still need to be verified. Certain biometric identification adjustments remain to be completed.

**For field teams:** intervention time tracking · voice notes and AI-assisted text · photos and documents · reports · offline-oriented use.

[Watch the demonstration](#offline-demonstration) · [Project status](#project-status-and-next-steps) · [Technical documents](#technical-documentation) · [Contact](#contact)

## Built for work in the field

Technicians often have to reconstruct an intervention from separate notes, photos and timesheets after leaving a site. Nexus Edge AI brings these elements into a single mobile workflow: identify the job, record what happens as work progresses, and assemble the information needed for a clear intervention report.

The interface is designed around practical field actions: selecting a task, starting a timer, dictating a note, attaching a photo and recording an unexpected event. The goal is to capture context when it is fresh and make it easier to communicate the work performed, the time spent and any follow-up required.

## Field workflows

- Track intervention and task time.
- Record voice notes, correct and translate text offline, subject to device and model availability.
- Analyse images and compare before-and-after photos.
- Generate an AI-written intervention report automatically when the intervention ends.

## Offline demonstration

See the application running in airplane mode in this device demonstration. The recording illustrates the interface and offline-oriented workflow; it is not an on-site company trial.

[<img src="Screenshot_20261204-152849.png" width="220" alt="Nexus Edge AI demonstration preview" />](Nexus-Edge-offline-demo.mp4)

**[▶ Watch the offline demonstration](Nexus-Edge-offline-demo.mp4)**

## Application previews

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

## Offline-first approach

The application is designed for situations where a technician cannot rely on a continuous connection. The demonstration above shows a field workflow with airplane mode enabled. Offline AI functions depend on the device and the models available on it; the demonstration should not be taken as proof that every integration or feature works offline in every configuration.

## Project status and next steps

- **Working application:** the developer reports that core functionality has already been tested; the demonstration above shows the app running on a device.
- **To verify:** report transmission over the Bluetooth mesh network and subsequent synchronization. These should be checked with representative devices and network conditions.
- **Field validation:** a future trial with a company, on a real site, will assess the workflow in operational conditions. Biometric identification adjustments also remain to be completed.

## Tailored deployment and development

Nexus Edge AI can be discussed as a basis for software adapted to an organisation's field work. Depending on requirements, future work could include company-specific intervention types, task lists and reporting templates; relevant languages and terminology; and connections to existing business tools. Deployment, integrations and data-handling choices would be defined and tested for each project. These adaptations are possibilities, not a claim that every integration is already available.

## Technical overview

A static review of an Android source snapshot dated 16 October 2026 identified SQLCipher, Android Keystore, AES-GCM, HTTPS and libsignal, alongside BLE, WireGuard configuration and Kyber pre-key components. Their presence alone does not establish end-to-end security or prove every feature works in every configuration. Field testing remains to be completed.

This repository contains [isolated Kotlin excerpts](extraits/), not the complete application or its interface source. Rights and licences for reused material should be checked before redistribution.

## Technical documentation

| Document | English | Français |
| --- | --- | --- |
| Technical white paper / Livre blanc | [English](Nexus_Edge_AI_Technical_White_Paper_EN.pdf) | [Français](Nexus_Edge_AI_Technical_White_Paper_FR_V2.pdf) |
| Technical presentation / Présentation technique | [English](NexusEdge-Technical-Presentation.pdf) | [Français](NexusEdge-Presentation-Technique.pdf) |
| Functional and technical presentation / Dossier fonctionnel et technique | [English](Nexus_Edge_AI_Technical_Presentation_EN_V1.pdf) | [Français](Nexus_Edge_IA_Dossier_Technique_FR.pdf) |

## Contact

**Amador Perez** · [Perezamador1234@gmail.com](mailto:Perezamador1234@gmail.com)

Interested in a field trial or an application adapted to your organisation? Contact Amador to discuss your needs, operating environment and the next steps for a company trial.
