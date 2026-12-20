# Offline AirTV Android scaffold

**Project author:** Amit Jha, Nepal

## Build the Android app
1. Install Android Studio and a compatible JDK.
2. Open this `android/` directory in Android Studio.
3. Allow Gradle sync to download the Android Gradle Plugin and dependencies.
4. Build and run the `app` module on an Android device or emulator.

## What is implemented
- A basic Android interface for Offline AirTV.
- A receiver-backend interface and an unconfigured placeholder implementation.
- A chat screen that can call a separately deployed HTTPS backend.

## What is not implemented
This project does not yet receive or decode broadcast television. The placeholder backend intentionally returns no channels. An antenna or earphone cable alone cannot tune, demodulate, or decode digital television.

A working receiver needs compatible RF tuner hardware, a digital-TV demodulator for the local broadcast standard, a driver/SDK exposed to Android, and a transport-stream/video playback path. If those functions are integrated into the phone, an external tuner accessory may not be needed, but the tuner and demodulator functions must still exist.

The 470–700 MHz range and 8 MHz step shown in the starter UI are illustrative only. Confirm the local broadcast plan and the selected chipset's supported range before using them.

## Chat backend
The Android chat screen is optional and requires internet access. Deploy the `server/` directory to an HTTPS Node.js host, set `OPENAI_API_KEY` and `OPENAI_MODEL` as server-side environment variables, then replace the placeholder URL in `ChatActivity.kt` with your endpoint. Never store an API key in Android source code or the APK.

This is a starter example, not a production-hardened service. Add authentication, rate limiting, monitoring, and usage controls before public deployment. API usage may incur charges.

## Hardware integration
Implement `ReceiverBackend` in `app/src/main/java/com/amitjha/offlineairtv/ReceiverBackend.kt` using the selected tuner vendor's SDK, USB driver, JNI/native library, or custom device interface. Only report a service after validating a real digital-TV multiplex and its service information.

Required design details include tuner/demodulator part numbers, phone interface (USB/I2C/SPI/etc.), Android driver/SDK, broadcast standard, channel bandwidth, and decoder/transport-stream output format.
