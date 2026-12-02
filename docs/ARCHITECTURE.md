# FLEXO OS architecture

## Platform base
FLEXO is integrated as a product layer on Android Open Source Project (AOSP). The initial target is the generic x86_64 emulator. Upstream AOSP supplies the Android framework, runtime, core services, kernel integration for the target, SELinux policy, app sandbox, and Verified Boot mechanisms.

FLEXO-specific product configuration lives under `aosp/vendor/flexo` and is copied into an AOSP checkout by the build script.

## Initial components

### Product configuration
Defines FLEXO product identity and inherits the upstream AOSP x86_64 product. It does not replace the Android framework or claim new kernel-level protections.

### Flexo Settings
A small system-integrated app that opens Android's existing Security, Privacy, and App management settings. It does not silently change protected settings or bypass platform permission checks.

## Security model
The initial baseline inherits platform controls rather than reimplementing them:
- Android app UID isolation and sandboxing;
- SELinux mandatory access control;
- Android runtime permission model and AppOps;
- Verified Boot and signed system partitions where supported by the target;
- upstream Android security updates.

A control is not a FLEXO security feature merely because it appears in a UI. Future custom controls must be backed by platform enforcement and tests.

## Future platform work
1. Add a privacy dashboard backed by actual platform APIs.
2. Add auditable permission and sensor indicators using supported framework hooks.
3. Define reproducible signing and OTA update infrastructure.
4. Integrate and test memory-safety hardening available in the selected AOSP branch and target.
5. Add device-specific targets only when device trees, kernel sources, vendor interfaces, bootloader requirements, and hardware tests are available.

## Device support
The first target is `flexo_x86_64-userdebug` for emulator development. There is currently no supported physical phone target. Realme C71 support must not be claimed until its exact device codename, kernel source, vendor components, partition layout, bootloader unlock path, and successful boot/test evidence are established.
