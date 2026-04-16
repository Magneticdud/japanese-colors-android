import 'package:flutter/material.dart';

class ColorEntry {
  final String hex;
  final String romaji;
  final String reading; // hiragana for native words, katakana for loanwords
  final String kanji;   // kanji, or katakana if no kanji form exists

  const ColorEntry({
    required this.hex,
    required this.romaji,
    required this.reading,
    required this.kanji,
  });

  Color get color {
    final clean = hex.replaceFirst('#', '');
    return Color(int.parse('FF$clean', radix: 16));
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
  // ── New 12 ────────────────────────────────────────────────────────────────
  ColorEntry(hex: '#FFD700', romaji: "Kin'iro",     reading: 'きんいろ',     kanji: '金色'),
  ColorEntry(hex: '#A8A9AD', romaji: 'Giniro',      reading: 'ぎんいろ',     kanji: '銀色'),
  ColorEntry(hex: '#1C2951', romaji: 'Koniro',      reading: 'こんいろ',     kanji: '紺色'),
  ColorEntry(hex: '#DC143C', romaji: 'Shinku',      reading: 'しんく',       kanji: '深紅'),
  ColorEntry(hex: '#2B4C9B', romaji: 'Aiiro',       reading: 'あいいろ',     kanji: '藍色'),
  ColorEntry(hex: '#87CEEB', romaji: 'Sorairo',     reading: 'そらいろ',     kanji: '空色'),
  ColorEntry(hex: '#9ACD32', romaji: 'Kimidori',    reading: 'きみどり',     kanji: '黄緑'),
  ColorEntry(hex: '#008B8B', romaji: 'Aomidori',    reading: 'あおみどり',   kanji: '青緑'),
  ColorEntry(hex: '#E91E8C', romaji: 'Mazenta',     reading: 'マゼンタ',     kanji: 'マゼンタ'),
  ColorEntry(hex: '#40E0D0', romaji: 'Taakoizu',    reading: 'ターコイズ',   kanji: 'ターコイズ'),
  ColorEntry(hex: '#967BB6', romaji: 'Usumurasaki', reading: 'うすむらさき', kanji: '薄紫'),
  ColorEntry(hex: '#E34234', romaji: 'Shuiro',      reading: 'しゅいろ',     kanji: '朱色'),
];
