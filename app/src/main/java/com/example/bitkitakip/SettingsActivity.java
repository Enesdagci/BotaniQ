package com.example.bitkitakip;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

public class SettingsActivity extends AppCompatActivity {
    public static final String SETTING_FILE = "settings";
    private Button returnButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.settings);
        returnButton = findViewById(R.id.backSetting);

        SharedPreferences sp = getSharedPreferences(SETTING_FILE, MODE_PRIVATE);
        int opening = sp.getInt("openingCount",0) + 1;
        sp.edit().putInt("openingCount", opening).apply();

        if (opening == 1){
            Toast.makeText(this, R.string.settingWelcome, Toast.LENGTH_LONG).show();
        }

        MaterialSwitch themeSwitch = findViewById(R.id.themeSwitch);
        boolean night = sp.getBoolean("NightTheme",false);
        themeSwitch.setChecked(night);

        AppCompatDelegate.setDefaultNightMode(night
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);

        themeSwitch.setOnCheckedChangeListener((btn, selected) -> {
            sp.edit().putBoolean("NightTheme", selected).apply();
            AppCompatDelegate.setDefaultNightMode(selected
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);
        });

        returnButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}