<p align="center">
  <img src="store-assets/icon512.png" width="128" height="128" alt="Japanese Colors app icon">
</p>

<h1 align="center">Japanese Colors</h1>

<p align="center">
  Match each color to its Japanese name, listen to the pronunciation and build a streak.
</p>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=it.dandandin.colors"><img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" width="200" alt="Get it on Google Play"></a>
</p>

Japanese Colors first appeared in 2012. [Watch the original trailer on YouTube](https://www.youtube.com/watch?v=YiorTWDFdW0) to see how the quiz looked back then.

Google Play and the Google Play logo are trademarks of Google LLC.

## Tech stack

| | |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| State | ViewModel + StateFlow |
| Navigation | Navigation Compose |
| Persistence | DataStore Preferences |
| Theme | Material You (dynamic colors on Android 12+) |
| Min SDK | 23 (Android 6) |
| Target SDK | 36 |

## Architecture

```
it.dandandin.colors/
├── MainActivity.kt              ← NavHost + DataStore setup
├── data/
│   ├── ColorData.kt             ← ColorEntry model + 18 colors + toColor() + metallicBrush()
│   └── GameMode.kt              ← enum: Romaji / Hiragana / Katakana / Kanji
└── ui/
    ├── GameViewModel.kt         ← StateFlow game state + DataStore persistence
    ├── theme/Theme.kt           ← JapaneseColorsTheme (Material You)
    └── screens/
        ├── HomeScreen.kt
        ├── GameScreen.kt        ← ColorBoard + AnswerButton + ModeChips
        └── HowToScreen.kt
```

## Game logic

- 18 colors in the dataset (13 base + 5 additional)
- Each round: pick a color avoiding the last 4 shown, generate 4 answer choices
- Correct tap: streak +1, correct answer marked with a green check for 450 ms
- Wrong tap: streak resets to 0, selected answer marked with a red cross and correct answer marked with a green check for 1 second
- Streak and mode persist across sessions via DataStore

## Colors dataset

18 colors in 4 difficulty clusters:

| Romaji | Reading | Kanji | Hex |
|--------|---------|-------|-----|
| Akai | あかい | 赤い | #FF0000 |
| Midori | みどり | 緑 | #008000 |
| Pinku | ピンク | ピンク | #FF1493 |
| Aoi | あおい | 青い | #0000FF |
| Kiiroi | きいろい | 黄色い | #FFFF00 |
| Momoiro | ももいろ | 桃色 | #FFDAB9 |
| Orenji | オレンジ | オレンジ | #FFA500 |
| Mizuiro | みずいろ | 水色 | #6495ED |
| Kuroi | くろい | 黒い | #000000 |
| Murasaki | むらさき | 紫 | #8A2BE2 |
| Haiiro | はいいろ | 灰色 | #808080 |
| Chairoi | ちゃいろい | 茶色い | #8B4513 |
| Shiroi | しろい | 白い | #FFFFFF |
| Kin'iro ✦ | きんいろ | 金色 | #FFD700 |
| Giniro ✦ | ぎんいろ | 銀色 | #A8A9AD |
| Kimidori | きみどり | 黄緑 | #9ACD32 |
| Aomidori | あおみどり | 青緑 | #008B8B |
| Usumurasaki | うすむらさき | 薄紫 | #967BB6 |

✦ Metallic gradient effect (diagonal shimmer)

## Build

Open in Android Studio and run. Uses AGP 9.5.1 + Gradle 9.6.0.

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
