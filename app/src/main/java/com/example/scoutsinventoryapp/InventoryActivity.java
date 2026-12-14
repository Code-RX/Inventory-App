package com.example.scoutsinventoryapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.scoutsinventoryapp.adaptor.ItemAdaptor;
import com.example.scoutsinventoryapp.model.Item;
import com.example.scoutsinventoryapp.repo.AppDatabase;

import java.util.List;
import androidx.lifecycle.ViewModelProvider;
import com.example.scoutsinventoryapp.viewmodel.ItemListViewModel;

public class InventoryActivity extends AppCompatActivity {
    private ItemAdaptor adapter;
    private ItemListViewModel viewModel;
    private String userRole = "Associate";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory);

        viewModel = new ViewModelProvider(this).get(ItemListViewModel.class);

        setupRecyclerView();
        observeViewModel();

        findViewById(R.id.backIcon).setOnClickListener(view -> finish());
    }

    private void observeViewModel() {
        viewModel.getRawItemList().observe(this, items -> {
            if (items != null) {
                adapter.setItemList(items);
            }
        });
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new ItemAdaptor(this, item -> {
            Intent intent = new Intent(InventoryActivity.this, ItemDetailActivity.class);
            intent.putExtra("item_id", item.getId());
            intent.putExtra("user_role", userRole);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }

    // TODO: Implement filtered by category logic
    // TODO: Implement search functionality
}
