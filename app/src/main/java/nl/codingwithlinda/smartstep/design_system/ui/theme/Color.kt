package nl.codingwithlinda.smartstep.design_system.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

/* FEEDBACK: Minor - Throughout your composables (DailyStepCard, WeeklyAverageScreen, DayItem,
 * permission dialogs, etc.), you import and use these raw color vals directly (color = white,
 * color = primary) instead of going through MaterialTheme.colorScheme. If you ever add dark theme
 * support, the raw vals won't change. Only MaterialTheme.colorScheme responds to theme switches.
 * Since you already set up the mapping in LightColorScheme, it's mostly a find-and-replace. */
val primary = Color(0xFF3a43b6)
val secondary = Color(0xFFe4e6fc)
val textPrimary = Color(0xFF1f2024)
val textSecondary = Color(0xFF6c6e71)
val white = Color(0xFFffffff)
val bg = Color(0xFFe4f0fb)
val surface = Color(0xFFf9fafb)
val tertiary = Color(0xFFf0f0f0)
val outline = Color(0xFFe5e7eb)

