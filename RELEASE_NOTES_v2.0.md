<div align="center">

# TilesOnTiles v2.0
### Windows Phone × Material You 3 — Android TV launcher

**A major release for the big screen: expressive live tiles, remote-first editing, vivid themes and flexible widgets.**

[Русский](#русский) · [English](#english) · [Скриншоты / Screenshots](https://github.com/VasechkaVR/TilesOnTiles/tree/main/docs/screenshots)

</div>

---

## Русский

TilesOnTiles v2.0 — большое обновление лаунчера для Android TV. Мы объединили плиточную эстетику Windows Phone с яркими цветами Material You и переработали управление так, чтобы основные действия были доступны с пульта.

### Главное в версии 2.0

- **Новая выдвижная панель настроек** в духе Material You 3 и Windows Phone. Навигация по пунктам адаптирована для D-pad.
- **Редактирование плиток с пульта:** круговое меню из восьми секций появляется у выбранной плитки и позволяет менять её размер и выполнять действия редактирования.
- **Перетаскивание по сетке 4×4:** перемещайте плитки, сдвигайте соседние, проверяйте допустимость позиции по коллизиям; невозможные ходы отклоняются. Изменения можно сохранить или отменить.
- **12 цветовых тем** с превью оттенков, автоматическим контрастом текста, анимацией смены темы Circular Reveal и мягким многоточечным свечением фона.
- **Настраиваемая панель виджетов:** расположение слева, справа, сверху или снизу, выбор формы и содержимого.
- **Свои виджеты на Java и BeanShell (`.bsh`)** с доступом к Canvas-контракту. Примеры и описание API — в [`WIDGET_SDK_GUIDE.md`](https://github.com/VasechkaVR/TilesOnTiles/blob/main/WIDGET_SDK_GUIDE.md).
- **Важно о безопасности:** пользовательские Java/BeanShell-скрипты выполняются внутри лаунчера и не изолированы песочницей. Запускайте только код, которому доверяете.
- **Фото-плитки «Сердце», «Звезда» и «Цветок»:** кадрирование по контуру управляется с пульта; «Цветок» вращается постоянно, у «Сердца» и «Звезды» есть контурная обводка.
- **Три стиля фокуса:** классическая рамка, анимированная волна и движущийся контур «Тире за тире».
- **Масштаб текста** и переключатель языка интерфейса **RU / EN**.
- **Строка состояния сети:** локальный IP; щит показывается при активном VPN. Значки подключённых флешек, мышей, геймпадов и прочей периферии убраны.

### Установка

Скачайте **[`TilesOnTiles-v2.0.apk`](https://github.com/VasechkaVR/TilesOnTiles/releases/download/v2.0/TilesOnTiles-v2.0.apk)**, установите APK на Android TV и управляйте лаунчером с пульта.

### Скриншоты

| Главный экран | Настройки |
|:--:|:--:|
| ![Главный экран TilesOnTiles](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/home.jpg) | ![Выдвижная панель настроек](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/settings.jpg) |

| Палитры | Стили фокуса |
|:--:|:--:|
| ![Выбор палитры](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/palettes.jpg) | ![Стили фокуса](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/focus-styles.jpg) |

| Настройка панели виджетов |
|:--:|
| ![Положение, содержимое и форма панели виджетов](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/widget-panel.jpg) |

**Автор:** [VasechkaVR](https://github.com/VasechkaVR) · [Исходный код и руководство по виджетам](https://github.com/VasechkaVR/TilesOnTiles)

---

## English

TilesOnTiles v2.0 is a major update to the Android TV launcher. It brings together the bold tile layout of Windows Phone and the expressive colour of Material You, with a redesigned experience made for the TV remote.

### Highlights

- **A new slide-out settings panel** inspired by Material You 3 and Windows Phone, with D-pad-friendly navigation.
- **Remote-first tile editing:** an eight-section radial menu appears around the selected tile for resizing and editing actions.
- **Drag tiles across the 4×4 grid:** move tiles, shift neighbours, and rely on collision checks to reject invalid placements. Save or cancel your changes.
- **12 colour themes** with shade previews, automatic text contrast, Circular Reveal theme transitions, and a soft multi-point background glow.
- **A configurable widget panel:** place it on the left, right, top or bottom, and choose its shape and content.
- **Custom Java and BeanShell (`.bsh`) widgets** using the Canvas widget contract. See [`WIDGET_SDK_GUIDE.md`](https://github.com/VasechkaVR/TilesOnTiles/blob/main/WIDGET_SDK_GUIDE.md) for the API and examples.
- **Security note:** custom Java/BeanShell scripts run inside the launcher and are not sandboxed. Only run code you trust.
- **Heart, Star and Flower photo tiles:** crop to the selected outline with the TV remote; Flower rotates continuously, while Heart and Star have contour outlines.
- **Three focus styles:** Classic Frame, animated Wave, and the moving **Dash-by-Dash** perimeter.
- **Adjustable text size** and a **Russian / English** language switch.
- **Network status:** local IP display with a shield shown when a VPN is active. USB drives, mice, gamepads and other connected peripherals are no longer shown as badges.

### Install

Download **[`TilesOnTiles-v2.0.apk`](https://github.com/VasechkaVR/TilesOnTiles/releases/download/v2.0/TilesOnTiles-v2.0.apk)**, install it on your Android TV device, and navigate with your remote.

### Screenshots

| Home screen | Settings |
|:--:|:--:|
| ![TilesOnTiles home screen](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/home.jpg) | ![Slide-out settings panel](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/settings.jpg) |

| Palettes | Focus styles |
|:--:|:--:|
| ![Colour palette selector](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/palettes.jpg) | ![Focus style selector](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/focus-styles.jpg) |

| Widget panel options |
|:--:|
| ![Widget panel position, content and shape](https://raw.githubusercontent.com/VasechkaVR/TilesOnTiles/main/docs/screenshots/widget-panel.jpg) |

**Author:** [VasechkaVR](https://github.com/VasechkaVR) · [Repository and widget documentation](https://github.com/VasechkaVR/TilesOnTiles)
