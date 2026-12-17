# Michael Scharf Window Title

An IntelliJ plugin for people who keep several worktrees of one repository open.

- **Window title:** the first line of `.idea/window-title` becomes the whole window title,
  whatever file is open. Without that file, IntelliJ's own title stays. A change to the
  file shows at once.
- **Terminal:** new terminals start in the project folder. IntelliJ otherwise guesses a
  content root, and with a second root it may pick that one.

Something else writes `.idea/window-title`, for example a Claude Code hook that puts the
session name there.

## Install

1. Settings > Plugins > gear > Manage Plugin Repositories, add
   `https://raw.githubusercontent.com/scharf/intellij-window-title/main/updatePlugins.xml`.
2. Install "Michael Scharf Window Title" from the Marketplace tab, or download `window-title.jar` from the
   [releases](https://github.com/scharf/intellij-window-title/releases) and use
   "Install Plugin from Disk".
3. Restart IntelliJ: the plugin replaces a platform service, so it cannot load without one.

## Build

`make` compiles against the installed IntelliJ (`IDE=...` to point elsewhere) with the JDK
it ships, and writes `build/window-title.jar` and `updatePlugins.xml`. To release, raise
`<version>` in `resources/META-INF/plugin.xml`, run `make`, commit and push
`updatePlugins.xml`, then `make release`.
