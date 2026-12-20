package com.example.bitkitakip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlantAddActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private EditText name_plant;
    private EditText type_plant;
    private Button button_save;
    private Button button_return;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.plant_add);

        db = new DatabaseHelper(this);
        name_plant = findViewById(R.id.plants_name);
        type_plant = findViewById(R.id.plants_types);
        button_save = findViewById(R.id.buttonSavePlant);
        button_return = findViewById(R.id.buttonReturnAP);

        button_save.setOnClickListener(v -> {
            String name = name_plant.getText().toString().trim();
            String type = type_plant.getText().toString().trim();
            if (name.isEmpty() || type.isEmpty()){
                Toast.makeText(this, R.string.plantAddWarning,
                        Toast.LENGTH_SHORT).show();
                return;
            }
            db.addPlant(name, type);
            Toast.makeText(this,R.string.plantAddedSuccessful,Toast.LENGTH_SHORT).show();
            name_plant.setText("");
            type_plant.setText("");

        });
        button_return.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}