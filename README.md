![Nexus logo](nexus-logo.svg)

# Nexus Edge AI

### Intelligent field data capture, built for offline work

Nexus Edge AI is an Android application developed around a real field need: capturing intervention time and turning observations into structured information. It combines voice, images and on-device AI as an application envisioned within the wider [Nexus IA](https://github.com/perezamador1234-art/Nexus-IA) ecosystem.

**Status:** a working application in development. Field trials and certain biometric identification adjustments remain to be completed.

## Field workflows

- Intervention and task time tracking.
- Voice notes and automatically generated intervention reports.
- Offline text correction and translation, with availability depending on the device and installed models.
- Image recognition and before-and-after comparison.
- Structured records for work performed, supplies, unexpected events and safety.

## Application previews

### Interventions and time tracking
<img src="markup_17192.png" width="300" alt="Intervention screen" /> <img src="markup_17200.png" width="300" alt="Time tracking" />

### Voice, correction and photo analysis
<img src="markup_17193.png" width="300" alt="Voice note, correction and translation" /> <img src="markup_17194.png" width="300" alt="AI photo analysis options" />

### Example intervention report
<img src="Screenshot_20261203-220032.png" width="300" alt="Example report context" /> <img src="Screenshot_20261203-220105.png" width="300" alt="Example generated summary" />

## Technical overview

A static review of an Android source snapshot dated 16 October 2026 identified SQLCipher, Android Keystore, AES-GCM, HTTPS and libsignal, alongside BLE, WireGuard configuration and Kyber pre-key components. Their presence alone does not establish end-to-end security or prove every feature works in every configuration. Field testing remains to be completed.

This repository contains [isolated Kotlin excerpts](extraits/), not the complete application or its interface source. Rights and licences for reused material should be checked before redistribution.

## Presentations

- [Technical presentation in English](NexusEdge-Technical-Presentation.pdf)
- [Technical presentation in French](NexusEdge-Presentation-Technique.pdf)

## Contact

**Amador Perez** · [Perezamador1234@gmail.com](mailto:Perezamador1234@gmail.com)

Open to discussions with companies interested in custom industrial software and AI.
