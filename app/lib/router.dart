import 'package:go_router/go_router.dart';
import 'screens/home_screen.dart';
import 'screens/game_screen.dart';
import 'screens/howto_screen.dart';

final appRouter = GoRouter(
  initialLocation: '/',
  routes: [
    GoRoute(
      path: '/',
      builder: (context, state) => const HomeScreen(),
    ),
    GoRoute(
      path: '/game',
      builder: (context, state) => const GameScreen(),
    ),
    GoRoute(
      path: '/howto',
      builder: (context, state) => const HowToScreen(),
    ),
  ],
);
