import 'package:flutter/material.dart';

class ColorEntry {
  final String hex;
  final String romaji;
  final String reading; // hiragana for native words, katakana for loanwords
  final String kanji;   // kanji, or katakana if no kanji form exists
  final bool isMetallic;

  const ColorEntry({
    required this.hex,
    required this.romaji,
    required this.reading,
    required this.kanji,
    this.isMetallic = false,
  });

  Color get color {
    final clean = hex.replaceFirst('#', '');
    return Color(int.parse('FF$clean', radix: 16));
  }

  LinearGradient? get metallicGradient {
    if (!isMetallic) return null;
    final base = color;
    return LinearGradient(
      begin: Alignment.topLeft,
      end: Alignment.bottomRight,
      colors: [
        Color.lerp(base, Colors.black, 0.30)!,
        Color.lerp(base, Colors.white, 0.55)!,
        Color.lerp(base, Colors.black, 0.15)!,
        Color.lerp(base, Colors.white, 0.40)!,
        Color.lerp(base, Colors.black, 0.30)!,
      ],
      stops: const [0.0, 0.25, 0.5, 0.75, 1.0],
    );
  }
}

const List<ColorEntry> kColorsData = [
  // ── Original 13 (CSS names resolved to hex) ───────────────────────────────
  ColorEntry(hex: '#FF0000', romaji: 'Akai',        reading: 'あかい',       kanji: '赤い'),
  ColorEntry(hex: '#008000', romaji: 'Midori',      reading: 'みどり',       kanji: '緑'),
  ColorEntry(hex: '#FF1493', romaji: 'Pinku',       reading: 'ピンク',       kanji: 'ピンク'),
  ColorEntry(hex: '#0000FF', romaji: 'Aoi',         reading: 'あおい',       kanji: '青い'),
  ColorEntry(hex: '#FFFF00', romaji: 'Kiiroi',      reading: 'きいろい',     kanji: '黄色い'),
  ColorEntry(hex: '#FFDAB9', romaji: 'Momoiro',     reading: 'ももいろ',     kanji: '桃色'),
  ColorEntry(hex: '#FFA500', romaji: 'Orenji',      reading: 'オレンジ',     kanji: 'オレンジ'),
  ColorEntry(hex: '#6495ED', romaji: 'Mizuiro',     reading: 'みずいろ',     kanji: '水色'),
  ColorEntry(hex: '#000000', romaji: 'Kuroi',       reading: 'くろい',       kanji: '黒い'),
  ColorEntry(hex: '#8A2BE2', romaji: 'Murasaki',    reading: 'むらさき',     kanji: '紫'),
  ColorEntry(hex: '#808080', romaji: 'Haiiro',      reading: 'はいいろ',     kanji: '灰色'),
  ColorEntry(hex: '#8B4513', romaji: 'Chairoi',     reading: 'ちゃいろい',   kanji: '茶色い'),
  ColorEntry(hex: '#FFFFFF', romaji: 'Shiroi',      reading: 'しろい',       kanji: '白い'),
  // ── New 5 ─────────────────────────────────────────────────────────────────
  ColorEntry(hex: '#FFD700', romaji: "Kin'iro",     reading: 'きんいろ',     kanji: '金色', isMetallic: true),
  ColorEntry(hex: '#A8A9AD', romaji: 'Giniro',      reading: 'ぎんいろ',     kanji: '銀色', isMetallic: true),
  ColorEntry(hex: '#9ACD32', romaji: 'Kimidori',    reading: 'きみどり',     kanji: '黄緑'),
  ColorEntry(hex: '#008B8B', romaji: 'Aomidori',    reading: 'あおみどり',   kanji: '青緑'),
  ColorEntry(hex: '#967BB6', romaji: 'Usumurasaki', reading: 'うすむらさき', kanji: '薄紫'),
];
