package com.example.ap1_missensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerSensores;
    private Button btnSensores;
    private SensorManager gestorSensores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerSensores = findViewById(R.id.recyclerSensores);
        btnSensores = findViewById(R.id.btnSensores);
        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        // Grid 2x2: 2 columnas
        recyclerSensores.setLayoutManager(new GridLayoutManager(this, 2));

        btnSensores.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(this, "Lista actualizadaaaa", Toast.LENGTH_SHORT).show();
        });
    }

    private void cargarSensores() {
        List<Sensor> todos = gestorSensores.getSensorList(Sensor.TYPE_ALL);

        SensorAdapter adaptador = new SensorAdapter(todos);
        recyclerSensores.setAdapter(adaptador);
    }

}
