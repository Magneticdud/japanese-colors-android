# Japanese Colors — Legacy (2014)

> **This branch is archived.** The active development is on [`main`](../../tree/main), which is a full Flutter rewrite.

Original Android app built in 2014 with Cordova 1.5.0 and vanilla JavaScript.
Published on Google Play under package `it.dandandin.colors`, version 1.3 (versionCode 6).

## What it was

A color quiz: a colored rectangle appears on screen, four buttons show Japanese words, tap the correct one.
Supported three modes: romaji, hiragana/katakana (kana), and kanji.
Detected device language (IT/EN) and showed localized UI accordingly.

## Stack

- Cordova 1.5.0 (PhoneGap-era hybrid app)
- bbUI.js (BlackBerry UI framework — yes, really)
- Vanilla JavaScript
- `localStorage` for streak persistence
- Min SDK: Android 2.1 (API 7)

## Colors (original 13)

赤い Akai · 緑 Midori · ピンク Pinku · 青い Aoi · 黄色い Kiiroi · 桃色 Momoiro ·
オレンジ Orenji · 水色 Mizuiro · 黒い Kuroi · 紫 Murasaki · 灰色 Haiiro · 茶色い Chairoi · 白い Shiroi

## Known issues (fixed in rewrite)

- CSS color names used instead of hex values (`"Yellow"`, `"Orange"`, `"Black"` etc.)
- `kana` field name misleading — katakana loanwords (Pink, Orange) stored there too
- `preparaquellosbagliato` / `preparaquellogiusto` — near-identical functions, DRY violation
- No feedback on wrong answer — user never sees the correct word
- 3 taps to reach first color (menu → mode select → game)
- No border on color board — white/black invisible on matching backgrounds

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
