package com.example.bitkitakip;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlantAdapter extends
        RecyclerView.Adapter<PlantAdapter.PlantHolder> {
    private final List<String[]> plants;
    public PlantAdapter(List<String[]> plants){
        this.plants = plants;
    }
    @Override
    public PlantHolder onCreateViewHolder(
            ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant,parent,false);
        return new PlantHolder(view);
    }
    @Override
    public void onBindViewHolder(
            PlantHolder holder, int index) {
        String[] plant = plants.get(index);
        holder.nameText.setText(plant[0]);
    }
    @Override
    public int getItemCount(){
        return plants.size();
    }
    static class PlantHolder extends RecyclerView.ViewHolder{
        TextView nameText;
        PlantHolder(View view){
            super(view);
            nameText = view.findViewById(R.id.namePlant);
        }
    }
}