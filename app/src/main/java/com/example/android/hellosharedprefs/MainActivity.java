
package com.example.android.hellosharedprefs;

// Додано імпорт для Intent (щоб запускати нову Activity)
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    // Current count
    private int mCount = 0;
    // Current background color
    private int mColor;
    // Text view to display both count and color
    private TextView mShowCountTextView;

    // Ключі та назва файлу (мають співпадати з SettingsActivity)
    private final String COUNT_KEY = "count";
    private final String COLOR_KEY = "color";
    private SharedPreferences mPreferences;
    private String sharedPrefFile =
            "com.example.android.hellosharedprefs";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        mShowCountTextView = findViewById(R.id.count_textview);

        // Ініціалізуємо SharedPreferences
        mPreferences = getSharedPreferences(
                sharedPrefFile, MODE_PRIVATE);

        // Завантажуємо налаштування при першому запуску
        // Ми винесли цей код в окремий метод
        loadPreferences();
    }


    @Override
    protected void onResume() {
        super.onResume();
        // Завантажуємо налаштування
        loadPreferences();
    }

    private void loadPreferences() {
        // Отримуємо колір за замовчуванням
        mColor = ContextCompat.getColor(this,
                R.color.default_background);

        // Читаємо налаштування з файлу
        mCount = mPreferences.getInt(COUNT_KEY, 0);
        mShowCountTextView.setText(String.format("%s", mCount));
        mColor = mPreferences.getInt(COLOR_KEY, mColor);
        mShowCountTextView.setBackgroundColor(mColor);
    }

    public void changeBackground(View view) {
        int color = ((ColorDrawable) view.getBackground()).getColor();
        mShowCountTextView.setBackgroundColor(color);
        mColor = color;
    }

    public void countUp(View view) {
        mCount++;
        mShowCountTextView.setText(String.format("%s", mCount));
    }

    public void reset(View view) {
        // Reset count
        mCount = 0;
        mShowCountTextView.setText(String.format("%s", mCount));

        // Reset color
        mColor = ContextCompat.getColor(this,
                R.color.default_background);
        mShowCountTextView.setBackgroundColor(mColor);

        // --- КОД ОЧИЩЕННЯ PREFERENCES ВИДАЛЕНО ЗВІДСИ ---
    }

    public void launchSettings(View view) {
        Intent intent = new Intent(this, SettingsActivity.class);
        startActivity(intent);
    }
}