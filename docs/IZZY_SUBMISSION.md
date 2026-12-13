# Zgłoszenie do IzzyOnDroid — instrukcja

Ten plik zawiera wszystko, co potrzebne do zgłoszenia aplikacji do repozytorium
[IzzyOnDroid](https://gitlab.com/IzzyOnDroid/repo). Zgłoszenia składa autor aplikacji
z własnego konta GitLab (agent nie może tego zrobić za Ciebie).

## Warunki wstępne — stan

- ✅ licencja MIT (`LICENSE`, SPDX w nagłówkach plików),
- ✅ APK wersji wydawniczej w GitHub Releases (tag `v1.0`, asset `app-release.apk`),
- ✅ metadane fastlane (`fastlane/metadata/android/`), z których IzzyOnDroid czyta opisy i changelogi,
- ✅ brak trackerów, reklam i zamkniętych zależności.

## Kroki

1. Zaloguj się na [gitlab.com](https://gitlab.com).
2. Wejdź do repozytorium [IzzyOnDroid/repo](https://gitlab.com/IzzyOnDroid/repo)
   i otwórz **Issues → New issue**.
3. W tytule podaj nazwę aplikacji: `Tower of Hanoi`.
4. W treści wklej gotowy tekst z sekcji poniżej (albo z pliku `docs/izzy-submission.md`).
5. Odpowiadaj na ewentualne pytania w wątku — Izzy zwykle odpowiada w ciągu kilku dni.

## Tekst zgłoszenia (angielski)

    App name: Tower of Hanoi
    Package name: com.shuvarek.hanoi
    License: MIT
    Source code: https://github.com/shuvarek/android-hanoi
    Issue tracker: https://github.com/shuvarek/android-hanoi/issues
    APK: https://github.com/shuvarek/android-hanoi/releases
         (signed release APK attached to each v* tag by CI)
    Changelog: https://github.com/shuvarek/android-hanoi/releases
    Fastlane metadata: available in the repo (en-US, pl-PL)

    Description:
    Tower of Hanoi is a classic mathematical puzzle, free and open source,
    with no ads or trackers. Move all disks from the leftmost peg to the
    rightmost peg: one disk at a time, never placing a larger disk on a
    smaller one. Tap a peg to pick up the top disk, tap another peg to drop it.

    Features: interactive vector-graphics board, 3-8 disks, move counter with
    minimum-move indicator (2^n - 1), unlimited undo, illegal-move hints,
    light/dark themes with dynamic colors on Android 12+.

    The game logic is a pure, unit-tested Kotlin model; the UI uses Jetpack
    Compose with Material 3.
