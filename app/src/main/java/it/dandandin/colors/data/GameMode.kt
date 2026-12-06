package it.dandandin.colors.data

/**
 * [romaji] è il nome in lettere latine (usato anche da TalkBack);
 * [ruby] è il nome giapponese con la lettura dei kanji tra quadre, come in [ColorEntry.ruby].
 * Il selettore mostra i nomi nel sistema di scrittura della modalità selezionata.
 */
enum class GameMode(val romaji: String, ruby: String) {
    Romaji("Romaji", "ローマ字[じ]"),
    Kana("Kana", "仮[か]名[な]"),
    Furigana("Furigana", "振[ふ]り仮[が]名[な]"),
    Kanji("Kanji", "漢[かん]字[じ]"),
    ;

    val furigana: List<RubySegment> = parseRuby(ruby)

    /** Il nome di questa modalità scritto come lo mostrerebbe [display] (per Furigana: solo la base). */
    fun labelIn(display: GameMode): String = when (display) {
        Romaji -> romaji
        Kana -> furigana.joinToString("") { it.reading ?: it.base }
        Furigana, Kanji -> furigana.joinToString("") { it.base }
    }

    companion object {
        /** Legge il nome salvato, convertendo le vecchie modalità Hiragana/Katakana in Kana. */
        fun fromSaved(name: String?): GameMode = when (name) {
            null -> Romaji
            "Hiragana", "Katakana" -> Kana
            else -> entries.firstOrNull { it.name == name } ?: Romaji
        }
    }
}
