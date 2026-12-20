package com.example.bitkitakip;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlantAdapter extends
        RecyclerView.Adapter<PlantAdapter.PlantHolder> {

    public interface DeleteListener {void delete(long id);}
    private final List<String[]> plants;
    private final DeleteListener listener;
    public PlantAdapter(List<String[]> plant, DeleteListener listen){
        plants = plant;
        listener = listen;
    }

    @Override
    public PlantHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant,parent,false);
        return new PlantHolder(view);
    }
    @Override
    public void onBindViewHolder(PlantHolder holder, int index){
        String[] plant = plants.get(index);
        holder.nameText.setText(plant[1]);
        holder.typeText.setText(plant[2]);
        holder.waterText.setText(plant[3]);

        holder.itemView.setOnLongClickListener(v -> {
            listener.delete(Long.parseLong(plant[0]));
            return true;
        });
    }
    @Override
    public int getItemCount(){
        return plants.size();
    }
    static class PlantHolder extends RecyclerView.ViewHolder{
        TextView nameText;
        TextView typeText;
        TextView waterText;
        PlantHolder(View view){
            super(view);
            nameText = view.findViewById(R.id.namePlant);
            typeText = view.findViewById(R.id.typePlant);
            waterText = view.findViewById(R.id.waterPlant);
        }
    }
}