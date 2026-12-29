# RefLine — Application Design

## Project overview

RefLine is an educational Android application
for studying basic refrigeration concepts.

## Target audience

- Refrigeration specialists
- Engineering students
- Technical educators

## Application features

- Interactive educational temperature slider
- Illustrative temperature-pressure chart
- Demonstration model selection
- Offline reference information
- Russian and English localization
- Light and dark themes
- Persistent user preferences

## Application screens

1. MainActivity — interactive educational slider
   and demonstration chart.
2. ReferenceActivity — offline reference information.
3. SettingsActivity — language and theme selection.

## Navigation

Explicit Android Intents and a bottom navigation
panel connect the three activities.

## Data storage

- JSON assets for reference information
- Kotlin classes for demonstration models
- SharedPreferences for user settings
- XML resources for localization and styling

## Technology stack

- Kotlin
- Android SDK
- XML layouts
- Android Studio
- Gradle Kotlin DSL
- Git and GitHub

## Visual design

- Primary color: #1682D4
- Accent color: #329FEA
- Dark background: #101D2D
- Dark cards: #1D3047
- Light background: #F1F6FB

Custom application theme: Theme.RefLine.

## Limitations

The chart is illustrative and educational.
It does not provide engineering measurements
or real refrigeration system diagnostics.
