# وصلة (Wasla)

تطبيق أندرويد للعب ألعاب الكمبيوتر وستيم والبلاي ستيشن من الموبايل.
An Android app for playing PC, Steam and PlayStation games on your phone.

## المصدر والرخص / Source and licences

- `app/`: [Moonlight for Android](https://github.com/moonlight-stream/moonlight-android) (commit 4a73faf), GPL-3.0, see `LICENSE.txt`. The PC needs [Sunshine](https://github.com/LizardByte/Sunshine).
- `ps/`: [Momiji](https://github.com/yazanj082/momiji) (commit bcd9cde), built on chiaki-ng, AGPL-3.0, see `ps/COPYING`.
- `common/`: shared home and settings screens.

Changes from upstream (December 2026): new home screen and design, Arabic and English, light and dark themes, on-screen controller styles, and the PlayStation part built into the same app.

Not affiliated with Sony, Valve, NVIDIA or the upstream projects.

## Build

    ./gradlew :app:assembleNonRootDebug
