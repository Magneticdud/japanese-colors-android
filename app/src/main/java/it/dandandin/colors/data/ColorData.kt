package it.dandandin.colors.data

import androidx.annotation.RawRes
import it.dandandin.colors.R
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

data class ColorEntry(
    val hex: String,
    val romaji: String,
    val reading: String,
    /** Scrittura con kanji; la lettura di ogni kanji va tra quadre: "赤[あか]い". */
    val ruby: String,
    @RawRes val audioRes: Int,
    val isMetallic: Boolean = false,
) {
    /** Scrittura senza letture, es. "赤い". */
    val kanji: String get() = furigana.joinToString("") { it.base }

    /** Segmenti della scrittura, ognuno con la sua lettura (null se è già kana). */
    val furigana: List<RubySegment> by lazy { parseRuby(ruby) }
}

data class RubySegment(val base: String, val reading: String?)

// Intervalli Han espliciti (々, Estensione A, Ideogrammi unificati): \p{IsHan} manda
// in crash l'ICU di Android 7 e precedenti (PatternSyntaxException all'avvio).
private val RUBY_REGEX = Regex("""([々㐀-䶿一-鿿]+)\[([^\]]+)\]""")

fun parseRuby(text: String): List<RubySegment> {
    val out = mutableListOf<RubySegment>()
    var last = 0
    for (m in RUBY_REGEX.findAll(text)) {
        if (m.range.first > last) out += RubySegment(text.substring(last, m.range.first), null)
        out += RubySegment(m.groupValues[1], m.groupValues[2])
        last = m.range.last + 1
    }
    if (last < text.length) out += RubySegment(text.substring(last), null)
    return out
}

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
    ColorEntry(hex = "#FF0000", romaji = "Akai",        reading = "あかい",       ruby = "赤[あか]い", audioRes = R.raw.color_akai),
    ColorEntry(hex = "#008000", romaji = "Midori",      reading = "みどり",       ruby = "緑[みどり]", audioRes = R.raw.color_midori),
    ColorEntry(hex = "#FF1493", romaji = "Pinku",       reading = "ピンク",       ruby = "ピンク", audioRes = R.raw.color_pinku),
    ColorEntry(hex = "#0000FF", romaji = "Aoi",         reading = "あおい",       ruby = "青[あお]い", audioRes = R.raw.color_aoi),
    ColorEntry(hex = "#FFFF00", romaji = "Kiiroi",      reading = "きいろい",     ruby = "黄[き]色[いろ]い", audioRes = R.raw.color_kiiroi),
    ColorEntry(hex = "#FFDAB9", romaji = "Momoiro",     reading = "ももいろ",     ruby = "桃[もも]色[いろ]", audioRes = R.raw.color_momoiro),
    ColorEntry(hex = "#FFA500", romaji = "Orenji",      reading = "オレンジ",     ruby = "オレンジ", audioRes = R.raw.color_orenji),
    ColorEntry(hex = "#6495ED", romaji = "Mizuiro",     reading = "みずいろ",     ruby = "水[みず]色[いろ]", audioRes = R.raw.color_mizuiro),
    ColorEntry(hex = "#000000", romaji = "Kuroi",       reading = "くろい",       ruby = "黒[くろ]い", audioRes = R.raw.color_kuroi),
    ColorEntry(hex = "#8A2BE2", romaji = "Murasaki",    reading = "むらさき",     ruby = "紫[むらさき]", audioRes = R.raw.color_murasaki),
    ColorEntry(hex = "#808080", romaji = "Haiiro",      reading = "はいいろ",     ruby = "灰[はい]色[いろ]", audioRes = R.raw.color_haiiro),
    ColorEntry(hex = "#8B4513", romaji = "Chairoi",     reading = "ちゃいろい",   ruby = "茶[ちゃ]色[いろ]い", audioRes = R.raw.color_chairoi),
    ColorEntry(hex = "#FFFFFF", romaji = "Shiroi",      reading = "しろい",       ruby = "白[しろ]い", audioRes = R.raw.color_shiroi),
    ColorEntry(hex = "#FFD700", romaji = "Kin'iro",     reading = "きんいろ",     ruby = "金[きん]色[いろ]", audioRes = R.raw.color_kiniro, isMetallic = true),
    ColorEntry(hex = "#A8A9AD", romaji = "Giniro",      reading = "ぎんいろ",     ruby = "銀[ぎん]色[いろ]", audioRes = R.raw.color_giniro, isMetallic = true),
    ColorEntry(hex = "#9ACD32", romaji = "Kimidori",    reading = "きみどり",     ruby = "黄[き]緑[みどり]", audioRes = R.raw.color_kimidori),
    ColorEntry(hex = "#008B8B", romaji = "Aomidori",    reading = "あおみどり",   ruby = "青[あお]緑[みどり]", audioRes = R.raw.color_aomidori),
    ColorEntry(hex = "#967BB6", romaji = "Usumurasaki", reading = "うすむらさき", ruby = "薄[うす]紫[むらさき]", audioRes = R.raw.color_usumurasaki),
)
