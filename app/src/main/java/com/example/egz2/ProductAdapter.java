package com.example.egz2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> productList;


    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name;
        TextView quantity;
        ImageButton btnDelete;
        TextView category;

        public ViewHolder(View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.productName);
            quantity = itemView.findViewById(R.id.productQuantity);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            category = itemView.findViewById(R.id.productCategory);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Product product = productList.get(position);

        holder.name.setText(product.getName());
        holder.quantity.setText("Ilość: " + product.getQuantity());
        holder.category.setText("Kategoria: " + product.getCategory());

        holder.btnDelete.setOnClickListener(v -> {

            if(listener != null){
                listener.onDeleteClick(product);
            }

        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(Product product);
    }

    private OnDeleteClickListener listener;

    public ProductAdapter(List<Product> productList, OnDeleteClickListener listener) {
        this.productList = productList;
        this.listener = listener;
    }
}


