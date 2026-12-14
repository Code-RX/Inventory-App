package com.example.scoutsinventoryapp.adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.scoutsinventoryapp.R;
import com.example.scoutsinventoryapp.model.Item;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ItemAdaptor extends RecyclerView.Adapter<ItemAdaptor.ItemViewHolder>{

    public interface OnItemClickListener {
        void onItemClick(Item item);
    }
    private final Context context;

    private List<Item> itemList = new ArrayList<>();
    private final OnItemClickListener listener;

    public ItemAdaptor(Context context, OnItemClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setItemList(List<Item> items) {
        this.itemList = items != null ? items : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_items, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item item = itemList.get(position);
        holder.bind(item);
    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    class ItemViewHolder extends RecyclerView.ViewHolder {
        private final TextView textItemName;
        private final TextView textItemNumber;
        private final TextView textItemCategory;
        private final TextView textItemQuantity;
        private final TextView textItemCost;
        private final TextView textItemStatus;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);

            textItemName = itemView.findViewById(R.id.itemName);
            textItemNumber = itemView.findViewById(R.id.recyclerNumber);
            textItemCategory = itemView.findViewById(R.id.categoryTag);
            textItemQuantity = itemView.findViewById(R.id.quantity);
            textItemCost = itemView.findViewById(R.id.cost);
            textItemStatus = itemView.findViewById(R.id.itemStatus);
        }

        public void bind(Item item) {
            textItemName.setText(item.getName());
            textItemNumber.setText(item.getItemNumber());
            textItemCategory.setText(item.getCategory());
            textItemQuantity.setText(String.valueOf(item.getQuantityOnHand()));
            textItemCost.setText(
                    String.format(Locale.US, "$%.2f", item.getCost())
            );
            int qty = item.getQuantityOnHand();
            int min = item.getMinStockThreshold();

            if (qty <= 0) {
                textItemStatus.setText(R.string.out_of_stock);
                textItemStatus.setBackgroundResource(R.color.status_out_of_stock);
            } else if (qty <= min) {
                textItemStatus.setText(R.string.low_stock);
                textItemStatus.setBackgroundResource(R.color.status_low_stock);
            } else {
                textItemStatus.setText(R.string.in_stock);
                textItemStatus.setBackgroundResource(R.color.status_in_stock);
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(item);
                }
            });

        }
    }
}
