import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

class HomeScreen extends StatelessWidget {
  const HomeScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Text(
                '日本語の色',
                style: Theme.of(context).textTheme.displaySmall?.copyWith(
                      fontFamily: 'NotoSansJP',
                      locale: const Locale('ja'),
                    ),
              ),
              const SizedBox(height: 8),
              Text(
                'Japanese Colors',
                style: Theme.of(context).textTheme.titleMedium?.copyWith(
                      color: Theme.of(context).colorScheme.onSurfaceVariant,
                    ),
              ),
              const SizedBox(height: 48),
              FilledButton(
                onPressed: () => context.go('/game'),
                child: const Padding(
                  padding: EdgeInsets.symmetric(horizontal: 32, vertical: 4),
                  child: Text('Start'),
                ),
              ),
              const SizedBox(height: 16),
              TextButton(
                onPressed: () => context.go('/howto'),
                child: const Text('How to play?'),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
