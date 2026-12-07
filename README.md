<p align="center">
  <img src="Resources/AppIcon.png" width="76" height="76" alt="Иконка Notepad Mac — лис-перо">
</p>
<h1 align="center">Notepad</h1>
<p align="center"><strong>Текстовый редактор для macOS, Windows и Linux</strong></p>
<p align="center">
  <a href="#install">Установка</a> · <a href="#features">Возможности</a> · <a href="#updates">Обновления</a> · <a href="#formats">Форматы</a> · <a href="docs/ROADMAP.md">Дорожная карта</a> · <a href="#support">Поддержать</a>
</p>

<img src="docs/assets/hero.svg" width="100%" alt="Текст. Код. Запросы. Редактор для macOS, Windows и Linux: SQL, ksqlDB, восстановление вкладок и предпросмотр Markdown/HTML.">

<p align="center">
  <a href="https://github.com/starscream001/notepad_for_mac/releases/latest"><img src="https://img.shields.io/github/v/release/starscream001/notepad_for_mac?display_name=tag&amp;color=373475&amp;cacheSeconds=60" alt="Последняя стабильная версия"></a>
  <a href="https://github.com/starscream001/notepad_for_mac/actions/workflows/build.yml"><img src="https://github.com/starscream001/notepad_for_mac/actions/workflows/build.yml/badge.svg?branch=main" alt="Сборка и проверки"></a>
  <img src="https://img.shields.io/badge/macOS-13%2B-242938?logo=apple&amp;logoColor=white" alt="macOS 13 и новее">
  <a href="docs/STATS.md"><img src="https://img.shields.io/github/downloads/starscream001/notepad_for_mac/latest/Notepad-Mac-universal.zip?label=ZIP%20downloads&amp;color=24515A&amp;displayAssetName=false" alt="Скачивания ZIP последней стабильной версии"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-373475" alt="MIT"></a>
</p>
<p align="center">
  <a href="https://github.com/starscream001/notepad_for_mac/releases/latest/download/Notepad-Mac-universal.zip"><img src="https://img.shields.io/badge/Скачать_для_Mac-EC8D40?style=for-the-badge&amp;logo=apple&amp;logoColor=white" alt="Скачать Notepad Mac"></a>
  <a href="https://github.com/starscream001/notepad_for_mac/releases"><img src="https://img.shields.io/badge/Все_версии-252A48?style=for-the-badge&amp;logo=github&amp;logoColor=white" alt="Все версии на GitHub"></a>
</p>
<p align="center"><strong>macOS · Windows · Linux</strong> · Без входа в GitHub · Бесплатно</p>

<img src="docs/assets/projects-080.jpg" width="100%" alt="Notepad: проекты слева, независимые вкладки и предпросмотр Markdown справа.">

**Оформление в нижней панели.** В светлой теме основной текст и подписи чёрные (#000000), фон всегда белый (#FFFFFF), цвет меняется у кнопок и активной вкладки: **Бумага · Небесный · Белый и красный**. Тёмная тема сохраняет прежние 14 схем. В обеих доступна Studio; системная тема следует ОС. [Цвета с HEX](docs/PALETTES.md).

**Форматирование без фоновой нагрузки.** Кнопка «Формат» или **⌘/Ctrl+Shift+F** обрабатывает выделение, а без выделения — документ целиком. JSON сохраняет большие числа и повторяющиеся ключи; SQL поддерживает обычный SQL, PostgreSQL и MySQL (диалект в настройках). Одно Undo отменяет результат. Ошибочный ввод остаётся без изменений. Это форматирование, а не проверка корректности запросов сервером; ksqlDB пока только подсвечивается. Предел команды: JSON — 1 млн, SQL — 50 тыс. единиц UTF-16. На диск результат записывается только по «Сохранить».

<a id="features"></a>

## Рабочая вкладка — без лишнего

**GitHub по кнопке.** Сохраняйте проекты в своём приватном репозитории и загружайте на другом устройстве. Отправка происходит только после подтверждения; конфликт сохраняет обе версии. Корзина удаляет заметку локально и, после sync, в облаке; крестик оставляет её в проекте. [Подключение и ограничения](docs/SYNC.md).

**Русский / English.** Язык интерфейса выбирается в настройках (кнопка ⚙ внизу). Названия файлов и текст документов не переводятся.

**Много вкладок.** Строка прокручивается горизонтально, выбранная вкладка появляется в видимой области. Кнопка **«Вкладки / Tabs»** открывает список с поиском по имени или пути; **⌘/Ctrl+Shift+A** — быстрый вызов. Проверен сценарий **120 документов** в обоих клиентах. Desktop поддерживает до 300 вкладок; объём доступной памяти зависит от файлов.


**Проекты с собственными вкладками.** Боковая панель скрывается кнопкой слева сверху. Плюс создаёт проект с «Заметкой 1»; каждый проект начинает свою нумерацию. Сверху видны открытые вкладки текущего проекта. Двойное нажатие переименовывает проект или вкладку. Крестик закрывает заметку, сохраняя её слева; корзина удаляет с подтверждением. Корзина проекта удаляет и его заметки, включая закрытые. Последнюю заметку тоже можно удалить: проект останется пустым. Новая заметка получает минимальный свободный номер внутри проекта; закрытые заметки сохраняют свои имена.

**Где всё хранится?** Сессия — в пользовательских данных приложения, отдельно от установочной папки: macOS `~/Library/Application Support/NotepadMac`, Desktop — `notepad-desktop` в `%APPDATA%` (Windows) или `$XDG_CONFIG_HOME` / `~/.config` (Linux). Перед переносом старой сессии создаётся `session.before-projects.json`. «Сохранить как» экспортирует обычный файл в выбранное место, предлагая имя `Проект.Заметка.txt`. Это виртуальные рабочие пространства. Их синхронизация с GitHub включается отдельной ручной командой; дерева папок нет.

**Предпросмотр исправлен.** HTML сохраняет собственные встроенные стили, атрибуты `html/body`, таблицы и Grid. Markdown показывает заголовки, списки, таблицы, цитаты и блоки кода. Скрипты, внешние CSS/картинки и локальные ресурсы не загружаются. JSON/SQL/XML и другие языки остаются текстом с подсветкой; отдельной визуализации для них нет. Уменьшены и согласованы кнопки `+` и настроек.


[Изменения 0.9.5](https://github.com/starscream001/notepad_for_mac/releases/tag/v0.9.5) · [История версий](CHANGELOG.md) · [Синхронизация и мобильные версии — план](docs/ROADMAP.md)

<table>
<tr>
<td width="50%" valign="top">
<h3>Текст и код</h3>
<p>Вкладки сверху, номера строк, автоотступы, перенос строк и привычные сочетания клавиш вашей ОС. Открывайте несколько файлов и переключайтесь между ними.</p>
</td>
<td width="50%" valign="top">
<h3>SQL и Kafka / ksqlDB</h3>
<p>Ключевые слова, строки, функции, параметры и комментарии. Язык определяется по расширению; для новой вкладки или <code>.txt</code> его можно выбрать вручную.</p>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<h3>Продолжить с того же места</h3>
<p>После перезапуска восстанавливаются вкладки, несохранённый текст, позиция курсора и выбранная подсветка. Светлая, тёмная и системная темы.</p>
</td>
<td width="50%" valign="top">
<h3>Найти и изменить</h3>
<p>Поиск и замена с регулярными выражениями, учёт регистра и отмена правок. UTF-8 / UTF-16, окончания строк LF / CRLF / CR.</p>
</td>
</tr>
</table>

Запись файлов атомарная. Перед перезаписью документа, изменённого другой программой, редактор предупредит. По умолчанию тексты остаются на компьютере. В GitHub они отправляются только после подтверждения ручной синхронизации.

<a id="install"></a>
<a id="установить-на-mac"></a>

## Выберите свою платформу

| Платформа | Готовое приложение | Установка |
| --- | --- | --- |
| **macOS 13+** · Intel / Apple Silicon | [Скачать ZIP](https://github.com/starscream001/notepad_for_mac/releases/latest/download/Notepad-Mac-universal.zip) | Распаковать → перенести в «Программы» |
| **Windows x64** | [Скачать Setup EXE](https://github.com/starscream001/notepad_for_mac/releases/download/v0.9.5/Notepad-Desktop-0.9.5-Windows-x64-Setup.exe) | Запустить → установить для себя |
| **Linux x64** | [AppImage](https://github.com/starscream001/notepad_for_mac/releases/download/v0.9.5/Notepad-Desktop-0.9.5-Linux-x64.AppImage) · [deb](https://github.com/starscream001/notepad_for_mac/releases/download/v0.9.5/Notepad-Desktop-0.9.5-Linux-x64.deb) | Разрешить выполнение AppImage или установить deb |

**Мобильная beta · 0.10.0-beta.2**

| Платформа | Тестовая сборка | Статус |
| --- | --- | --- |
| **Android 7+ · телефоны и планшеты** | [Скачать APK](https://github.com/starscream001/notepad_for_mac/releases/download/mobile-v0.10.0-beta.2/Notepad-Mobile-0.10.0-beta.2-Android-debug.apk) | Локальные заметки, проекты, просмотр Markdown/HTML; debug beta |
| **iPhone / iPad · iOS 16+** | [Исходники и инструкция](mobile/README.md) · [Simulator ZIP](https://github.com/starscream001/notepad_for_mac/releases/download/mobile-v0.10.0-beta.2/Notepad-Mobile-0.10.0-beta.2-iOS-Simulator.zip) | Simulator ZIP только для Xcode; TestFlight пока не настроен |

Мобильная beta работает локально; **Меню → GitHub** подключает вход через браузер, создание приватного репозитория и ручную синхронизацию с desktop. «Авто» открывает список форматов, «Просмотр» предлагает Markdown, HTML или текст/код. Перед переустановкой beta экспортируйте заметки: тестовая подпись APK между сборками может измениться. [Установка и ограничения](mobile/README.md).

**Проверки beta.2:** 16 unit-тестов, нативные сборки Android/iOS Simulator и два instrumentation-теста на планшетном эмуляторе Android 14 прошли. Проверены «Авто», предпросмотр, команды меню, защищённое хранилище и видимость нижней панели с открытой клавиатурой. [Успешный CI и отчёт](https://github.com/starscream001/notepad_for_mac/actions/runs/42119493822). Физические телефоны и настоящий обмен через аккаунт пользователя требуют отдельной проверки.

**Установка на свой iPhone без платной подписки:** Mac + Xcode + бесплатный Apple Account → Personal Team → подключить iPhone → запустить проект. Подпись действует 7 дней; затем нужно повторно собрать и установить. Готового IPA для телефона и TestFlight пока нет. [Пошаговая установка и подпись](docs/IOS_INSTALL.md).

**Контрольные суммы и файлы:** [описание мобильного релиза](https://github.com/starscream001/notepad_for_mac/releases/tag/mobile-v0.10.0-beta.2) · [Android SHA256](https://github.com/starscream001/notepad_for_mac/releases/download/mobile-v0.10.0-beta.2/Notepad-Mobile-0.10.0-beta.2-Android-debug.apk.sha256) · [iOS Simulator SHA256](https://github.com/starscream001/notepad_for_mac/releases/download/mobile-v0.10.0-beta.2/Notepad-Mobile-0.10.0-beta.2-iOS-Simulator.zip.sha256).

[Установка командой через GitHub CLI и план WinGet/Homebrew/Flathub](packaging/README.md). В центральных каталогах пакетов приложение пока не зарегистрировано.

Готовые пакеты macOS/Windows/Linux и Android APK не требуют Node.js, Xcode или компиляции. Windows/Linux — первая версия поддержки; автоматическая упаковка проверяется в CI, ручная проверка на машинах владельца ещё впереди. [Инструкции Windows/Linux](docs/PLATFORM_TESTING.md).

### Установка на Mac

<img src="docs/assets/install.svg" width="100%" alt="1. Скачать ZIP без входа в GitHub. 2. Распаковать двойным нажатием в Finder. 3. Перетащить приложение в Программы и запустить.">

1. **[Скачайте Notepad-Mac-universal.zip](https://github.com/starscream001/notepad_for_mac/releases/latest/download/Notepad-Mac-universal.zip)**.
2. Дважды нажмите на архив в **«Загрузках»**.
3. Перетащите **Notepad Mac.app** в **«Программы»** и запустите.

Нужна **macOS 13 Ventura или новее**. Один файл подходит для **Intel и Apple Silicon**. Xcode и самостоятельная компиляция для запуска не требуются.

<details>
<summary><strong>macOS блокирует первый запуск?</strong></summary>

Приложение пока имеет локальную подпись и не заверено Apple. После первой попытки запуска откройте ** → Системные настройки → Конфиденциальность и безопасность**. Найдите сообщение о Notepad Mac и нажмите **«Всё равно открыть»**, затем подтвердите запуск. Название кнопки зависит от версии macOS.

</details>

<details>
<summary><strong>Какой файл скачивать из Releases?</strong></summary>

В [последнем релизе](https://github.com/starscream001/notepad_for_mac/releases/latest), в разделе **Assets**, выберите **Notepad-Mac-universal.zip** — это готовое приложение. Файл `.sha256` нужен для дополнительной проверки архива. **Source code (zip / tar.gz)** содержит исходники для разработчиков.

Finder может показывать имя приложения без расширения `.app`.

</details>

<a id="updates"></a>

## Обновляйтесь без поисков

<table>
<tr>
<td width="52%" valign="top">
<h3>Проверять удобно. Устанавливать спокойно.</h3>
<p>Меню <strong>Notepad Mac → Проверить обновления…</strong> ищет стабильный выпуск на GitHub. Автопроверка работает при запуске, возвращении в редактор и по расписанию при наличии сети.</p>
<p><strong>6 часов · сутки · неделя</strong><br>По умолчанию — раз в сутки. Автопроверку можно отключить; ручная проверка остаётся доступной.</p>
<p>Загрузка показывает прогресс и допускает отмену. Перед заменой проверяются архив и пакет, сохраняется сессия. Предыдущая версия остаётся до подтверждения запуска новой.</p>
<p><a href="docs/UPDATES.md">Подробнее о процессе обновления →</a></p>
</td>
<td width="48%" valign="top">
<img src="docs/assets/updates.jpg" width="100%" alt="Настройки обновлений: автоматическая проверка, периодичность, последняя проверка и кнопка Проверить сейчас.">
</td>
</tr>
</table>

**Первый переход с 0.1 / 0.2 на 0.3 — вручную:** скачайте ZIP и замените приложение через Finder после выхода через **⌘Q**. Начиная с 0.3, последующие версии можно устанавливать из редактора. Сессии прежних версий совместимы.

[Что нового в 0.9.5](https://github.com/starscream001/notepad_for_mac/releases/tag/v0.9.5) · [История изменений](CHANGELOG.md) · [Все релизы](https://github.com/starscream001/notepad_for_mac/releases)

<a id="formats"></a>

**Windows с 0.7.3:** «Помощь → Проверить обновления» или «О проекте → Проверить сейчас». Приложение предлагает скачать установщик, показывает прогресс и проверяет SHA256, затем по кнопке «Установить и перезапустить» сохраняет сессию и открывает установщик Windows. GitHub в браузере не открывается. **Переход с 0.7.2 и старше на 0.9.5 нужно сделать вручную один раз** — старый updater не умеет скачивать установщик. Предупреждения Windows не обходятся; сертификата Authenticode пока нет. **Linux:** пока открывает Release для установки вручную.

## Предпросмотр Markdown и HTML

<img src="docs/assets/preview.gif" width="100%" alt="Реальная демонстрация: Markdown, обновление текста и HTML со встроенным CSS.">


Нажмите **«Просмотр»** или **⌥⌘P**: слева — исходный текст, справа — результат. Панели можно растягивать разделителем. Просмотр обновляется при вводе и работает без интернета. Поддерживаются Markdown (включая таблицы и блоки кода) и HTML со встроенным CSS. Для новой вкладки выберите нужный язык внизу окна.

Скрипты, формы, внешние ресурсы и локальные файлы из HTML не загружаются. Ссылки открываются в браузере. Предел предпросмотра — 2 МБ.

## Файлы, с которыми вы работаете

Ниже — полный набор подсветки **нативного Mac-клиента**. В **Windows/Linux 0.6** доступны текст, SQL/ksqlDB, Markdown, HTML, JavaScript/TypeScript, Python, JSON и CSS. Сближение возможностей запланировано в [дорожной карте](docs/ROADMAP.md).

Открывайте обычные текстовые файлы с любыми расширениями: `.txt`, `.log`, `.csv`, `.ini` и другие. Подсветка предусмотрена для:

| Язык / формат | Расширения |
|---|---|
| **SQL** | `.sql`, `.psql`, `.pgsql`, `.mysql`, `.ddl`, `.dml` |
| **Kafka / ksqlDB** | `.ksql`, `.ksqldb` |
| Swift | `.swift` |
| JavaScript / TypeScript | `.js`, `.jsx`, `.mjs`, `.cjs`, `.ts`, `.tsx` |
| Python | `.py`, `.pyw` |
| JSON / YAML | `.json`, `.yaml`, `.yml` |
| HTML / XML / SVG | `.html`, `.htm`, `.xml`, `.svg` |
| CSS / SCSS | `.css`, `.scss` |
| C / C++ / Objective-C | `.c`, `.h`, `.cpp`, `.hpp`, `.cc`, `.m`, `.mm` |
| Markdown / Shell | `.md`, `.markdown`, `.sh`, `.bash`, `.zsh` |

**«Язык» внизу окна** позволяет включить нужную подсветку для любого файла. **«Авто»** определяет её по расширению. Примеры: [SQL](examples/query.sql) и [ksqlDB](examples/stream.ksql).

Поддержка запросов относится к редактированию и подсветке текста. Кодировки: **UTF-8, UTF-8 BOM, UTF-16 LE/BE с BOM**. Word, PDF, Excel и другие бинарные форматы, а также Windows-1251 пока не поддерживаются.

<details>
<summary><strong>Горячие клавиши</strong></summary>

| Действие | Клавиши |
|---|---|
| Новая вкладка / открыть | ⌘N / ⌘O |
| Сохранить / сохранить как | ⌘S / ⇧⌘S |
| Закрыть вкладку | ⌘W |
| Найти / заменить | ⌘F |
| Следующее / предыдущее совпадение | ⌘G / ⇧⌘G |
| Перейти к строке | ⌘L |
| Следующая / предыдущая вкладка | ⇧⌘] / ⇧⌘[ |
| Перенос строк | ⌥⌘W |
| Размер шрифта | ⌘= / ⌘− |

</details>

<details>
<summary><strong>Восстановление сессии и ограничения</strong></summary>

При выходе через **⌘Q** сессия сохраняется локально. При закрытии отдельной изменённой вкладки можно сохранить файл, отменить закрытие или удалить изменения этой вкладки.

Файл сессии: `~/Library/Application Support/NotepadMac/session.json`. Он содержит полный текст открытых документов и доступен текущему пользователю (`0600`). Важные документы сохраняйте в обычные файлы: восстановление сессии не заменяет резервные копии.

Предел при открытии — **20 МБ**. Подсветка отключается для текстов от 500 000 UTF-16 единиц. Смешанные окончания строк нормализуются при сохранении. Подсветка — облегчённый лексический разбор; пока нет Windows DLL-плагинов, макросов, сворачивания кода, разделения редактора и поиска по папке.

</details>

<a id="support"></a>

## Сделано Ильёй. Развивается с вашей поддержкой.

Разработчик — **Илья ([starscream001](https://github.com/starscream001))**. Notepad Mac — бесплатный проект с открытым исходным кодом. Поддержка добровольная; все функции доступны каждому.

<table>
<tr>
<td width="50%" valign="top">
<h3>Поддержать через СБП</h3>
<p><strong>+7 (963) 243-31-00</strong><br>Ozon Банк</p>
<p>Сумму вы выбираете самостоятельно. В приложении откройте <strong>«Поддержать разработчика…»</strong>, чтобы скопировать номер.</p>
<p><a href="docs/SUPPORT.md">Все способы поддержки →</a></p>
</td>
<td width="50%" valign="top">
<h3>Помочь проекту</h3>
<p>Поставьте звезду репозиторию, расскажите о редакторе, сообщите об ошибке или предложите улучшение.</p>
<p><a href="https://github.com/starscream001/notepad_for_mac/issues">Обсудить идею или ошибку →</a></p>
</td>
</tr>
</table>

**MIT.** Можно использовать, изменять и распространять программу, в том числе коммерчески, сохраняя уведомление об авторстве и текст лицензии. Программа предоставляется «как есть», без гарантий.

[Полная лицензия](LICENSE) · [Пояснение на русском](docs/LICENSING.md) · [Как считаются скачивания](docs/STATS.md)

## Последние изменения

**Новое в 0.9.5.** Предпросмотр работает и в новой вкладке. В режиме «Авто» можно сразу набрать Markdown или вставить HTML и увидеть результат справа. Для заметок проекта редактор также учитывает расширение в названии вкладки. [Подробности выпуска](https://github.com/starscream001/notepad_for_mac/releases/tag/v0.9.5).

**Контакты:** [GitHub · starscream001](https://github.com/starscream001) · [Telegram · @Ilya_Manik](https://t.me/Ilya_Manik).

---

<p align="center">Notepad · macOS / Windows / Linux · <a href="LICENSE">MIT</a></p>

**Мобильная beta 0.10.0-beta.2:** исправлены выбор формата и доступность команд; предпросмотр без переименования заметки, вход/синхронизация GitHub и изменение размера рабочей области под экранную клавиатуру Android. [Мобильный релиз](https://github.com/starscream001/notepad_for_mac/releases/tag/mobile-v0.10.0-beta.2).
