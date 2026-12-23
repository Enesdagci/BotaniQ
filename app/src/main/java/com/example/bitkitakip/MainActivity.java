package com.example.bitkitakip;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Button plantsButton;
    private Button addPlantButton;
    private Button settingsButton;
    private TextView weatherText;
    private static final String ADDRESS = "https://api.open-meteo.com/v1/forecast?latitude=40.55&longitude=34.95&current=temperature_2m,weather_code";
    private ProgressBar loadings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        plantsButton = findViewById(R.id.buttonPlants);
        addPlantButton = findViewById(R.id.buttonAddPlant);
        settingsButton = findViewById(R.id.buttonSettings);

        loadings = findViewById(R.id.loading);
        weatherText = findViewById(R.id.textWeather);
        loadWeather();

        SharedPreferences sp = getSharedPreferences(SettingsActivity.SETTING_FILE,MODE_PRIVATE);
        boolean night = sp.getBoolean("NightTheme", false);
        AppCompatDelegate.setDefaultNightMode(night
            ? AppCompatDelegate.MODE_NIGHT_YES
            : AppCompatDelegate.MODE_NIGHT_NO);

        plantsButton.setOnClickListener(v ->{
            Intent intent = new Intent(this, PlantsActivity.class);
            startActivity(intent);
        });

        addPlantButton.setOnClickListener(v ->{
            Intent intent = new Intent(this, PlantAddActivity.class);
            startActivity(intent);
        });

        settingsButton.setOnClickListener(v ->{
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void loadWeather(){
        loadings.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                String json = WeatherService.getData(ADDRESS);
                String[] weather = WeatherService.parse(json);
                int code = Integer.parseInt(weather[1]);

                runOnUiThread(()-> {
                    loadings.setVisibility(View.GONE);
                    weatherText.setText(getString(R.string.weatherFormat, getString(R.string.defaultCity), weather[0], describeWeather(code)));

                });

            } catch (Exception e) {
                Log.e("NETWORK", "Network Eror", e);
                runOnUiThread(() -> {
                    loadings.setVisibility(View.GONE);
                    Toast.makeText(this, R.string.dataWarning,Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
    private String describeWeather(int code){
        if (code == 0)return getString(R.string.weatherClear);
        else if (code <= 3) return getString(R.string.weatherCloudy);
        else if (45 <= code && code <= 48 ) return getString(R.string.weatherFog);
        else if (51 <= code && code <= 70) return getString(R.string.weatherRain);
        else if (71 <= code && code <= 86) return getString(R.string.weatherSnow);
        else if (95 <= code && code <= 99) return getString(R.string.weatherStorm);
        else return getString(R.string.weatherUnknown);
    }
}