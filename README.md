# Japanese Colors

A quiz app that teaches Japanese color words — their romaji, hiragana/katakana, and kanji.
Tap the correct Japanese word for the color shown. Build a streak. Learn 25 colors.

## Status

Work in progress. Flutter revamp of a [2014 Cordova app](../../tree/legacy).

## Tech stack

- Flutter 3.x
- Riverpod (state management)
- Hive (local persistence)
- go_router (navigation)
- Noto Sans JP (bundled, offline)
- Material Design 3

## Targets

| Platform | Status |
|----------|--------|
| Android | primary target |
| Web | same codebase (`flutter build web`) |
| iOS | future |

APK target: < 5 MB (arm64, `--split-per-abi --obfuscate`)

## Colors

25 Japanese colors, from basic (赤い Akai, 青い Aoi) to traditional (朱色 Shuiro, 藍色 Aiiro).

## Build

```bash
# Android
flutter build apk --release --split-per-abi --obfuscate --split-debug-info=symbols/

# Web
flutter build web --release --web-renderer html
```

## Project files

- `store-assets/` — Play Store icons, screenshots, and banner

## License

Copyright Magneticdud

Japanese Colors is free software. You may redistribute and modify the original
project code under the GNU General Public License as published by the Free
Software Foundation, either version 3 of the License or (at your option) any
later version. It is distributed without any warranty, including the implied
warranties of merchantability and fitness for a particular purpose.

SPDX-License-Identifier: GPL-3.0-or-later

See [LICENSE](LICENSE) for the full terms. Third-party materials retain their
own licenses and notices.
