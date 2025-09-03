package com.example.inventario_interactivo_personaje;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ImageView basePersonaje, personajeSombrero, personajeCamisa, personajePantalon, personajeZapatos;
    private Spinner spinnerCategorias;
    private RecyclerView recyclerRopa;
    private List<ItemRopa> listaRopa;
    private RopaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Imagenes del personaje
        basePersonaje = findViewById(R.id.basePersonaje);
        personajeSombrero = findViewById(R.id.personajeSombrero);
        personajeCamisa = findViewById(R.id.personajeCamisa);
        personajePantalon = findViewById(R.id.personajePantalon);
        personajeZapatos = findViewById(R.id.personajeZapatos);

        spinnerCategorias = findViewById(R.id.spinnerCategorias);
        recyclerRopa = findViewById(R.id.recyclerRopa);

        // Spinner
        String[] categorias = {"Todos", "Sombrero", "Camisa", "Pantalones", "Zapatos"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categorias);
        spinnerCategorias.setAdapter(spinnerAdapter);

        // Lista de ropa
        listaRopa = new ArrayList<>();
        cargarPrendas();

        // Adapter
        adapter = new RopaAdapter(this, listaRopa, item -> {
            // Simular descarga con hilo
            new Thread(() -> {
                try {
                    Thread.sleep(500); // simula descarga
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Aplicar prenda al personaje
                runOnUiThread(() -> {
                    switch (item.getCategoria()) {
                        case "Sombrero": personajeSombrero.setImageResource(item.getImagenRes()); break;
                        case "Camisa": personajeCamisa.setImageResource(item.getImagenRes()); break;
                        case "Pantalones": personajePantalon.setImageResource(item.getImagenRes()); break;
                        case "Zapatos": personajeZapatos.setImageResource(item.getImagenRes()); break;
                    }
                });
            }).start();
        });

        recyclerRopa.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerRopa.setAdapter(adapter);

        // Filtrar por categoría
        spinnerCategorias.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                String catSeleccionada = categorias[position];
                List<ItemRopa> filtrada = new ArrayList<>();
                for (ItemRopa item : listaRopa) {
                    if (catSeleccionada.equals("Todos") || item.getCategoria().equals(catSeleccionada)) {
                        filtrada.add(item);
                    }
                }
                adapter = new RopaAdapter(MainActivity.this, filtrada, item -> {
                    new Thread(() -> {
                        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
                        runOnUiThread(() -> {
                            switch (item.getCategoria()) {
                                case "Sombrero": personajeSombrero.setImageResource(item.getImagenRes()); break;
                                case "Camisa": personajeCamisa.setImageResource(item.getImagenRes()); break;
                                case "Pantalones": personajePantalon.setImageResource(item.getImagenRes()); break;
                                case "Zapatos": personajeZapatos.setImageResource(item.getImagenRes()); break;
                            }
                        });
                    }).start();
                });
                recyclerRopa.setAdapter(adapter);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void cargarPrendas() {

        listaRopa.add(new ItemRopa("Sombrero Dragón", "Sombrero", R.drawable.sombrero_1));
        listaRopa.add(new ItemRopa("Sombrero Místico", "Sombrero", R.drawable.sombrero_2));
        listaRopa.add(new ItemRopa("Sombrero Épico", "Sombrero", R.drawable.sombrero_3));
        listaRopa.add(new ItemRopa("Sombrero del Sabio", "Sombrero", R.drawable.sombrero_4));
        listaRopa.add(new ItemRopa("Sombrero de Guerrero", "Sombrero", R.drawable.sombrero_5));
        listaRopa.add(new ItemRopa("Sombrero Encantado", "Sombrero", R.drawable.sombrero_6));
        listaRopa.add(new ItemRopa("Sombrero Real", "Sombrero", R.drawable.sombrero_7));
        listaRopa.add(new ItemRopa("Sombrero de Magia", "Sombrero", R.drawable.sombrero_8));
        listaRopa.add(new ItemRopa("Sombrero de Explorador", "Sombrero", R.drawable.sombrero_9));
        listaRopa.add(new ItemRopa("Sombrero Legendario", "Sombrero", R.drawable.sombrero_10));


        listaRopa.add(new ItemRopa("Túnica Mística", "Camisa", R.drawable.camisa_1));
        listaRopa.add(new ItemRopa("Túnica Legendaria", "Camisa", R.drawable.camisa_2));
        listaRopa.add(new ItemRopa("Túnica de Guerrero", "Camisa", R.drawable.camisa_3));
        listaRopa.add(new ItemRopa("Túnica Real", "Camisa", R.drawable.camisa_4));
        listaRopa.add(new ItemRopa("Túnica Encantada", "Camisa", R.drawable.camisa_5));
        listaRopa.add(new ItemRopa("Túnica Épica", "Camisa", R.drawable.camisa_6));
        listaRopa.add(new ItemRopa("Túnica de Sabio", "Camisa", R.drawable.camisa_7));
        listaRopa.add(new ItemRopa("Túnica de Aventura", "Camisa", R.drawable.camisa_8));
        listaRopa.add(new ItemRopa("Túnica Legendaria Oscura", "Camisa", R.drawable.camisa_9));
        listaRopa.add(new ItemRopa("Túnica Suprema", "Camisa", R.drawable.camisa_10));


        listaRopa.add(new ItemRopa("Pantalón Legendario", "Pantalones", R.drawable.pantalones_1));
        listaRopa.add(new ItemRopa("Pantalón Épico", "Pantalones", R.drawable.pantalones_2));
        listaRopa.add(new ItemRopa("Pantalón de Guerrero", "Pantalones", R.drawable.pantalones_3));
        listaRopa.add(new ItemRopa("Pantalón Real", "Pantalones", R.drawable.pantalones_4));
        listaRopa.add(new ItemRopa("Pantalón Encantado", "Pantalones", R.drawable.pantalones_5));
        listaRopa.add(new ItemRopa("Pantalón Místico", "Pantalones", R.drawable.pantalones_6));
        listaRopa.add(new ItemRopa("Pantalón de Sabio", "Pantalones", R.drawable.pantalones_7));
        listaRopa.add(new ItemRopa("Pantalón de Aventura", "Pantalones", R.drawable.pantalones_8));
        listaRopa.add(new ItemRopa("Pantalón Oscuro", "Pantalones", R.drawable.pantalones_9));
        listaRopa.add(new ItemRopa("Pantalón Supremo", "Pantalones", R.drawable.pantalones_10));


        listaRopa.add(new ItemRopa("Botas del Viajero", "Zapatos", R.drawable.zapatos_1));
        listaRopa.add(new ItemRopa("Botas Legendarias", "Zapatos", R.drawable.zapatos_2));
        listaRopa.add(new ItemRopa("Botas Místicas", "Zapatos", R.drawable.zapatos_3));
        listaRopa.add(new ItemRopa("Botas de Guerrero", "Zapatos", R.drawable.zapatos_4));
        listaRopa.add(new ItemRopa("Botas Reales", "Zapatos", R.drawable.zapatos_5));
        listaRopa.add(new ItemRopa("Botas Encantadas", "Zapatos", R.drawable.zapatos_6));
        listaRopa.add(new ItemRopa("Botas Épicas", "Zapatos", R.drawable.zapatos_7));
        listaRopa.add(new ItemRopa("Botas de Sabio", "Zapatos", R.drawable.zapatos_8));
        listaRopa.add(new ItemRopa("Botas de Aventura", "Zapatos", R.drawable.zapatos_9));
        listaRopa.add(new ItemRopa("Botas Supremas", "Zapatos", R.drawable.zapatos_10));

    }
}
