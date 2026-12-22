package com.example.bitkitakip;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PlantAdapter extends
        RecyclerView.Adapter<PlantAdapter.PlantHolder> {

    public interface DeleteListener {void delete(long id);}
    public interface UpdateListener {void update(long id);}
    public interface WaterListener {void water(long id);}
    private final List<String[]> plants;
    private final DeleteListener listener_delete;
    private final UpdateListener listener_update;
    private final WaterListener listener_water;
    public PlantAdapter(List<String[]> plant, DeleteListener deleteListener, UpdateListener updateListener, WaterListener waterListener){
        plants = plant;
        listener_delete = deleteListener;
        listener_update = updateListener;
        listener_water = waterListener;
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

        int interval = Integer.parseInt(plant[3]);
        // plant[4] yani veritabanı 4. sütun (Son sulama tarihi) tarihi kaydeder ama 1970ten itibaren ms olarak kayıt çevrimi yap gün olarak
        if (plant[4] == null){
            holder.wateredButton.setText(R.string.textNeverWater);
            holder.wateredPText.setText(R.string.textNeverWater);
        }else {
            long last_water = Long.parseLong(plant[4]);
            long day = (System.currentTimeMillis() - last_water) / (1000L * 60 * 60 * 24); // L eklenmezse integer overflow - eksiye kayma

            Context context = holder.itemView.getContext();
            String last_water_date = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date(last_water));
            if (day >= interval){
                holder.wateredPText.setText(context.getString(R.string.textDate, last_water_date));
            }else {
                holder.wateredPText.setText(context.getString(R.string.textNextWater, last_water_date, interval - day));
            }
        }

        holder.itemView.setOnClickListener(v -> {
            listener_update.update(Long.parseLong(plant[0]));
        });
        holder.itemView.setOnLongClickListener(v -> {
            listener_delete.delete(Long.parseLong(plant[0]));
            return true;
        });
        holder.wateredButton.setOnClickListener(v -> {
            listener_water.water(Long.parseLong(plant[0]));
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
        TextView wateredPText;
        Button  wateredButton;
        PlantHolder(View view){
            super(view);
            nameText = view.findViewById(R.id.namePlant);
            typeText = view.findViewById(R.id.typePlant);
            waterText = view.findViewById(R.id.waterPlant);
            wateredPText = view.findViewById(R.id.lastWatered);
            wateredButton = view.findViewById(R.id.lastWateredButton);
        }
    }
}