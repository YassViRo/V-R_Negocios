package com.example.negociosvr.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.negociosvr.R;
import com.example.negociosvr.model.DashboardCardItem;

import java.util.List;

public class DashboardCardAdapter extends RecyclerView.Adapter<DashboardCardAdapter.CardViewHolder> {

    private List<DashboardCardItem> cardList;

    public DashboardCardAdapter(List<DashboardCardItem> cardList) {
        this.cardList = cardList;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_dashboard_card, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        DashboardCardItem item = cardList.get(position);
        holder.title.setText(item.getTitulo());
        holder.valor.setText(item.getValor());
        holder.detalle.setText(item.getDetalle());

        // Resaltar en rojo si es "no hay", "sin", etc.
        String valorLower = item.getValor().toLowerCase();
        if (valorLower.contains("no hay") || valorLower.contains("sin") || valorLower.contains("ninguna")) {
            holder.valor.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), android.R.color.holo_red_dark));
        } else {
            holder.valor.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), android.R.color.black));
        }
    }


    @Override
    public int getItemCount() {
        return cardList.size();
    }

    public static class CardViewHolder extends RecyclerView.ViewHolder {
        TextView title, valor, detalle;

        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.cardTitle);
            valor = itemView.findViewById(R.id.cardValue);
            detalle = itemView.findViewById(R.id.cardDetail);
        }
    }
}
