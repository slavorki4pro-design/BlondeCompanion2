# MargoMod — подготовленная структура

- Minecraft: 1.21.1
- Loader: Fabric (по `fabric.mod.json`)
- Java: 21
- Gradle: 8.10.2

## Важно об исходниках

Исходный файл `blonde-companion-1_0_3-carry-lowered.jar` содержал 33 скомпилированных
`.class`-файла, но не содержал исходных `.java`-файлов. Поэтому восстановить оригинальные
исходники простым распаковыванием нельзя.

Скомпилированные классы перенесены в `src/main/classes/example/blondecompanion/`.
Ресурсы (`assets`, `data`, `fabric.mod.json`, mixin-конфигурация) находятся в
`src/main/resources/`. В `src/main/resources` нет `.class`-файлов.

Папка `src/main/java/example/blondecompanion/` создана для настоящих Java-исходников.
Она содержит README, а не выдуманные заглушки. Для полноценного редактирования логики
понадобятся оригинальные `.java`-файлы или качественная декомпиляция и ручная проверка.

## Сборка

Запустить `./gradlew build` (Linux/macOS) или `gradlew.bat build` (Windows).
Готовый JAR должен появиться в `build/libs/`.
