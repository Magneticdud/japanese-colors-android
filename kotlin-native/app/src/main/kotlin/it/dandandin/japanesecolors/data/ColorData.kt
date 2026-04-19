package it.dandandin.japanesecolors.data

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

data class ColorEntry(
    val hex: String,
    val romaji: String,
    val reading: String,
    val kanji: String,
    val isMetallic: Boolean = false,
)

fun ColorEntry.toColor(): Color = Color(android.graphics.Color.parseColor(hex))

fun ColorEntry.metallicBrush(): Brush? {
    if (!isMetallic) return null
    val base = toColor()
    return Brush.linearGradient(
        colorStops = arrayOf(
            0f    to lerp(base, Color.Black, 0.30f),
            0.25f to lerp(base, Color.White, 0.55f),
            0.5f  to lerp(base, Color.Black, 0.15f),
            0.75f to lerp(base, Color.White, 0.40f),
            1f    to lerp(base, Color.Black, 0.30f),
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )
}

val colorsData: List<ColorEntry> = listOf(
    ColorEntry(hex = "#FF0000", romaji = "Akai",        reading = "あかい",       kanji = "赤い"),
    ColorEntry(hex = "#008000", romaji = "Midori",      reading = "みどり",       kanji = "緑"),
    ColorEntry(hex = "#FF1493", romaji = "Pinku",       reading = "ピンク",       kanji = "ピンク"),
    ColorEntry(hex = "#0000FF", romaji = "Aoi",         reading = "あおい",       kanji = "青い"),
    ColorEntry(hex = "#FFFF00", romaji = "Kiiroi",      reading = "きいろい",     kanji = "黄色い"),
    ColorEntry(hex = "#FFDAB9", romaji = "Momoiro",     reading = "ももいろ",     kanji = "桃色"),
    ColorEntry(hex = "#FFA500", romaji = "Orenji",      reading = "オレンジ",     kanji = "オレンジ"),
    ColorEntry(hex = "#6495ED", romaji = "Mizuiro",     reading = "みずいろ",     kanji = "水色"),
    ColorEntry(hex = "#000000", romaji = "Kuroi",       reading = "くろい",       kanji = "黒い"),
    ColorEntry(hex = "#8A2BE2", romaji = "Murasaki",    reading = "むらさき",     kanji = "紫"),
    ColorEntry(hex = "#808080", romaji = "Haiiro",      reading = "はいいろ",     kanji = "灰色"),
    ColorEntry(hex = "#8B4513", romaji = "Chairoi",     reading = "ちゃいろい",   kanji = "茶色い"),
    ColorEntry(hex = "#FFFFFF", romaji = "Shiroi",      reading = "しろい",       kanji = "白い"),
    ColorEntry(hex = "#FFD700", romaji = "Kin'iro",     reading = "きんいろ",     kanji = "金色", isMetallic = true),
    ColorEntry(hex = "#A8A9AD", romaji = "Giniro",      reading = "ぎんいろ",     kanji = "銀色", isMetallic = true),
    ColorEntry(hex = "#9ACD32", romaji = "Kimidori",    reading = "きみどり",     kanji = "黄緑"),
    ColorEntry(hex = "#008B8B", romaji = "Aomidori",    reading = "あおみどり",   kanji = "青緑"),
    ColorEntry(hex = "#967BB6", romaji = "Usumurasaki", reading = "うすむらさき", kanji = "薄紫"),
)
