# SWI Universal Dashboard

**Structured Workflow Intelligence (SWI) - Android Dashboard**

An Android application project for SWI governance, diagnostics, and workflow visibility.

## Application configuration

| Property | Value |
|---|---|
| Application ID | org.swi.universal |
| Version | 0.1.0 |
| Version code | 1 |
| Minimum SDK | 26 |
| Compile SDK | 35 |
| Target SDK | 35 |
| Android Gradle Plugin | 8.7.3 |
| Kotlin plugin | 2.0.21 |

## Components

- MainActivity: exported launcher activity.
- DiagnosisActivity: non-exported diagnosis activity.
- BootReceiver: non-exported boot and package replacement receiver.
- Diagnostics: diagnostic implementation.

## Build

Debug APK command:

    gradle --no-daemon --stacktrace assembleDebug

Expected output: app/build/outputs/apk/debug/app-debug.apk

GitHub Actions verifies the APK, calculates SHA-256, and uploads the debug artifact with 14-day retention.

## Governance invariants

    DATA != EVIDENCE != ADMISSION != AUTHORIZATION != ACTION
    UNKNOWN != FALSE
    MATCH != PERMIT != EXECUTE
    TESTED != PROVEN
    PROVEN != SEALED
    SEALED != PRODUCTION_AUTHORIZED
    CI_GREEN != SWI_AUTHORIZED

- Firefly discovers, communicates, and routes. It does not authorize.
- JOE owns human authority checks for sensitive actions.
- The Kernel enforces permitted workflow transitions.
- Sentinel reports observations and evidence.

A QR scan is not identity authentication or authorization. One-time QR redemption requires atomic authority-side consumption.

Boot diagnosis must not block Android startup. The dashboard must not automatically launch after boot.

## Historical continuity evidence

The continuity report dated 16 December 2026 records:

- Source status: PREPARED
- APK status: NOT BUILT
- QR implementation: NOT IMPLEMENTED
- Sentinel verification: CHAIN_VALID | Events: 5
- Production authorization: NO

These values describe the historical report, not necessarily the current build state.

## Authorization

A successful CI build does not grant production authorization.

**Production authorization: NO unless separately established through the applicable SWI governance process.**
