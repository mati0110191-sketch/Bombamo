# Bomba Mod

Serwerowy mod Fabric dla Minecrafta 1.21.4. Dodaje wyłącznie komendę `/bomba`; nie dodaje bomb, przedmiotów, wybuchów ani innych mechanik.

## Wymagania

- Java 21 lub nowsza
- Gradle 8.12.1 do zbudowania projektu
- Minecraft Java Edition 1.21.4 i Fabric Loader (co najmniej 0.16.10)
- Fabric API 0.119.4+1.21.4
- Menedżer uprawnień zgodny z Fabric Permissions API, np. LuckPerms dla Fabric, aby nadawać `bombamod.use` graczom niebędącym OP

Fabric Permissions API jest dołączone do pliku moda. Menedżer uprawnień jest potrzebny tylko do nadawania uprawnień w grze; bez niego komenda korzysta z domyślnego poziomu OP 2.

## Budowanie

W katalogu projektu uruchom:

```sh
gradle build
```

Gotowy plik znajdziesz w `build/libs/bomba-mod-1.0.0.jar`.

## Instalacja na serwerze

1. Zainstaluj Fabric Loader 1.21.4 na serwerze i uruchom go raz.
2. Skopiuj `fabric-api-0.119.4+1.21.4.jar` oraz zbudowany `bomba-mod-1.0.0.jar` do katalogu `mods` serwera.
3. Dla uprawnień bez OP zainstaluj na serwerze LuckPerms dla Fabric, uruchom serwer, a następnie nadaj wybranym osobom uprawnienie:

   ```text
   /lp user Nick permission set bombamod.use true
   ```

   Możesz też nadać je całej grupie, np.:

   ```text
   /lp group moderator permission set bombamod.use true
   ```

4. Uruchom ponownie serwer. Gracze nie instalują moda ani Fabric po swojej stronie.

## Użycie

- `/bomba Nick` — natychmiast wyrzuca gracza z domyślnym powodem `Zostałeś wyrzucony z serwera przez Bombę`.
- `/bomba Nick Powód wyrzucenia` — wyrzuca go z podanym powodem.

Komenda odmawia działania, jeśli wybrany gracz jest offline albo wywołujący próbuje wyrzucić samego siebie. Użycie jest zapisywane w konsoli i logu serwera. To zwykły kick — gracz może ponownie dołączyć, a komenda nie banuje.
