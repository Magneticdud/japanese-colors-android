import 'package:flutter/material.dart';
import '../models/color_entry.dart';
import '../models/game_mode.dart';
import '../theme/app_theme.dart';

enum AnswerButtonState { idle, correct, wrong }

class AnswerButton extends StatelessWidget {
  final ColorEntry entry;
  final GameMode mode;
  final AnswerButtonState state;
  final VoidCallback? onPressed;

  const AnswerButton({
    super.key,
    required this.entry,
    required this.mode,
    required this.state,
    required this.onPressed,
  });

  @override
  Widget build(BuildContext context) {
    final scheme = Theme.of(context).colorScheme;

    Color? bgColor;
    Color? fgColor;
    if (state == AnswerButtonState.correct) {
      bgColor = scheme.primaryContainer;
      fgColor = scheme.onPrimaryContainer;
    } else if (state == AnswerButtonState.wrong) {
      bgColor = scheme.errorContainer;
      fgColor = scheme.onErrorContainer;
    }

    return SizedBox(
      width: double.infinity,
      child: FilledButton.tonal(
        onPressed: onPressed,
        style: FilledButton.styleFrom(
          minimumSize: const Size(double.infinity, kAnswerButtonMinHeight),
          backgroundColor: bgColor,
          foregroundColor: fgColor,
          shape: RoundedRectangleBorder(
            borderRadius: BorderRadius.circular(kAnswerButtonRadius),
          ),
        ),
        child: _buildLabel(),
      ),
    );
  }

  Widget _buildLabel() {
    switch (mode) {
      case GameMode.romaji:
        return Text(
          entry.romaji,
          style: const TextStyle(fontSize: kAnswerRomaji, fontWeight: FontWeight.w500),
        );
      case GameMode.hiragana:
        return Text(
          entry.reading,
          locale: kJapaneseLocale,
          style: const TextStyle(fontSize: kAnswerKana, fontWeight: FontWeight.w500, height: kAnswerLineHeight),
        );
      case GameMode.katakana:
        return Text(
          entry.reading,
          locale: kJapaneseLocale,
          style: const TextStyle(fontSize: kAnswerKana, fontWeight: FontWeight.w500, height: kAnswerLineHeight),
        );
      case GameMode.kanji:
        return Text(
          entry.kanji,
          locale: kJapaneseLocale,
          style: const TextStyle(fontSize: kAnswerKanji, fontWeight: FontWeight.w600, height: kAnswerLineHeight),
        );
    }
  }
}
