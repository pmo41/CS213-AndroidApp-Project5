package com.example.cs213_androidapp_project5;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Locale;

/**
 * Activity for managing and canceling placed orders.
 * @author wnguy
 */
public class StoreOrdersActivity extends AppCompatActivity {

    private Spinner orderNumberSpinner;
    private TextView storeOrderTotal;
    private ListView storeOrderPizzas;
    private Button btnCancelOrder;
    private ArrayAdapter<Integer> orderNumbersAdapter;
    private ArrayAdapter<Pizza> pizzaAdapter;
    private ArrayList<Order> storeOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store_orders);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(getString(R.string.store_orders));
        }

        storeOrders = DataHolder.getInstance().getStoreOrders();
        initUI();
    }

    private void initUI() {
        orderNumberSpinner = findViewById(R.id.order_number_spinner);
        storeOrderTotal = findViewById(R.id.store_order_total);
        storeOrderPizzas = findViewById(R.id.store_order_pizzas);
        btnCancelOrder = findViewById(R.id.btn_cancel_order);

        setupSpinner();

        btnCancelOrder.setOnClickListener(v -> cancelOrder());
    }

    private void setupSpinner() {
        ArrayList<Integer> orderNumbers = new ArrayList<>();
        for (Order o : storeOrders) {
            orderNumbers.add(o.getNumber());
        }

        orderNumbersAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, orderNumbers);
        orderNumberSpinner.setAdapter(orderNumbersAdapter);

        orderNumberSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                displayOrder(storeOrders.get(position));
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                storeOrderTotal.setText(getString(R.string.total_label) + "0.00");
                if (pizzaAdapter != null) {
                    pizzaAdapter.clear();
                    pizzaAdapter.notifyDataSetChanged();
                }
            }
        });
    }

    private void displayOrder(Order order) {
        storeOrderTotal.setText(getString(R.string.total_label) + String.format(Locale.US, "%.2f", order.calculateTotal()));
        
        pizzaAdapter = new ArrayAdapter<Pizza>(this, android.R.layout.simple_list_item_1, order.getPizzas()) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                TextView text = view.findViewById(android.R.id.text1);
                Pizza p = getItem(position);
                String desc = p.getClass().getSimpleName() + " (" + p.getCrust().toString() + "), Toppings: " + p.getToppings().toString();
                text.setText(desc);
                return view;
            }
        };
        storeOrderPizzas.setAdapter(pizzaAdapter);
    }

    private void cancelOrder() {
        int pos = orderNumberSpinner.getSelectedItemPosition();
        if (pos == AdapterView.INVALID_POSITION) {
            Toast.makeText(this, "No order selected", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
            .setTitle("Cancel Order")
            .setMessage("Are you sure you want to cancel this order?")
            .setPositiveButton("Yes", (dialog, which) -> {
                storeOrders.remove(pos);
                setupSpinner(); // Refresh spinner
                if (storeOrders.isEmpty()) {
                    storeOrderTotal.setText(getString(R.string.total_label) + "0.00");
                    storeOrderPizzas.setAdapter(null);
                }
                Toast.makeText(this, "Order cancelled", Toast.LENGTH_SHORT).show();
            })
            .setNegativeButton("No", null)
            .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
