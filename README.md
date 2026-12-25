# Auto Fish (Fabric, Minecraft 26.4.1)

Keys: **G** toggles the mod, **H** opens the menu. Both can be changed in Options > Controls.

## Build with GitHub Actions (no tools needed on your PC)
1. Unzip the project.
2. On github.com, click **+ > New repository**, name it `autofish`, and create it.
3. Click **uploading an existing file**. Drag in `src`, `build.gradle`, `settings.gradle`, `gradle.properties` and `README.md` (the items inside the folder, not the folder itself). Commit.
4. The `.github` folder is hidden and often gets skipped, so add it by hand: **Add file > Create new file**, type `.github/workflows/build.yml` as the name, paste the contents of that file, and commit.
5. Open the **Actions** tab and click the latest **Build mod** run (or **Build mod > Run workflow**).
6. When it shows a green tick, download **autofish-jar** under **Artifacts** and unzip it.

If the run fails, open the red step and copy the first lines containing `error:`.

## Install
1. Install Fabric Loader 0.20.1 or newer for Minecraft 26.4.1 from https://fabricmc.net/use/
2. Put `autofish-1.0.0.jar` and Fabric API (0.170.1+26.4.1 or newer) in your `.minecraft/mods` folder.
3. Start the Fabric profile, hold a fishing rod, cast once, and press **G**.

## Note
Many servers ban auto fishing, random delays included. Use it in single player or where the rules allow it.
