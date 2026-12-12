# Podpisywanie APK

Repozytorium zawiera plik `debug.keystore` używany do podpisywania buildów debug i release w CI.
Hasło keystore'a i klucza to `android`, alias: `androiddebugkey`.

**To celowo tylko klucz testowy** — jest publiczny, więc nie nadaje się do publikacji w Google Play
(każdy mógłby podpisać apkę tym samym podpisem). Do wydania produkcyjnego użyj prywatnego keystore'a,
który nigdy nie trafia do repozytorium.

Dzięki stałemu keystore'owi nowe wersje APK instalują się przez `adb install -r` bez
`INSTALL_FAILED_UPDATE_INCOMPATIBLE` (podpis nie zmienia się między buildami).
