![Nexus logo](nexus-logo.svg)

# Nexus Edge IA

### Swiss-developed, sovereign field intelligence

Nexus Edge IA is an Android application developed in Switzerland for intelligent intervention tracking and data capture. Designed for local and offline use, it advances a vision of sovereign, tailor-made software as an alternative to the exclusively SaaS model. It is a companion to the [Nexus IA platform](https://github.com/perezamador1234-art/Nexus-IA).

**Status:** a working application in development. Field trials and certain biometric identification adjustments remain to be completed.

## Field workflows

- Track intervention and task time.
- Record voice notes, correct and translate text offline, subject to device and model availability.
- Analyse images and compare before-and-after photos.
- Generate an AI-written intervention report automatically when the intervention ends.

## Application previews

### Intervention and time tracking
<img src="markup_17223.png" width="300" alt="Intervention overview" />  <img src="markup_17226.png" width="300" align="top" alt="Intervention time tracking" />

### Voice, correction and photo analysis
<img src="markup_17193.png" width="300" align="top" alt="Voice note and translation" /> <img src="markup_17194.png" width="300" alt="Photo analysis" />

### Report automatically generated and written with AI at the end of the intervention

**Example of an AI-generated report: report details, beginning and end of the summary**

<img src="Screenshot_20261203-220032.png" width="300" align="top" alt="Report context" /> <img src="Screenshot_20261203-220105.png" width="300" align="top" alt="Beginning of generated summary" /> <img src="Screenshot_20261203-220117.png" width="300" align="top" alt="End of generated summary" />

**Examples of notes recorded during the intervention**

<img src="Screenshot_20261203-220038.png" width="300" alt="Work, materials and unexpected events" /> <img src="Screenshot_20261203-220042.png" width="300" alt="Safety and intervention notes" />

## Technical overview

A static review of an Android source snapshot dated 16 October 2026 identified SQLCipher, Android Keystore, AES-GCM, HTTPS and libsignal, alongside BLE, WireGuard configuration and Kyber pre-key components. Their presence alone does not establish end-to-end security or prove every feature works in every configuration. Field testing remains to be completed.

This repository contains [isolated Kotlin excerpts](extraits/), not the complete application or its interface source. Rights and licences for reused material should be checked before redistribution.

## Presentations

- [Technical presentation in English](NexusEdge-Technical-Presentation.pdf)
- [Technical presentation in French](NexusEdge-Presentation-Technique.pdf)

## Contact

**Amador Perez** · [Perezamador1234@gmail.com](mailto:Perezamador1234@gmail.com)

Open to discussions with companies interested in custom industrial software and AI.
