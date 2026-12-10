Art Space - лабораторная работа 5

Открыть эту папку в Android Studio через File > Open.
Выбрать Gradle JVM 21 или 17 (не 25). Дождаться успешной синхронизации.
Требуется Android SDK Platform 36. Путь SDK хранится в local.properties.
Выбрать app, эмулятор или устройство Android API 24+ и нажать Run.

Команды из консоли, открытой в этой папке:
bash gradlew assembleDebug
bash gradlew connectedDebugAndroidTest
bash gradlew lintDebug

Для connectedDebugAndroidTest нужен запущенный эмулятор или подключенный телефон.
UI-тесты взаимодействуют с настоящими Compose-компонентами на Android, не с mock.
APK: app/build/outputs/apk/debug/app-debug.apk
После запуска через Gradle отчет UI-тестов: app/build/reports/androidTests/connected/debug.
Unit-тесты расчета находятся в соседнем проекте lab5_tip_time.
Сохраненный результат проверки этой галереи: verification/ui-tests.txt.
Скриншоты вертикального и горизонтального экранов: screenshots.

Альтернативный запуск UI-тестов напрямую, если Gradle не может загрузить
компоненты UTP (adb должен быть доступен в PATH):
bash gradlew assembleDebug assembleDebugAndroidTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w -r ru.kemsu.mobile.lab5.artspace.test/androidx.test.runner.AndroidJUnitRunner
Успешный результат: OK (3 tests).

Контрольное задание 2: галерея из трех фотографий.
Previous и Next переключают картинки по кругу. Выбор изображения через when
находится в data/Artwork.kt. Индекс сохраняется при повороте экрана.
При ширине больше высоты изображение и панель описания располагаются рядом.
Фотографии Romain Guy, CC0, из официального учебного репозитория Google:
https://github.com/google-developer-training/basic-android-kotlin-compose-training-affirmations
Годы снимков в источнике не указаны; выдуманные даты не добавлены.
UI-тесты проверяют навигацию, пересоздание Activity и горизонтальную ориентацию.

Все приложения работают без интернета. Безопасные отступы учитывают камеру
и системные панели. Код написан по предоставленной методичке;
дополнительные источники перечислены в общем файле SOURCES_лабораторная_5.txt.

