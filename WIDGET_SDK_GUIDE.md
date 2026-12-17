# TilesOnTiles Widget SDK — руководство пользователя

> **<span style="color:red">⚠️ Внимание! Кастомные виджеты исполняют сторонний код внутри лаунчера и могут быть опасны — через непроверенные скрипты можно подхватить вирус или потерять данные. Используйте только проверенные виджеты из надёжных источников и на свой страх и риск.</span>**


> Статус реализации: приложение создаёт `/sdcard/TilesOnTiles/widgets/`, помещает туда два шаблона BeanShell и может запускать выбранный пользователем `.bsh`-скрипт после явного подтверждения. Интерфейс Canvas и примеры описывают доступный скрипту контракт. Это **не песочница**: BeanShell может обращаться к Java API, а разрешения и доступ к файлам зависят от Android и устройства. Запускайте только код, которому доверяете.

## 1. Подготовка

При первом запуске приложение создаёт каталог `TilesOnTiles/widgets` во внешнем хранилище, если ОС разрешает доступ. В нём появляются `opencode_status.bsh` и `custom_clock.bsh`; существующие файлы не перезаписываются. Создайте UTF-8 текстовый файл с расширением `.bsh`, редактируйте его на компьютере и скопируйте в каталог. Для Android 11+ фактическая доступность общей папки зависит от версии ОС и модели приставки.

## 2. Контракт виджета (планируемый BeanShell API)

При запуске SDK должен передать скрипту переменные:

* `int width`, `int height` — ширина и высота области в пикселях Canvas.
* `String shapeType` — `RECTANGLE`, `CAPSULE`, `SCALLOP` или `ROUNDED_SQUARE`.
* `Path clipPath` — геометрия клипа контейнера. Для ограничения рисунка вызовите `canvas.save(); canvas.clipPath(clipPath); ...; canvas.restore();`.
* `int primaryColor`, `surfaceColor`, `textColor` — цвета текущей палитры в формате Android ARGB `0xAARRGGBB`.
* `Canvas canvas` — Canvas данной области; координаты начинаются в левом верхнем углу, единица — физический пиксель.
* `Paint paint` — рекомендуемый объект Paint; настройте его перед каждой операцией.

SDK обязан ограничивать время выполнения, перехватывать исключения и показывать компактное сообщение об ошибке внутри области виджета. Обычный `try/catch` не является песочницей безопасности. BeanShell позволяет вызывать Java API; поэтому для реальной защиты необходим отдельный ограниченный API/процесс и запрет произвольных классов.

## 3. Рисование Canvas

Полезные методы Android Canvas: `drawColor(color)`, `drawRect(left, top, right, bottom, paint)`, `drawRoundRect(rect, rx, ry, paint)`, `drawCircle(cx, cy, radius, paint)`, `drawLine(x1, y1, x2, y2, paint)`, `drawText(text, x, baseline, paint)`, `drawPath(path, paint)`. Для текста `y` задаёт baseline. Стиль задаётся `paint.setStyle(Paint.Style.FILL)` или `STROKE`; цвет — `paint.setColor(...)`, размер текста — `paint.setTextSize(...)`, ширина линии — `paint.setStrokeWidth(...)`.

Всегда используйте координаты относительно `width`/`height`, проверяйте нулевые размеры, не создавайте Bitmap/объекты крупного размера на каждом кадре и не делайте сеть/файловый ввод-вывод в `onDraw`. Для анимации готовый виджет должен перерисываться с ограниченной частотой, например 1–4 раза в секунду.

## 4. Формы и масштабирование

`clipPath` описывает фактическую форму контейнера. Рисование внутри `save/clipPath/restore` автоматически обрезается. Если виджет рассчитывает свои собственные углы, масштабируйте радиус пропорционально `Math.min(width,height)`. Размер области может измениться при повороте экрана, настройке сетки или перемещении виджета; не сохраняйте старые размеры как константы.

## 5. Система, сеть и безопасность

Сетевые запросы требуют `INTERNET`, должны выполняться вне UI-потока, иметь таймауты и обрабатывать отсутствие сети. Не включайте секреты/пароли в скрипты и не отправляйте персональные данные. Доступ к датчикам и системной информации может требовать разрешений или быть запрещён Android. Избегайте `Runtime.exec`, рефлексии, записи системных файлов и бесконечных циклов. Подтверждение запуска не ограничивает возможности скрипта.

## 6. Примеры

### Пример A — OpenCode Status (`opencode_status.bsh`)

```java
// Статическая статус-карточка. Контракт SDK передаёт canvas, paint,
// width/height и палитровые цвета.
canvas.save();
canvas.clipPath(clipPath);
paint.setStyle(android.graphics.Paint.Style.FILL);
paint.setColor(surfaceColor);
canvas.drawColor(surfaceColor);
paint.setColor(primaryColor);
canvas.drawRoundRect(new android.graphics.RectF(12, 12, width - 12, height - 12), 20, 20, paint);
paint.setColor(textColor);
paint.setTextSize(Math.max(14, height * 0.12));
canvas.drawText("OpenCode", width * 0.08, height * 0.46, paint);
paint.setTextSize(Math.max(11, height * 0.075));
canvas.drawText("Состояние: готов", width * 0.08, height * 0.68, paint);
canvas.restore();
```

### Пример B — часы (`custom_clock.bsh`)

```java
// Форматирование времени — лёгкая операция. Для обновления раз в минуту
// хост должен планировать перерисовку; не создавайте собственный вечный цикл.
canvas.save();
canvas.clipPath(clipPath);
paint.setColor(surfaceColor);
canvas.drawColor(surfaceColor);
paint.setColor(primaryColor);
paint.setStyle(android.graphics.Paint.Style.STROKE);
paint.setStrokeWidth(Math.max(2, width * 0.012));
canvas.drawCircle(width / 2, height / 2, Math.min(width, height) * 0.38, paint);
paint.setStyle(android.graphics.Paint.Style.FILL);
paint.setColor(textColor);
paint.setTextAlign(android.graphics.Paint.Align.CENTER);
paint.setTextSize(Math.min(width, height) * 0.19);
String time = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(new java.util.Date());
canvas.drawText(time, width / 2, height * 0.55, paint);
canvas.restore();
```

### Пример C — индикатор нагрузки (демо)

```java
// Демо без чтения системных файлов: уровень можно заменить значением,
// которое безопасно передал хост. Не парсите /proc в каждом кадре.
float level = 0.68f;
level = Math.max(0, Math.min(1, level));
canvas.save();
canvas.clipPath(clipPath);
paint.setColor(surfaceColor);
canvas.drawColor(surfaceColor);
float left = width * 0.1f, right = width * 0.9f;
float top = height * 0.42f, bottom = height * 0.58f;
paint.setStyle(android.graphics.Paint.Style.FILL);
paint.setColor(primaryColor);
canvas.drawRoundRect(new android.graphics.RectF(left, top, right, bottom), (bottom-top)/2, (bottom-top)/2, paint);
paint.setColor(textColor);
canvas.drawRoundRect(new android.graphics.RectF(left, top, left + (right-left)*level, bottom), (bottom-top)/2, (bottom-top)/2, paint);
paint.setTextSize(height * 0.12f);
canvas.drawText("Нагрузка " + Math.round(level*100) + "%", left, height*0.78f, paint);
canvas.restore();
```

## 7. Диагностика

Проверьте синтаксис и кодировку UTF-8. Если runtime сообщает ошибку, временно удалите последние добавленные строки и проверьте, что все `save()` имеют соответствующие `restore()`. Скрипты не должны блокировать UI. До включения официального SDK рассматривайте `.bsh` файлы только как учебные текстовые шаблоны.
