package com.example.cadastroendereco;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EnderecoAdapter extends RecyclerView.Adapter<EnderecoAdapter.EnderecoViewHolder> {

    private List<Endereco> enderecos;
    private OnDeleteClickListener deleteClickListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(Endereco endereco);
    }

    public EnderecoAdapter(List<Endereco> enderecos, OnDeleteClickListener deleteClickListener) {
        this.enderecos = enderecos;
        this.deleteClickListener = deleteClickListener;
    }

    @NonNull
    @Override
    public EnderecoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_endereco, parent, false);
        return new EnderecoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EnderecoViewHolder holder, int position) {
        Endereco endereco = enderecos.get(position);
        holder.txtRua.setText(endereco.getRua());
        holder.txtDetalhes.setText(endereco.getCidade() + " - " + endereco.getUf() + " | " + endereco.getCep());

        holder.btnExcluir.setOnClickListener(v -> deleteClickListener.onDeleteClick(endereco));
    }

    @Override
    public int getItemCount() {
        return enderecos.size();
    }

    public static class EnderecoViewHolder extends RecyclerView.ViewHolder {
        TextView txtRua, txtDetalhes;
        ImageButton btnExcluir;

        public EnderecoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtRua = itemView.findViewById(R.id.txtRua);
            txtDetalhes = itemView.findViewById(R.id.txtDetalhes);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }
}