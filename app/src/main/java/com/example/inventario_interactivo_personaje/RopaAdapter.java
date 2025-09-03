package com.example.inventario_interactivo_personaje;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RopaAdapter extends RecyclerView.Adapter<RopaAdapter.ViewHolder> {

    public interface OnItemVestirClickListener {
        void onItemVestirClick(ItemRopa item);
    }

    private Context context;
    private List<ItemRopa> listaRopa;
    private OnItemVestirClickListener listener;

    public RopaAdapter(Context context, List<ItemRopa> listaRopa, OnItemVestirClickListener listener) {
        this.context = context;
        this.listaRopa = listaRopa;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_prenda, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItemRopa item = listaRopa.get(position);
        holder.txtPrenda.setText(item.getNombre());
        holder.imgPrenda.setImageResource(item.getImagenRes());

        // Ajustar tamaño dinámico según la categoría
        ViewGroup.LayoutParams params = holder.imgPrenda.getLayoutParams();
        switch (item.getCategoria().toLowerCase()) {
            case "sombrero":
                params.height = 120;
                params.width = 120;
                break;
            case "camisa":
                params.height = 200;
                params.width = 200;
                break;
            case "pantalon":
                params.height = 200;
                params.width = 200;
                break;
            case "zapatos":
                params.height = 100;
                params.width = 150;
                break;
            default:
                params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
                params.width = ViewGroup.LayoutParams.WRAP_CONTENT;
        }
        holder.imgPrenda.setLayoutParams(params);


        holder.btnVestir.setOnClickListener(v -> {
            holder.btnVestir.setEnabled(false);
            holder.progressBar.setVisibility(View.VISIBLE);
            holder.progressBar.setProgress(0);

            new Thread(() -> {
                Handler handler = new Handler(Looper.getMainLooper());
                for (int i = 1; i <= 100; i++) {
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    int progress = i;
                    handler.post(() -> holder.progressBar.setProgress(progress));
                }
                // termina la descarga
                handler.post(() -> {
                    holder.progressBar.setVisibility(View.GONE);
                    holder.btnVestir.setEnabled(true);
                    if (listener != null) {
                        listener.onItemVestirClick(item);
                    }
                });
            }).start();
        });
    }

    @Override
    public int getItemCount() {
        return listaRopa.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPrenda;
        TextView txtPrenda;
        Button btnVestir;
        ProgressBar progressBar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPrenda = itemView.findViewById(R.id.imgPrenda);
            txtPrenda = itemView.findViewById(R.id.txtPrenda);
            btnVestir = itemView.findViewById(R.id.btnVestir);
            progressBar = itemView.findViewById(R.id.progBarItem);
        }
    }
}
