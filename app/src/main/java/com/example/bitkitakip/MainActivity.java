package com.example.bitkitakip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button plantsButton;
    private Button addPlantButton;
    private Button settingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        plantsButton = findViewById(R.id.buttonPlants);
        addPlantButton = findViewById(R.id.buttonAddPlant);
        settingsButton = findViewById(R.id.buttonSettings);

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
}