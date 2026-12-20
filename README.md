# Offline AirTV

**Project author:** Amit Jha, Nepal

Offline AirTV is a research project and Android software scaffold exploring how a smartphone could receive free-to-air television broadcasts without an internet connection.

## Repository contents

- [Android app source](android/) — Gradle project, Android UI, receiver interface, and chat screen.
- [Android build and hardware guide](android/README.md).
- [Optional Node.js chat backend](server/) — internet-dependent assistant endpoint.

## Important hardware note

An antenna by itself cannot receive and decode digital television. A compatible TV tuner/demodulator must be present in the phone or attached as supported hardware, with suitable drivers and decoding software. A phone's FM radio circuitry or wired-headset antenna does not automatically support DVB-T2 or other digital TV standards.

## Project status

This repository contains a prototype and starter code, not a production-ready TV receiver. The receiver backend is a placeholder and intentionally reports no channels until compatible tuner hardware, its SDK/driver, broadcast-standard support, and local frequency/channel configuration are supplied and tested.

The optional ChatGPT feature requires an internet connection and a separately deployed backend. It is independent of offline TV reception and has not been deployed or tested against a live API account.

## Build

Open the `android/` directory in Android Studio, allow Gradle sync, and build the `app` module. See [android/README.md](android/README.md) for details.

## iOS status

No iOS application source is included yet. The current implementation is an Android starter project.

## License

No license has been assigned yet. All rights remain with the project author unless a license is added.
