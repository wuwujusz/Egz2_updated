package com.example.egz2;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.example.egz2.DatabaseHelper;

public class MainActivity extends AppCompatActivity {

    EditText productNameInput, quantityInput;
    Button addProductButton, clearListButton;

    RecyclerView recyclerView;
    ProductAdapter adapter;
    List<Product> productList;

    DatabaseHelper databaseHelper;

    Spinner spinnerCategory;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        productNameInput = findViewById(R.id.productNameInput);
        quantityInput = findViewById(R.id.quantityInput);
        addProductButton = findViewById(R.id.addProductButton);
        clearListButton = findViewById(R.id.clearListButton);

        recyclerView = findViewById(R.id.productsRecyclerView);

        spinnerCategory = findViewById(R.id.spinnerCategory);


        databaseHelper = new DatabaseHelper(this);

        productList = new ArrayList<>();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(productList, product -> {
            databaseHelper.deleteProduct(product.getId());
            loadProducts();
        });

        recyclerView.setAdapter(adapter);

        loadProducts();

        addProductButton.setOnClickListener(v -> addProduct());

        clearListButton.setOnClickListener(v -> showDialog());
    }

    private void addProduct() {

        String name = productNameInput.getText().toString();
        String quantityText = quantityInput.getText().toString();
        String category = spinnerCategory.getSelectedItem().toString();

        if (name.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_empty_name), Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity = Integer.parseInt(quantityText);

        if (quantity <= 0) {
            Toast.makeText(this, getString(R.string.error_quantity), Toast.LENGTH_SHORT).show();
            return;
        }

        databaseHelper.addProduct(name, quantity, category);

        productNameInput.setText("");
        quantityInput.setText("");

        loadProducts();
    }

    private void loadProducts() {

        productList.clear();

        Cursor cursor = databaseHelper.getAllProducts();

        while (cursor.moveToNext()) {

            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            int quantity = cursor.getInt(2);
            String category = cursor.getString(3);

            productList.add(new Product(id, name, quantity, category));
        }

        adapter.notifyDataSetChanged();
    }

    private void showDialog() {

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_title)
                .setMessage(R.string.dialog_message)
                .setPositiveButton(R.string.yes, (dialog, which) -> {

                    databaseHelper.deleteAll();
                    loadProducts();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
}