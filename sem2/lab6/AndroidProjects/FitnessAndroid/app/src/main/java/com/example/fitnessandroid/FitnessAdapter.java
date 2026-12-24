package com.example.fitnessandroid;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FitnessAdapter extends RecyclerView.Adapter<FitnessAdapter.VH> {

    private final List<FitnessClient> items;

    public FitnessAdapter(List<FitnessClient> items) {
        this.items = items;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tv;
        VH(View v) {
            super(v);
            tv = v.findViewById(R.id.clientTextView);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_client, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        FitnessClient c = items.get(position);
        String text = "#" + c.getId() + " | " + c.getName()
                + " | " + c.getMembership()
                + " | " + (c.isPaid() ? "Оплачен" : "Не оплачен")
                + " | приоритет: " + c.getPriority()
                + " | создан: " + c.getCreatedAt();
        holder.tv.setText(text);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}