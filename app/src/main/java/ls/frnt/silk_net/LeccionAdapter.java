package ls.frnt.silk_net;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LeccionAdapter extends RecyclerView.Adapter<LeccionAdapter.ViewHolder> {

    private List<Leccion> lecciones;

    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Leccion leccion);
    }

    public LeccionAdapter(List<Leccion> lecciones, OnItemClickListener listener) {
        this.lecciones = lecciones;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leccion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Leccion leccion = lecciones.get(position);
        holder.titulo.setText(leccion.getTitulo());
        holder.contenido.setText(leccion.getContenido());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(leccion);
            }
        });

        Log.d("DEBUG", "mostrando leccion: " + leccion.getTitulo());
    }


    @Override
    public int getItemCount() {
        return lecciones.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titulo, contenido;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txt_titulo_leccion);
            contenido = itemView.findViewById(R.id.txt_contenido_leccion);
        }
    }
}
