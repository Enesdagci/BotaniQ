package com.example.bitkitakip;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class PlantsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.plants);

        List<String[]> plants = new ArrayList<>();
        plants.add(new String[]{"Çam"});
        plants.add(new String[]{"çınar"});
        plants.add(new String[]{"nide"});
        plants.add(new String[]{"ıhlamur"});
        plants.add(new String[]{"ladin"});
        plants.add(new String[]{"gül"});
        plants.add(new String[]{"paptya"});

        RecyclerView list = findViewById(R.id.recyclerPlants);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new PlantAdapter(plants));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}