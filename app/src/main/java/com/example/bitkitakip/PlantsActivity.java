package com.example.bitkitakip;
import android.os.Bundle;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.plants);
        lists = findViewById(R.id.recyclerPlants);
        db = new DatabaseHelper(this);

        lists.setLayoutManager(new LinearLayoutManager(this));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        refreshList();
    }
    private void refreshList(){
        lists.setAdapter(new PlantAdapter(db.allPlants(), id -> {
            db.deletePlant(id);
            Toast.makeText(this,R.string.plantDeleted, Toast.LENGTH_SHORT).show();
            refreshList();
        }));
    }
}