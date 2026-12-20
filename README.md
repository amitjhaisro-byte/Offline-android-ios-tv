# Offline AirTV

**Project author:** Amit Jha, Nepal

Offline AirTV is a research and Android prototype exploring how a smartphone could receive free-to-air television broadcasts without relying on an internet connection.

## Important hardware note

An antenna by itself cannot receive and decode digital television. A compatible TV tuner/demodulator must be present in the phone or attached as supported hardware, with suitable drivers and decoding software. A phone's FM radio circuitry or wired-headset antenna does not automatically support DVB-T2 or other digital TV standards.

## Project contents

- `OfflineAirTV_Android_ChatGPT_Integration.zip` — Android starter project and optional Node.js chat-backend example.
- `OfflineAirTV_Android_Project.zip` — basic Android starter project.
- `Offline_AirTV_Prototype.html` — browser-based concept demonstration.

## Status and limitations

This repository contains prototypes and starter code, not a production-ready TV receiver. The receiver backend is a placeholder until compatible tuner hardware, its SDK/driver, broadcast-standard support, and local frequency/channel configuration are supplied and tested. The optional ChatGPT feature requires an internet connection and a separately deployed backend; it is not part of offline TV reception.

## Build

Extract an Android ZIP and open its project folder in Android Studio. Follow the included README and configure the Android Gradle Plugin/SDK versions required by your installation.

## License

No license has been assigned yet. All rights remain with the project author unless a license is added.