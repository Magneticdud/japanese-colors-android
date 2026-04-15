import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

class HowToScreen extends StatelessWidget {
  const HowToScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back),
          onPressed: () => context.go('/'),
        ),
        title: const Text('How to play'),
      ),
      body: SafeArea(
        child: ListView(
          padding: const EdgeInsets.all(24),
          children: [
            _Section(
              title: 'The quiz',
              body: 'A colored rectangle appears on screen. '
                  'Tap the Japanese word that matches the color shown. '
                  'Build a streak by answering correctly.',
            ),
            const SizedBox(height: 24),
            _Section(
              title: 'Modes',
              body: 'Switch between Romaji (Latin letters), '
                  'Hiragana, Katakana, and Kanji using the chips at the bottom. '
                  'Start with Romaji if you\'re new to Japanese.',
            ),
            const SizedBox(height: 24),
            _Section(
              title: 'Wrong answers',
              body: 'If you tap the wrong button, the correct answer '
                  'is highlighted so you can learn from it.',
            ),
            const SizedBox(height: 24),
            _Section(
              title: 'Colors',
              body: '25 Japanese colors — from everyday words like '
                  '赤い (Akai, red) and 青い (Aoi, blue) to '
                  'traditional ones like 朱色 (Shuiro, vermillion) '
                  'and 藍色 (Aiiro, indigo).',
            ),
          ],
        ),
      ),
    );
  }
}

class _Section extends StatelessWidget {
  final String title;
  final String body;
  const _Section({required this.title, required this.body});

  @override
  Widget build(BuildContext context) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        Text(title, style: Theme.of(context).textTheme.titleMedium),
        const SizedBox(height: 8),
        Text(body, style: Theme.of(context).textTheme.bodyMedium),
      ],
    );
  }
}
