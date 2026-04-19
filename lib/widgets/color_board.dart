import 'package:flutter/material.dart';
import '../models/color_entry.dart';
import '../theme/app_theme.dart';

class ColorBoard extends StatelessWidget {
  final ColorEntry entry;

  const ColorBoard({super.key, required this.entry});

  @override
  Widget build(BuildContext context) {
    final isDark = Theme.of(context).brightness == Brightness.dark;
    final borderColor = isDark ? kColorBorderDark : kColorBorderLight;

    return Padding(
      padding: const EdgeInsets.symmetric(horizontal: kColorBoardHPadding),
      child: AspectRatio(
        aspectRatio: kColorBoardAspectRatio,
        child: DecoratedBox(
          decoration: BoxDecoration(
            color: entry.isMetallic ? null : entry.color,
            gradient: entry.metallicGradient,
            borderRadius: BorderRadius.circular(kColorBoardRadius),
            border: Border.all(color: borderColor),
          ),
        ),
      ),
    );
  }
}
