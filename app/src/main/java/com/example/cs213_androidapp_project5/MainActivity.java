package com.example.cs213_androidapp_project5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/**
 * Main Activity of the application.
 * Displays a list of pizza options using a RecyclerView.
 * @author wnguy
 */
public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<PizzaOption> pizzaOptions;
    private Button btnCurrentOrder;
    private Button btnStoreOrders;

    /**
     * Called when the activity is starting.
     * Initializes the UI components and sets up the RecyclerView.
     * @param savedInstanceState If the activity is being re-initialized.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializePizzaOptions();
        setupRecyclerView();

        btnCurrentOrder = findViewById(R.id.btn_current_order);
        btnStoreOrders = findViewById(R.id.btn_store_orders);

        btnCurrentOrder.setOnClickListener(v -> {
            Intent intent = new Intent(this, OrderSummaryActivity.class);
            startActivity(intent);
        });

        // Store Orders Activity not yet implemented, but setting up the button
        btnStoreOrders.setOnClickListener(v -> {
            // Intent intent = new Intent(this, StoreOrdersActivity.class);
            // startActivity(intent);
        });
    }

    /**
     * Initializes the list of pizza options for the RecyclerView.
     */
    private void initializePizzaOptions() {
        pizzaOptions = new ArrayList<>();
        String chicago = getString(R.string.chicago_style);
        String ny = getString(R.string.ny_style);

        pizzaOptions.add(new PizzaOption(chicago, getString(R.string.deluxe), R.drawable.ic_launcher_foreground));
        pizzaOptions.add(new PizzaOption(chicago, getString(R.string.bbq_chicken), R.drawable.ic_launcher_foreground));
        pizzaOptions.add(new PizzaOption(chicago, getString(R.string.meatzza), R.drawable.ic_launcher_foreground));
        pizzaOptions.add(new PizzaOption(chicago, getString(R.string.build_your_own), R.drawable.ic_launcher_foreground));

        pizzaOptions.add(new PizzaOption(ny, getString(R.string.deluxe), R.drawable.ic_launcher_foreground));
        pizzaOptions.add(new PizzaOption(ny, getString(R.string.bbq_chicken), R.drawable.ic_launcher_foreground));
        pizzaOptions.add(new PizzaOption(ny, getString(R.string.meatzza), R.drawable.ic_launcher_foreground));
        pizzaOptions.add(new PizzaOption(ny, getString(R.string.build_your_own), R.drawable.ic_launcher_foreground));
    }

    /**
     * Sets up the RecyclerView with the PizzaAdapter.
     */
    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.pizza_recycler_view);
        PizzaAdapter adapter = new PizzaAdapter(this, pizzaOptions, option -> {
            Intent intent = new Intent(this, PizzaMenuActivity.class);
            intent.putExtra("PIZZA_STYLE", option.getStyle());
            intent.putExtra("PIZZA_TYPE", option.getType());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
