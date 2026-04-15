import 'dart:math';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:hive_flutter/hive_flutter.dart';
import '../models/color_entry.dart';
import '../models/game_mode.dart';

const _kBoxName = 'japanese_colors';
const _kStreakKey = 'streak';
const _kModeKey = 'mode';
const _kHistorySize = 4;

class GameStateModel {
  final int currentColorIndex;
  final List<int> choices;       // 4 indices into kColorsData
  final int streak;
  final GameMode mode;
  final List<int> recentHistory; // prevents same color repeating too soon
  final bool isAnimating;        // guard against double-tap during transition
  final bool? lastAnsweredCorrect; // null = round start; true/false = feedback state

  const GameStateModel({
    required this.currentColorIndex,
    required this.choices,
    required this.streak,
    required this.mode,
    required this.recentHistory,
    required this.isAnimating,
    required this.lastAnsweredCorrect,
  });

  factory GameStateModel.initial() => GameStateModel(
    currentColorIndex: 0,
    choices: const [0, 1, 2, 3],
    streak: 0,
    mode: GameMode.romaji,
    recentHistory: const [],
    isAnimating: false,
    lastAnsweredCorrect: null,
  );

  GameStateModel copyWith({
    int? currentColorIndex,
    List<int>? choices,
    int? streak,
    GameMode? mode,
    List<int>? recentHistory,
    bool? isAnimating,
    Object? lastAnsweredCorrect = _sentinel,
  }) {
    return GameStateModel(
      currentColorIndex: currentColorIndex ?? this.currentColorIndex,
      choices: choices ?? this.choices,
      streak: streak ?? this.streak,
      mode: mode ?? this.mode,
      recentHistory: recentHistory ?? this.recentHistory,
      isAnimating: isAnimating ?? this.isAnimating,
      lastAnsweredCorrect: lastAnsweredCorrect == _sentinel
          ? this.lastAnsweredCorrect
          : lastAnsweredCorrect as bool?,
    );
  }
}

// Sentinel so copyWith can distinguish "pass null" from "don't change"
const Object _sentinel = Object();

// ── Notifier ──────────────────────────────────────────────────────────────────

class GameStateNotifier extends StateNotifier<GameStateModel> {
  final Box _box;
  final _rng = Random();

  GameStateNotifier(this._box) : super(GameStateModel.initial()) {
    _loadPersisted();
  }

  void _loadPersisted() {
    final streak = _box.get(_kStreakKey, defaultValue: 0) as int;
    final modeStr = _box.get(_kModeKey, defaultValue: 'romaji') as String;
    final mode = GameMode.values.firstWhere(
      (m) => m.name == modeStr,
      orElse: () => GameMode.romaji,
    );
    state = state.copyWith(streak: streak, mode: mode);
    nextRound();
  }

  void nextRound() {
    final colorIndex = _pickColor(state.recentHistory);
    final choices = _buildChoices(colorIndex);
    final history = [...state.recentHistory, colorIndex];
    if (history.length > _kHistorySize) history.removeAt(0);

    state = state.copyWith(
      currentColorIndex: colorIndex,
      choices: choices,
      recentHistory: history,
      isAnimating: false,
      lastAnsweredCorrect: null,
    );
  }

  Future<void> checkAnswer(int choiceIndex) async {
    if (state.isAnimating) return;

    final isCorrect = state.choices[choiceIndex] == state.currentColorIndex;
    final newStreak = isCorrect ? state.streak + 1 : 0;

    state = state.copyWith(
      streak: newStreak,
      isAnimating: true,
      lastAnsweredCorrect: isCorrect,
    );

    await _persistStreak(newStreak);

    // Delay: show correct-reveal feedback before advancing
    await Future.delayed(isCorrect
        ? const Duration(milliseconds: 250)
        : const Duration(milliseconds: 500));

    nextRound();
  }

  Future<void> setMode(GameMode mode) async {
    await _box.put(_kModeKey, mode.name);
    state = state.copyWith(mode: mode);
    nextRound();
  }

  Future<void> _persistStreak(int streak) async {
    await _box.put(_kStreakKey, streak);
  }

  int _pickColor(List<int> history) {
    final available = List.generate(kColorsData.length, (i) => i)
        .where((i) => !history.contains(i))
        .toList();
    if (available.isEmpty) return _rng.nextInt(kColorsData.length);
    return available[_rng.nextInt(available.length)];
  }

  List<int> _buildChoices(int correctIndex) {
    final others = List.generate(kColorsData.length, (i) => i)
        .where((i) => i != correctIndex)
        .toList()
      ..shuffle(_rng);
    final choices = [correctIndex, ...others.take(3)]..shuffle(_rng);
    return choices;
  }
}

// ── Provider ──────────────────────────────────────────────────────────────────

final gameStateProvider =
    StateNotifierProvider<GameStateNotifier, GameStateModel>((ref) {
  final box = Hive.box(_kBoxName);
  return GameStateNotifier(box);
});
