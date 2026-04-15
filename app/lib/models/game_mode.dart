enum GameMode { romaji, hiragana, katakana, kanji }

extension GameModeLabel on GameMode {
  String get label {
    switch (this) {
      case GameMode.romaji:
        return 'Romaji';
      case GameMode.hiragana:
        return 'Hiragana';
      case GameMode.katakana:
        return 'Katakana';
      case GameMode.kanji:
        return 'Kanji';
    }
  }
}
