# Тестирование Wikipedia

UI-тесты [сайта Wikipedia](https://www.wikipedia.org/) и официального приложения Wikipedia для Android.

Java 11+, Maven, Selenium WebDriver, TestNG и Appium.

## Сценарии

| Веб | Android |
|---|---|
| Проверка главной страницы | Проверка главного экрана и переход к поиску |
| Переход в англоязычную Wikipedia | Поиск статей |
| Поиск статей | Открытие статьи и проверка заголовка |
| Поиск на немецком языке | Изменение поискового запроса |
| Переход к разделу статьи через оглавление | |

Всего 9 сценариев и 11 запусков. На обеих платформах поиск проверяется с двумя запросами — `Software testing` и `Software`.

## Запуск веб-тестов

Установите JDK, Maven и Google Chrome. Все команды выполняйте из корня проекта.

```bash
mvn -Pweb clean test
```

Чтобы увидеть окно Chrome, отключите режим headless.

```bash
mvn -Pweb test -Dweb.headless=false
```

## Запуск мобильных тестов

### 1. Эмулятор

Установите Android Studio, Android SDK, JDK 21 и Node.js 22. Запустите эмулятор Android 14 (API 34).

На macOS настройте окружение и проверьте, что эмулятор загрузился.

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
adb devices -l
adb shell getprop sys.boot_completed
```

Последняя команда должна вывести `1`.

### 2. Установка Wikipedia

Используйте тестовый эмулятор.

```bash
mkdir -p apps
curl -fL https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50532-r-2025-05-20.apk -o apps/wikipedia.apk
adb install -r apps/wikipedia.apk
```

### 3. Appium

```bash
npm ci
npm run appium:driver
npm run appium:start
```

### 4. Тесты

Оставьте эмулятор и Appium запущенными. В другом терминале запустите мобильные тесты.

```bash
mvn -Pmobile clean test
```

### Запуск всех тестов

```bash
mvn clean test
```

При наличии нескольких устройств укажите идентификатор через `-Dmobile.udid=emulator-5554`.

## Настройки и отчёты

Параметры из `src/test/resources/config.properties` можно переопределить через `-Dключ=значение`.

Отчёты сохраняются в `target/surefire-reports/`, скриншоты и разметка при ошибках — в `target/diagnostics/`.

Окно Wikipedia Games иногда перекрывало строку поиска. Теперь его закрывает `MobileWait`.

## Результаты прогона 21.12.2026

Тесты прошли в Google Chrome 159 (headless) и в Wikipedia 2.7.50532 на эмуляторе Pixel 3a с Android 14 (API 34).

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
Time elapsed: 137.3 s
BUILD SUCCESS
```
