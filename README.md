# android-hanoi

Prosta gra logiczna **Wieże Hanoi** na Androida, napisana w Kotlinie z użyciem Jetpack Compose.

## Zasady gry

Przenieś wszystkie krążki z lewego słupka na prawy:
- w jednym ruchu przenosisz tylko górny krążek ze słupka,
- większego krążka nie można położyć na mniejszym.

Dotknij słupka, aby wybrać górny krążek, a potem dotknij słupka docelowego, aby go przenieść.

## Funkcje

- Interaktywna plansza (dotyk: wybierz słupek → przenieś krążek),
- wybór liczby krążków: 3–8,
- licznik ruchów wraz z minimalną liczbą ruchów (2ⁿ − 1),
- cofanie ruchów,
- komunikat o nielegalnym ruchu i okno wygranej.

## Wymagania

- Android Studio Ladybug (lub nowsze),
- JDK 17,
- SDK Android 35.

## Budowanie

```bash
./gradlew assembleDebug
```

APK znajdziesz w `app/build/outputs/apk/debug/`.

Uwaga: `gradle/wrapper/gradle-wrapper.jar` to plik binarny. Jeśli nie ma go w repozytorium, wygeneruj wrapper poleceniem `gradle wrapper --gradle-version 8.9` (wymaga lokalnego Gradle) lub otwórz projekt w Android Studio i pozwól mu zsynchronizować projekt.

Testy jednostkowe logiki gry:

```bash
./gradlew test
```

## Struktura

- `app/src/main/java/com/shuvarek/hanoi/game/HanoiState.kt` — logika gry (czysty Kotlin, bez zależności Android),
- `app/src/main/java/com/shuvarek/hanoi/ui/GameScreen.kt` — interfejs w Jetpack Compose,
- `app/src/test/java/com/shuvarek/hanoi/game/HanoiStateTest.kt` — testy jednostkowe logiki.

## Licencja

Projekt dostępny na licencji [MIT](LICENSE).
