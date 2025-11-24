package com.example.android.hellosharedprefs;

import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity; // <-- Ми використовуємо стару бібліотеку, як і решта проєкту
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

// Це наша нова Activity
public class SettingsActivity extends AppCompatActivity {

    // Ключі та назва файлу мають бути ТАКІ САМІ,
    // як і в MainActivity, щоб ми працювали з тим самим файлом налаштувань.
    private final String COUNT_KEY = "count";
    private final String COLOR_KEY = "color";
    private String sharedPrefFile =
            "com.example.android.hellosharedprefs";

    private SharedPreferences mPreferences;

    // View з макета
    private EditText mCountEditText;
    private View mColorPreview;

    // Тимчасові змінні для збереження
    private int mCount = 0;
    private int mColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- ВАЖЛИВО ---
        // Цей рядок "R.layout.activity_settings" буде ЧЕРВОНИМ.
        // Це нормально! Помилка зникне після Кроку 2.
        setContentView(R.layout.activity_settings);
        // ---

        // Ініціалізуємо
        mCountEditText = findViewById(R.id.count_edittext);
        mColorPreview = findViewById(R.id.color_preview);
        mPreferences = getSharedPreferences(sharedPrefFile, MODE_PRIVATE);

        // Завантажуємо поточні налаштування
        loadPreferences();
    }

    /**
     * Завантажує збережені налаштування і показує їх в UI.
     */
    private void loadPreferences() {
        // Отримуємо збережений лічильник
        mCount = mPreferences.getInt(COUNT_KEY, 0);
        mCountEditText.setText(String.valueOf(mCount));

        // Отримуємо збережений колір
        int defaultColor = ContextCompat.getColor(this, R.color.default_background);
        mColor = mPreferences.getInt(COLOR_KEY, defaultColor);
        mColorPreview.setBackgroundColor(mColor);
    }

    /**
     * Обробник для кнопок кольору.
     */
    public void changeBackground(View view) {
        // Отримуємо колір кнопки
        int color = ((ColorDrawable) view.getBackground()).getColor();
        // Оновлюємо тимчасову змінну
        mColor = color;
        // Оновлюємо прев'ю
        mColorPreview.setBackgroundColor(color);
    }

    /**
     * Обробник для кнопки Save.
     */
    public void saveSettings(View view) {
        // Отримуємо редактор
        SharedPreferences.Editor preferencesEditor = mPreferences.edit();

        try {
            // 1. Зберегти лічильник
            String countString = mCountEditText.getText().toString();
            mCount = Integer.parseInt(countString);
            preferencesEditor.putInt(COUNT_KEY, mCount);

            // 2. Зберегти колір
            preferencesEditor.putInt(COLOR_KEY, mColor);

            // 3. Застосувати
            preferencesEditor.apply();

            Toast.makeText(this, "Settings saved", Toast.LENGTH_SHORT).show();

            // 4. Закрити Activity і повернутися в MainActivity
            finish();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid count!", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    /**
     * Обробник для кнопки Reset.
     */
    public void resetSettings(View view) {
        SharedPreferences.Editor preferencesEditor = mPreferences.edit();
        preferencesEditor.clear();
        preferencesEditor.apply();
        Toast.makeText(this, "Settings reset", Toast.LENGTH_SHORT).show();
        finish();
    }
}