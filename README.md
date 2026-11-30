# ASTROLOG

ASTROLOG is an Android launcher project for Minecraft: Java Edition, with a purple galaxy identity and CherryMC server branding.

## Java Edition engine build

The repository now includes a manual GitHub Actions workflow that builds the Android Java launcher engine from [AngelAuraMC/Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android) (branch `v3_openjdk`) and changes the Android app label to **ASTROLOG**.

To build the engine APK:

1. Open the **Actions** tab in this repository.
2. Select **Build ASTROLOG Java Engine APK**.
3. Press **Run workflow**.
4. Wait for the workflow to finish successfully.
5. Open the run and download **ASTROLOG-Java-Engine-debug**.

This is an engine integration milestone, not yet the finished custom ASTROLOG launcher interface. The APK currently uses the upstream Amethyst launcher interface with the ASTROLOG app label. The custom purple CS Launcher-inspired home screen, CherryMC in-app panel, and Modrinth experience still need to be integrated into the engine rather than presented as disconnected demo controls.

## Engine capabilities

Amethyst is an Android Minecraft: Java Edition launcher based on Boardwalk and PojavLauncher. Its upstream project documents support for a wide range of Minecraft versions, Java runtimes, touch controls, OpenGL rendering, and Forge/Fabric. See the [upstream README](https://github.com/AngelAuraMC/Amethyst-Android/tree/v3_openjdk) for the current supported versions and build requirements.

## CherryMC

- Server: **CherryMC**
- Address: `cherrymc.online`
- Type: Lifestyle SMP

## Licensing and attribution

The Java launcher engine is based on Amethyst, licensed under **GNU LGPL v3**. The build workflow also publishes the upstream license as a separate artifact. Review the upstream license and dependency notices before redistributing modified APKs. ASTROLOG branding and custom UI work are separate from the upstream engine.

## Existing UI project

The original native Android / Kotlin / Jetpack Compose ASTROLOG UI remains in the repository. Its UI controls should not be mistaken for a working Minecraft runtime until they are connected to the engine.
