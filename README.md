# FLEXO OS

<p align="center">
  <a href="https://shiva-technologies-group.vercel.app/"><img src="https://img.shields.io/badge/Explore%20STG-Official%20Website-C9A96E?style=for-the-badge&labelColor=111111" alt="Explore Shiva Technologies Group" /></a>
</p>

FLEXO OS is an AOSP-based Android platform project focused on privacy-respecting defaults, clear permission controls, a minimal system experience, and reproducible builds. It is independent of Flexo-Ai.

## Initial source baseline

This repository contains an Android 16 AOSP integration layer, a generic x86_64 emulator product definition, a minimal system-integrated Flexo Settings app, build scripts, and source validation.

**This is not yet a completed or flashable phone ROM.** The first declared target is the AOSP x86_64 emulator. No Realme C71 device tree, kernel, vendor blobs, boot image, or verified flashing package is included. Do not flash these sources or any resulting emulator image to a physical phone.

## Build requirements

AOSP requires a supported 64-bit Linux environment, substantial free disk space (typically hundreds of GB for checkout and build), RAM, and the Android build toolchain. A phone-only environment is not suitable for building the complete OS.

## Build

```bash
git clone https://github.com/puttishiva147/Flexo-OS.git
cd Flexo-OS
bash scripts/build-aosp.sh
```

The script syncs the Android 16 AOSP manifest, installs the FLEXO product files into the checkout, selects `flexo_x86_64-userdebug`, and builds the emulator system image. Set `AOSP_DIR` to select a checkout directory and `BUILD_JOBS` to control parallelism.

## Security principles

FLEXO builds on Android's existing security architecture; it does not claim protections that have not been implemented and tested:
- preserve SELinux enforcing and Verified Boot integration from the platform;
- keep app sandboxing and permission enforcement enabled;
- avoid privileged permissions unless a reviewed platform feature requires them;
- make privacy controls discoverable;
- do not bundle Google Play or proprietary Google components by default;
- require signed, verifiable release artifacts before distribution.

See [SECURITY.md](SECURITY.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), and [docs/ROADMAP.md](docs/ROADMAP.md).

## License

Project-specific files are licensed under Apache-2.0. AOSP components retain their respective upstream licenses. See [LICENSE](LICENSE).

---

<div align="center">
  <img src="STG-logo.svg" alt="Shiva Technologies Group (STG) official wordmark" width="240" />
  <p><strong>Developed &amp; Maintained by Shiva Technologies Group (STG)</strong></p>
  <p>This project is part of the STG product portfolio. Its product identity, technical scope, licence, and third-party attributions remain as documented above.</p>
</div>


## Repository standards
[Contributing guidelines](CONTRIBUTING.md) · [Security policy](SECURITY.md)
