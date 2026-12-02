# Security policy

## Scope
FLEXO OS is an early AOSP integration project. It is not yet a complete independently audited operating system or a supported physical-device ROM.

## Reporting
Do not publish exploit details or sensitive personal data in public issues. Report suspected vulnerabilities privately through GitHub's private vulnerability reporting feature when enabled.

## Security requirements
- Do not disable SELinux enforcement to make a feature work.
- Do not weaken Android application sandboxing or Verified Boot.
- Do not add hidden collection, telemetry, credential capture, or undisclosed network services.
- Do not request privileged permissions without a documented need and code review.
- Do not distribute unsigned or unverifiable system images as production releases.
- Track upstream Android security bulletins and patches.

## Device safety
Images built for the generic x86_64 emulator target are not phone firmware. Never flash them to a Realme, Pixel, or other physical device.
