package dev.eltex.tiles;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/** TV-friendly widget panel preferences. */
public final class WidgetOptions {
  private WidgetOptions() {}

  public static void show(Context context, SharedPreferences prefs, Runnable changed) {
    LinearLayout panel = new LinearLayout(context);
    panel.setPadding(28, 20, 28, 20);
    panel.setOrientation(LinearLayout.VERTICAL);
    panel.setBackgroundColor(0xff202631);
    TextView heading = new TextView(context);
    heading.setText("ПАНЕЛЬ ВИДЖЕТОВ");
    heading.setTextSize(24);
    heading.setTextColor(Color.WHITE);
    panel.addView(heading);
    addChoice(context, panel, "Расположение панели", new String[]{"Право", "Лево", "Верх", "Низ"}, "widgetPosition", prefs, changed);
    addChoice(context, panel, "Содержимое слотов", new String[]{"CPU + RAM", "Часы", "Внешний .bsh"}, "widgetContent", prefs, changed);
    addChoice(context, panel, "Форма контейнера", new String[]{"Прямоугольник", "Капсула M3", "Цветок / Scallop", "Скруглённый квадрат"}, "widgetShape", prefs, changed);
    new AlertDialog.Builder(context).setTitle("Панель виджетов").setView(panel).setPositiveButton("Готово", (d, w) -> {}).show();
  }

  private static void addChoice(Context context, LinearLayout root, String title, String[] values, String key, SharedPreferences prefs, Runnable changed) {
    TextView row = new TextView(context);
    row.setText(title + " · " + values[Math.max(0, Math.min(values.length - 1, prefs.getInt(key, 0)))]);
    row.setTextColor(Color.WHITE);
    row.setTextSize(18);
    row.setFocusable(true);
    row.setFocusableInTouchMode(true);
    row.setPadding(8, 16, 8, 16);
    root.addView(row);
    row.setOnClickListener(v -> new AlertDialog.Builder(context).setTitle(title).setSingleChoiceItems(values, prefs.getInt(key, 0), (dialog, selected) -> {
      prefs.edit().putInt(key, selected).apply();
      if ("widgetContent".equals(key) && selected != 2) prefs.edit().remove("activeWidgetPath").apply();
      row.setText(title + " · " + values[selected]);
      dialog.dismiss();
      changed.run();
    }).setNegativeButton("Отмена", null).show());
  }
}
