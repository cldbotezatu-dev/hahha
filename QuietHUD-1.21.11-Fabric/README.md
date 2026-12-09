# Quiet HUD — Minecraft 1.21.11 / Fabric

Client-side Fabric mod source project, prepared for building into a Modrinth-installable JAR.

## Features
- **Hide selected slot** — hides the selected hotbar slot highlight while leaving the hotbar and items visible.
- **Hide held item name** — hides the item-name popup above the hotbar.
- Separate ON/OFF buttons in Mod Menu; no keybinds.

## Compatibility target
- Minecraft **1.21.11**
- Fabric Loader **0.19.5+**
- Java **21**
- Mod Menu **17.0.1+** (optional, required to open the settings screen)
- Client-side only; do not install on a dedicated server.

## Build the JAR

This ZIP is a source project, not the finished mod JAR. To build it locally, install JDK 21 and Gradle 9.2.1, open a terminal in this folder, and run:

```bash
gradle build
```

The resulting JAR will be in `build/libs/`.

### Build automatically with GitHub Actions

1. Create a GitHub repository and upload the contents of this folder.
2. Open the repository's **Actions** tab.
3. Run **Build Quiet HUD** (or push to the `main` branch).
4. Open the completed workflow run and download the `QuietHUD-Minecraft-1.21.11-Fabric` artifact.
5. Inside the downloaded artifact is the `.jar` file.

## Install in Modrinth App

1. Open your Minecraft 1.21.11 Fabric instance.
2. Open the instance's folder and place the built `.jar` in its `mods` folder.
3. Launch the instance. Install Mod Menu 17.0.1+ if you want the in-game settings screen.
4. Open **Mods → Quiet HUD → Configure** to toggle each feature.

The mod does not require Aurora or Fusion. Test it in a duplicated instance first.
