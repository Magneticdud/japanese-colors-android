import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';
import '../models/color_entry.dart';
import '../models/game_mode.dart';
import '../state/game_state.dart';
import '../theme/app_theme.dart';
import '../widgets/answer_button.dart';
import '../widgets/color_board.dart';

class GameScreen extends ConsumerWidget {
  const GameScreen({super.key});

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    final gs = ref.watch(gameStateProvider);
    final notifier = ref.read(gameStateProvider.notifier);
    final currentColor = kColorsData[gs.currentColorIndex];

    return Scaffold(
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.home_outlined),
          onPressed: () => context.go('/'),
        ),
        title: _StreakCounter(streak: gs.streak),
        centerTitle: true,
        actions: [
          IconButton(
            icon: const Icon(Icons.help_outline),
            onPressed: () => context.go('/howto'),
          ),
        ],
      ),
      body: SafeArea(
        child: ConstrainedBox(
          constraints: const BoxConstraints(maxWidth: 480),
          child: Padding(
            padding: const EdgeInsets.symmetric(vertical: 16),
            child: Column(
              children: [
                ColorBoard(color: currentColor.color),
                const SizedBox(height: 24),
                Expanded(
                  child: Padding(
                    padding: const EdgeInsets.symmetric(horizontal: kColorBoardHPadding),
                    child: Column(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        for (int i = 0; i < gs.choices.length; i++) ...[
                          if (i > 0) const SizedBox(height: kAnswerButtonGap),
                          AnswerButton(
                            entry: kColorsData[gs.choices[i]],
                            mode: gs.mode,
                            state: _buttonState(gs, i),
                            onPressed: gs.isAnimating
                                ? null
                                : () => notifier.checkAnswer(i),
                          ),
                        ],
                      ],
                    ),
                  ),
                ),
                const SizedBox(height: 12),
                _ModeChips(current: gs.mode, onSelect: notifier.setMode),
              ],
            ),
          ),
        ),
      ),
    );
  }

  AnswerButtonState _buttonState(GameStateModel gs, int i) {
    if (gs.lastAnsweredCorrect == null) return AnswerButtonState.idle;
    final isCorrectChoice = gs.choices[i] == gs.currentColorIndex;
    if (gs.lastAnsweredCorrect == true && isCorrectChoice) return AnswerButtonState.correct;
    if (gs.lastAnsweredCorrect == false && isCorrectChoice) return AnswerButtonState.correct;
    return AnswerButtonState.idle;
  }
}

class _StreakCounter extends StatelessWidget {
  final int streak;
  const _StreakCounter({required this.streak});

  @override
  Widget build(BuildContext context) {
    return Text(
      streak > 0 ? '$streak ×' : '—',
      style: Theme.of(context).textTheme.titleMedium?.copyWith(
            fontWeight: FontWeight.bold,
          ),
    );
  }
}

class _ModeChips extends StatelessWidget {
  final GameMode current;
  final void Function(GameMode) onSelect;

  const _ModeChips({required this.current, required this.onSelect});

  @override
  Widget build(BuildContext context) {
    return SingleChildScrollView(
      scrollDirection: Axis.horizontal,
      padding: const EdgeInsets.symmetric(horizontal: kColorBoardHPadding),
      child: Row(
        children: GameMode.values.map((mode) {
          return Padding(
            padding: const EdgeInsets.only(right: 8),
            child: ChoiceChip(
              label: Text(mode.label),
              selected: mode == current,
              onSelected: (_) => onSelect(mode),
            ),
          );
        }).toList(),
      ),
    );
  }
}
