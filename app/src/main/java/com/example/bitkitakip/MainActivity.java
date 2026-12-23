package com.example.bitkitakip;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private Button plantsButton;
    private Button addPlantButton;
    private Button settingsButton;
    private TextView weatherText;
    private static final String ADDRESS = "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&current=temperature_2m,weather_code";
    private static final double COR_LAT = 40.55; // Çorum Konumları
    private static final double COR_LON = 34.95; // Çorum Konumları
    private ProgressBar loadings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences sp = getSharedPreferences(SettingsActivity.SETTING_FILE,MODE_PRIVATE);
        boolean night = sp.getBoolean("NightTheme", false);
        AppCompatDelegate.setDefaultNightMode(night
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        plantsButton = findViewById(R.id.buttonPlants);
        addPlantButton = findViewById(R.id.buttonAddPlant);
        settingsButton = findViewById(R.id.buttonSettings);

        loadings = findViewById(R.id.loading);
        weatherText = findViewById(R.id.textWeather);
        if (savedInstanceState == null){
            locationList();
        }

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

        weatherText.setOnClickListener(v -> locationList());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void loadWeather(double latitude, double longitude, String city){
        String url = String.format(Locale.US, ADDRESS, latitude, longitude);
        loadings.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                String json = WeatherService.getData(url);
                String[] weather = WeatherService.parse(json);
                int code = Integer.parseInt(weather[1]);

                runOnUiThread(()-> {
                    loadings.setVisibility(View.GONE);
                    weatherText.setText(getString(R.string.weatherFormat, city, weather[0], describeWeather(code)));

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
    private final ActivityResultLauncher<String> getPermission = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            yes -> {
                if (yes){
                    readLocation();
                }else {
                    Toast.makeText(this,R.string.denyLocation, Toast.LENGTH_SHORT).show();
                    loadWeather(COR_LAT, COR_LON, getString(R.string.defaultCity));
                }
            }
    );
    private  void locationList(){
    String permission = Manifest.permission.ACCESS_COARSE_LOCATION;
        if (ContextCompat.checkSelfPermission(this,permission) == PackageManager.PERMISSION_GRANTED){
            readLocation();
        } else {
            getPermission.launch(permission);
        }
    }
    private void readLocation(){
        LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
        Location location= null;
        try {
             location= lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
        } catch (Exception e){
            Log.e("Location","konum izni yok",e);
        }

        if (location == null){
            Toast.makeText(this,R.string.unknowLocation, Toast.LENGTH_SHORT).show();
            loadWeather(COR_LAT, COR_LON, getString(R.string.defaultCity));
            return;
        }
        loadWeather(location.getLatitude(),location.getLongitude(),getString(R.string.currentLocation));
    }
}