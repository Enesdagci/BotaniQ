package com.example.bitkitakip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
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
    private EditText watering_plant;
    private Button button_save;
    private Button button_return;
    public static final String EXTRA_ID = "plant_id";
    private long plantId = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.plant_add);

        db = new DatabaseHelper(this);

        name_plant = findViewById(R.id.plants_name);
        type_plant = findViewById(R.id.plants_types);
        watering_plant = findViewById(R.id.plants_watering);

        button_save = findViewById(R.id.buttonSavePlant);
        button_return = findViewById(R.id.buttonReturnAP);

        plantId = getIntent().getLongExtra(EXTRA_ID, -1);

        if (plantId != -1){
            String[] plant = db.getPlant(plantId);
            if (plant != null){
                name_plant.setText(plant[1]);
                type_plant.setText(plant[2]);
                watering_plant.setText(plant[3]);
                TextView title = findViewById(R.id.plantAddTitle);
                title.setText(R.string.textPlantEdit);
            }
        }

        button_save.setOnClickListener(v -> {
            String name = name_plant.getText().toString().trim();
            String type = type_plant.getText().toString().trim();
            String watering = watering_plant.getText().toString().trim();
            if (name.isEmpty() || type.isEmpty() || watering.isEmpty()){
                Toast.makeText(this, R.string.plantAddWarning,
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int water = Integer.parseInt(watering);
            if (water < 1 || 30 < water){
                Toast.makeText(this, R.string.plantWaterWarning,
                        Toast.LENGTH_SHORT).show();
                return;
            }
            if (plantId == -1) {
                db.addPlant(name, type, watering);
                Toast.makeText(this, R.string.plantAddedSuccessful, Toast.LENGTH_SHORT).show();
                name_plant.setText("");
                type_plant.setText("");
                watering_plant.setText("");
            }else {
                db.updatePlant(plantId,name,type,watering);
                Toast.makeText(this, R.string.textPlantUpdate, Toast.LENGTH_SHORT).show();
                finish();
            }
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