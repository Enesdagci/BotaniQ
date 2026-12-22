package com.example.bitkitakip;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class PlantsActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private RecyclerView lists;
    private Button button_return;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.plants);
        lists = findViewById(R.id.recyclerPlants);
        button_return = findViewById(R.id.buttonReturnP);
        db = new DatabaseHelper(this);

        lists.setLayoutManager(new LinearLayoutManager(this));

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

    @Override
    protected void onResume(){
        super.onResume();
        refreshList();
    }
    private void refreshList(){
        lists.setAdapter(new PlantAdapter(db.allPlants(),
                id -> {
            db.deletePlant(id);
            Toast.makeText(this,R.string.plantDeleted, Toast.LENGTH_SHORT).show();
            refreshList();
            },
                id -> {
            Intent intent = new Intent(this, PlantAddActivity.class);
            intent.putExtra(PlantAddActivity.EXTRA_ID, id);
            startActivity(intent);
            },
                id -> {
                    Intent intent = new Intent(this, PlantAddActivity.class);
                    intent.putExtra(PlantAddActivity.EXTRA_ID, id);
                    startActivity(intent);
                }
        ));
    }
}