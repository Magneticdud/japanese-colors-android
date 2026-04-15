import 'package:flutter/material.dart';
import '../theme/app_theme.dart';

class ColorBoard extends StatelessWidget {
  final Color color;

  const ColorBoard({super.key, required this.color});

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
            color: color,
            borderRadius: BorderRadius.circular(kColorBoardRadius),
            border: Border.all(color: borderColor),
          ),
        ),
      ),
    );
  }
}
