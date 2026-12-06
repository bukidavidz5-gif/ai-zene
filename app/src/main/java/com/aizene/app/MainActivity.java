
package com.aizene.app;

import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int background = Color.rgb(16, 16, 20);
    int purple = Color.rgb(155, 92, 255);
    int white = Color.WHITE;

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(background);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 30);

        scroll.addView(layout);
        setContentView(scroll);

        addText("🎵 AI ZENE", 32, purple, true);
        addText("A zene összeköt minket.", 17, white, false);

        addSpace(30);

        addText("Felfedezés", 24, white, true);
        addText("Találd meg a következő kedvenc zenédet!",
                14, Color.LTGRAY, false);

        addSpace(20);

        addButton("▶  ZENÉK MEGNYITÁSA");
        addButton("🎧  AI ZENE KÉSZÍTÉSE");
        addButton("⬆  SAJÁT ZENE FELTÖLTÉSE");
        addButton("♥  KEDVENCEIM");
        addButton("👤  PROFILOM");

        addSpace(30);

        addText("AI ZENE", 14, purple, true);
        addText("Create • Listen • Share",
                13, Color.LTGRAY, false);
    }

    private void addText(String value, int size,
                         int color, boolean bold) {

        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);

        if (bold) {
            text.setTypeface(null, Typeface.BOLD);
        }

        text.setPadding(0, 8, 0, 8);
        layout.addView(text);
    }

    private void addSpace(int height) {
        View space = new View(this);
        layout.addView(space,
                new LinearLayout.LayoutParams(
                        1, height));
    }

    private void addButton(String value) {

        Button button = new Button(this);
        button.setText(value);
        button.setTextColor(white);
        button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(42, 35, 58)));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, 60);

        params.setMargins(0, 8, 0, 8);

        layout.addView(button, params);

        button.setOnClickListener(v ->
                Toast.makeText(this,
                        "A funkció fejlesztés alatt áll!",
                        Toast.LENGTH_SHORT).show());
    }
}
