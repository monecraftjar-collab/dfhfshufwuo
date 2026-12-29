# Stat Awakening — Фикс JumpMixin для Fabric 1.21.4

Этот архив подготовлен для загрузки на GitHub и автоматической сборки через **GitHub Actions**.

## Что внутри
- `src/main/java/com/statawakening/mixin/JumpMixin.java` — исправленный миксин (теперь перехватывает `LivingEntity.jump()`, а не `PlayerEntity.jump()`).
- `src/main/resources/statawakening.mixins.json` — конфиг миксинов под Java 21.
- `src/main/resources/fabric.mod.json` — манифест мода под Fabric 1.21.4.
- `build.gradle`, `gradle.properties`, `settings.gradle` — конфигурация сборки Fabric Loom 1.21.4.
- `.github/workflows/build.yml` — автосборка готового `.jar` на GitHub.

## Как собрать готовый мод на GitHub
1. Создай новый репозиторий на GitHub и загрузи в него все файлы из этой папки.
2. Положи свои остальные исходные классы (`StatMod.java`, `StatClient.java`, `Stats.java`, `StatData.java`, `Payloads.java`, `ModBlocks.java`, `FoodMixin.java`, `ResistMixin.java` и т.д.) в `src/main/java/com/statawakening/` и ресурсы (`assets/`, `data/`) в `src/main/resources/`.
3. В `JumpMixin.java` раскомментируй вызов своего метода начисления прыжков.
4. Перейди во вкладку **Actions** на GitHub → дождись завершения **Build Fabric Mod** → скачай готовый `.jar` из раздела **Artifacts**.
