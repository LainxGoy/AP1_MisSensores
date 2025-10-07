package com.example.ap1_missensores;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.ViewHolder> {

    private List<Sensor> listaSensores;

    public SensorAdapter(List<Sensor> listaSensores) {
        this.listaSensores = listaSensores;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensor, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Sensor sensor = listaSensores.get(position);
        holder.tvNombre.setText("Nombre: " + sensor.getName());
        holder.tvTipo.setText("Tipo: " + sensor.getType());
        holder.tvProveedor.setText("Proveedor: " + sensor.getVendor());
        holder.tvVersion.setText("Versión: " + sensor.getVersion());
    }

    @Override
    public int getItemCount() {
        return listaSensores.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTipo, tvProveedor, tvVersion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreSensor);
            tvTipo = itemView.findViewById(R.id.tvTipoSensor);
            tvProveedor = itemView.findViewById(R.id.tvProveedorSensor);
            tvVersion = itemView.findViewById(R.id.tvVersionSensor);
        }
    }
}
