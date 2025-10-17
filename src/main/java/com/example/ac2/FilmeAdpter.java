package com.example.ac2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FilmeAdpter extends RecyclerView.Adapter<FilmeAdpter.VH> {

    public interface OnFilmeClickListener {
        void onClick(Filme f);
        void onLongClick(Filme f);
    }

    private List<Filme> lista;
    private OnFilmeClickListener listener;

    public FilmeAdpter(List<Filme> lista, OnFilmeClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Filme f = lista.get(position);
        holder.t1.setText(f.getTitulo() + " (" + f.getAno() + ")");
        holder.t2.setText("Gênero: " + f.getGenero() + " • Diretor: " + f.getDiretor());
        holder.itemView.setOnClickListener(v -> listener.onClick(f));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onLongClick(f);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public void atualizar(List<Filme> novaLista) {
        this.lista = novaLista;
        notifyDataSetChanged();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView t1, t2;
        VH(View v) {
            super(v);
            t1 = v.findViewById(android.R.id.text1);
            t2 = v.findViewById(android.R.id.text2);
        }
    }
}
