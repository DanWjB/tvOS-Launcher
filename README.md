# tvOS Launcher (fork)

A fork of [techgenius1/tvOS-Launcher](https://github.com/techgenius1/tvOS-Launcher) (Apache-2.0), being
simplified and reworked to look and behave more like Apple's tvOS home screen.

## Differences from upstream

- The in-app updater is disabled. It never contacts or installs from upstream releases.
- Presentation mode and its on-TV web admin server are removed.
- The home-screen widget dashboard (news, prayer times, cinema, notes, Bible verse, etc.) is removed.
  `HomeDashboard.java` is a no-op stub kept only so the home screens compile.
- The setup wizard, the news feed, the in-app updater (and its file provider) and the trailer player are removed. A fresh install goes straight to the Home screen and asks Android for the Home role.
- Multiple profiles, the profile picker, Profile PIN and App Lock are removed. There is one built-in user; `Profiles.java` keeps only that user's storage namespace, and `PinLock.java` is a no-op stub.
- The Updates settings page is removed, and about 12,000 unused string entries (from removed features) are pruned from the language files.
- Releases are signed with this fork's own key, so they do not update over upstream builds.

- CleanYourTv (the on-TV debloater that downloads and runs a third-party archive, and can disable your stock launcher) is removed. The Home button is handled by the Accessibility Home-button fix instead.

Still present from upstream and slated for review: Button Mapper, Recent Apps, App Lock/profiles, and the multi-language UI.

## Build

```bash
bash build.sh        # needs a JDK 17+, Android SDK build-tools 34.0.0 and platform android-34
adb connect <tv-ip>:5555
adb install -r build/tvos-home.apk
```

Without `RELEASE_KEYSTORE` set, `build.sh` signs with a local `debug.keystore` it creates on first use.
See `docs/` for upstream's architecture and install notes.

License: Apache-2.0 (see `LICENSE` and `NOTICE`).
