package com.example.cs213_androidapp_project5;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Locale;

/**
 * Activity for reviewing the current order, removing pizzas, and placing the order.
 * @author wnguy
 */
public class OrderSummaryActivity extends AppCompatActivity {

    private TextView orderNumberText, subtotalVal, taxVal, totalVal;
    private ListView orderPizzasList;
    private Button btnRemovePizza, btnPlaceOrder;
    private ArrayAdapter<Pizza> pizzaAdapter;
    private Order currentOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(getString(R.string.current_order));
        }

        currentOrder = DataHolder.getInstance().getCurrentOrder();
        initUI();
        updateTotals();
    }

    private void initUI() {
        orderNumberText = findViewById(R.id.order_number_text);
        subtotalVal = findViewById(R.id.subtotal_val);
        taxVal = findViewById(R.id.tax_val);
        totalVal = findViewById(R.id.total_val);
        orderPizzasList = findViewById(R.id.order_pizzas_list);
        btnRemovePizza = findViewById(R.id.btn_remove_pizza);
        btnPlaceOrder = findViewById(R.id.btn_place_order);

        orderNumberText.setText(getString(R.string.order_number_label) + currentOrder.getNumber());

        pizzaAdapter = new ArrayAdapter<Pizza>(this, android.R.layout.simple_list_item_1, currentOrder.getPizzas()) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                TextView text = view.findViewById(android.R.id.text1);
                Pizza p = getItem(position);
                String desc = p.getClass().getSimpleName() + " (" + p.getCrust().toString() + "), " + 
                             p.getSize().toString() + ", Toppings: " + p.getToppings().toString() + 
                             " $" + String.format(Locale.US, "%.2f", p.price());
                text.setText(desc);
                return view;
            }
        };
        orderPizzasList.setAdapter(pizzaAdapter);
        orderPizzasList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        btnRemovePizza.setOnClickListener(v -> removePizza());
        btnPlaceOrder.setOnClickListener(v -> placeOrder());
    }

    private void removePizza() {
        int pos = orderPizzasList.getCheckedItemPosition();
        if (currentOrder.getPizzas().isEmpty()) return;
        
        if (pos == ListView.INVALID_POSITION) {
            Toast.makeText(this, "Please select a pizza to remove", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
            .setTitle(getString(R.string.remove_pizza))
            .setMessage("Are you sure you want to remove this pizza?")
            .setPositiveButton("Yes", (dialog, which) -> {
                currentOrder.getPizzas().remove(pos);
                pizzaAdapter.notifyDataSetChanged();
                orderPizzasList.setItemChecked(pos, false);
                updateTotals();
            })
            .setNegativeButton("No", null)
            .show();
    }

    private void placeOrder() {
        if (currentOrder.getPizzas().isEmpty()) {
            Toast.makeText(this, "Order is empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
            .setTitle(getString(R.string.place_order))
            .setMessage("Do you want to place this order?")
            .setPositiveButton("Yes", (dialog, which) -> {
                DataHolder.getInstance().placeOrder();
                Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_SHORT).show();
                finish();
            })
            .setNegativeButton("No", null)
            .show();
    }

    private void updateTotals() {
        double subtotal = currentOrder.calculateSubtotal();
        double tax = currentOrder.calculateTax();
        double total = currentOrder.calculateTotal();

        subtotalVal.setText(String.format(Locale.US, "%.2f", subtotal));
        taxVal.setText(String.format(Locale.US, "%.2f", tax));
        totalVal.setText(String.format(Locale.US, "%.2f", total));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
