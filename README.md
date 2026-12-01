# ASTROLOG

ASTROLOG is an Android launcher project for Minecraft: Java Edition, with its own purple galaxy identity and CherryMC server branding.

## Integrated Java launcher build

The repository includes a custom ASTROLOG home activity integrated with the Amethyst Android Java launcher engine. The integration build is defined in [java-engine.yml](.github/workflows/java-engine.yml).

To build the integrated APK:

1. Open the **Actions** tab.
2. Select **Build ASTROLOG Integrated Java Launcher**.
3. Press **Run workflow** (or wait for a push-triggered build).
4. Download the **ASTROLOG-INTEGRATED-debug** artifact from a successful run.

The custom home screen is intended to be the entry screen; the actual Minecraft runtime is supplied by the integrated engine. The upstream engine's own game screens may still appear for account setup, version installation, and gameplay configuration until those workflows are replaced with native ASTROLOG screens.

## Current integration status

- **Custom ASTROLOG branding and home screen:** integrated into the Java-engine build.
- **Minecraft Java runtime:** provided by the upstream engine integration; actual device compatibility and launch still require APK testing.
- **CherryMC panel:** branded information and server address `cherrymc.online`.
- **Modrinth:** browse links are present; direct in-launcher downloads and profile installation are not yet implemented.
- **Microsoft authentication:** upstream engine account flow is available; a fully custom ASTROLOG sign-in flow is not yet implemented.
- **Version manager:** upstream engine support is available; a fully custom ASTROLOG version-management screen is not yet implemented.
- **Shaders and resource packs:** not yet wired into a custom in-app installer.

Do not treat the standalone Compose preview APK as a functioning Minecraft launcher. Use the **integrated Java launcher** workflow for the engine build.

## Engine and licensing

The Java launcher engine is based on [AngelAuraMC/Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android), under the GNU LGPL v3. Preserve its license and notices when redistributing modified builds. ASTROLOG branding and custom UI are separate project work.

## CherryMC

- Server: **CherryMC**
- Address: `cherrymc.online`
- Type: Lifestyle SMP
