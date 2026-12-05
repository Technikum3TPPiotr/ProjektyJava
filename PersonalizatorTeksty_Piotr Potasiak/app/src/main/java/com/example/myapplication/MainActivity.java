
package com.example.personalizatortekstu;

import android.os.Bundle;
import android.graphics.Color;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvText;
    Button btnChangeText;
    Button btnChangeColor;
    Button btnChangeBg;
    SwitchCompat switchNight;
    LinearLayout rootLayout;
    LinearLayout cardLayou;

    int numerTekstu = 0;
    int numerKoloru = 0;
    int numerTla = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvText = findViewById(R.id.tvText);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnChangeColor = findViewById(R.id.btnChangeColor);
        btnChangeBg = findViewById(R.id.btnChangeBg);
        switchNight = findViewById(R.id.switchNight);

        rootLayout = findViewById(R.id.rootLayout);
        cardLayou = findViewById(R.id.cardLayou);

        btnChangeText.setOnClickListener(v -> {
            numerTekstu++;

            if (numerTekstu == 1) {
                tvText.setText("Milego dnia!");
            } else if (numerTekstu == 2) {
                tvText.setText("Android Studio jest super!");
            } else {
                tvText.setText("Witaj w personalizatorze tekstu!");
                numerTekstu = 0;
            }
        });

        btnChangeColor.setOnClickListener(v -> {
            numerKoloru++;

            if (numerKoloru == 1) {
                tvText.setTextColor(Color.RED);
            } else if (numerKoloru == 2) {
                tvText.setTextColor(Color.BLUE);
            } else if (numerKoloru == 3) {
                tvText.setTextColor(Color.GREEN);
            } else {
                tvText.setTextColor(Color.BLACK);
                numerKoloru = 0;
            }
        });

        btnChangeBg.setOnClickListener(v -> {
            numerTla++;

            if (numerTla == 1) {
                rootLayout.setBackgroundResource(R.drawable.tlo2);
            } else if (numerTla == 2) {
                rootLayout.setBackgroundResource(R.drawable.tlo3);
            } else {
                rootLayout.setBackgroundResource(R.drawable.tlo1);
                numerTla = 0;
            }
        });

        switchNight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cardLayou.setBackgroundColor(Color.DKGRAY);
                tvText.setTextColor(Color.WHITE);
            } else {
                cardLayou.setBackgroundResource(R.color.card_bg);
                tvText.setTextColor(getColor(R.color.text_color));
            }
        });
    }
}
