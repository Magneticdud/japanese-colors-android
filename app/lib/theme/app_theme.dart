import 'package:flutter/material.dart';

// ── Typography ────────────────────────────────────────────────────────────────
const double kAnswerRomaji = 18.0;
const double kAnswerKana = 20.0;
const double kAnswerKanji = 22.0;
const Locale kJapaneseLocale = Locale('ja');
const double kAnswerLineHeight = 1.4;

// ── Color board ───────────────────────────────────────────────────────────────
const double kColorBoardAspectRatio = 3 / 2;
const double kColorBoardHPadding = 16.0;
const double kColorBoardRadius = 16.0;
const Color kColorBorderLight = Color(0x1A000000);
const Color kColorBorderDark = Color(0x1AFFFFFF);

// ── Answer buttons ────────────────────────────────────────────────────────────
const double kAnswerButtonMinHeight = 56.0;
const double kAnswerButtonGap = 8.0;
const double kAnswerButtonRadius = 12.0;

// ── Timing ────────────────────────────────────────────────────────────────────
const Duration kRoundTransition = Duration(milliseconds: 250);
const Duration kStreakPulse = Duration(milliseconds: 200);
const Duration kCorrectReveal = Duration(milliseconds: 500);

// ── Theme ─────────────────────────────────────────────────────────────────────
ThemeData buildTheme({bool dark = false}) {
  final base = dark ? ThemeData.dark(useMaterial3: true) : ThemeData.light(useMaterial3: true);
  return base.copyWith(
    colorScheme: ColorScheme.fromSeed(
      seedColor: const Color(0xFF607D8B), // slate — neutral, never competes with quiz colors
      brightness: dark ? Brightness.dark : Brightness.light,
    ),
    textTheme: base.textTheme.apply(fontFamily: 'NotoSansJP'),
  );
}
