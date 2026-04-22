package com.example.cs213_androidapp_project5;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Activity for customizing and adding a pizza to the order.
 * @author wnguy
 */
public class PizzaMenuActivity extends AppCompatActivity {

    private String style;
    private String type;
    private Pizza pizza;
    private PizzaFactory factory;

    private TextView pizzaTitleText, crustText, subtotalText;
    private ImageView pizzaImageView;
    private Spinner sizeSpinner;
    private ListView availableToppingsList, selectedToppingsList;
    private Button btnAddTopping, btnRemoveTopping, btnAddToOrder;

    private ArrayAdapter<Topping> availableAdapter;
    private ArrayAdapter<Topping> selectedAdapter;
    private ArrayList<Topping> availableToppings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizza_menu);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        style = getIntent().getStringExtra("PIZZA_STYLE");
        type = getIntent().getStringExtra("PIZZA_TYPE");

        initUI();
        createPizza();
        setupToppingLists();
        updateUI();
    }

    private void initUI() {
        pizzaTitleText = findViewById(R.id.pizza_title_text);
        pizzaImageView = findViewById(R.id.pizza_image_view);
        crustText = findViewById(R.id.crust_text);
        subtotalText = findViewById(R.id.subtotal_text);
        sizeSpinner = findViewById(R.id.size_spinner);
        availableToppingsList = findViewById(R.id.available_toppings_list);
        selectedToppingsList = findViewById(R.id.selected_toppings_list);
        btnAddTopping = findViewById(R.id.btn_add_topping);
        btnRemoveTopping = findViewById(R.id.btn_remove_topping);
        btnAddToOrder = findViewById(R.id.btn_add_pizza_to_order);

        pizzaTitleText.setText(style + " " + type);
        int imageRes = getIntent().getIntExtra("image", R.drawable.ic_launcher_foreground);
        pizzaImageView.setImageResource(imageRes);

        // Setup Spinner
        ArrayAdapter<Size> sizeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, Size.values());
        sizeSpinner.setAdapter(sizeAdapter);
        sizeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pizza.setSize((Size) parent.getItemAtPosition(position));
                refreshPrice();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void createPizza() {
        if (style.equals(getString(R.string.chicago_style))) {
            factory = new ChicagoPizza();
        } else {
            factory = new NYPizza();
        }

        if (type.equals(getString(R.string.deluxe))) {
            pizza = factory.createDeluxe();
        } else if (type.equals(getString(R.string.bbq_chicken))) {
            pizza = factory.createBBQChicken();
        } else if (type.equals(getString(R.string.meatzza))) {
            pizza = factory.createMeatzza();
        } else {
            pizza = factory.createBuildYourOwn();
        }
        
        pizza.setSize(Size.SMALL); // Default
    }

    private void setupToppingLists() {
        availableToppings = new ArrayList<>(Arrays.asList(Topping.values()));
        // Remove toppings already in the pizza (for specialty)
        for (Topping t : pizza.getToppings()) {
            availableToppings.remove(t);
        }

        availableAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, availableToppings);
        selectedAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, pizza.getToppings());

        availableToppingsList.setAdapter(availableAdapter);
        selectedToppingsList.setAdapter(selectedAdapter);
        
        availableToppingsList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        selectedToppingsList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        if (!type.equals(getString(R.string.build_your_own))) {
            findViewById(R.id.available_toppings_label).setVisibility(View.GONE);
            findViewById(R.id.available_toppings_list).setVisibility(View.GONE);
            findViewById(R.id.topping_buttons_layout).setVisibility(View.GONE);
        }

        btnAddTopping.setOnClickListener(v -> addTopping());
        btnRemoveTopping.setOnClickListener(v -> removeTopping());
        btnAddToOrder.setOnClickListener(v -> addPizzaToOrder());
    }

    private void addTopping() {
        int pos = availableToppingsList.getCheckedItemPosition();
        if (pos == ListView.INVALID_POSITION) {
            Toast.makeText(this, "Select a topping to add", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (pizza.getToppings().size() >= 5) {
            Toast.makeText(this, R.string.max_toppings_error, Toast.LENGTH_SHORT).show();
            return;
        }

        Topping t = availableToppings.get(pos);
        availableToppings.remove(pos);
        pizza.addTopping(t);
        
        availableToppingsList.setItemChecked(pos, false);
        availableAdapter.notifyDataSetChanged();
        selectedAdapter.notifyDataSetChanged();
        refreshPrice();
    }

    private void removeTopping() {
        int pos = selectedToppingsList.getCheckedItemPosition();
        if (pos == ListView.INVALID_POSITION) {
            Toast.makeText(this, "Select a topping to remove", Toast.LENGTH_SHORT).show();
            return;
        }

        Topping t = pizza.getToppings().get(pos);
        pizza.removeTopping(t);
        availableToppings.add(t);

        selectedToppingsList.setItemChecked(pos, false);
        availableAdapter.notifyDataSetChanged();
        selectedAdapter.notifyDataSetChanged();
        refreshPrice();
    }

    private void addPizzaToOrder() {
        DataHolder.getInstance().getCurrentOrder().addPizza(pizza);
        Toast.makeText(this, R.string.pizza_added_toast, Toast.LENGTH_SHORT).show();
        finish();
    }

    private void updateUI() {
        crustText.setText(getString(R.string.crust_label) + " " + pizza.getCrust().toString());
        refreshPrice();
    }

    private void refreshPrice() {
        subtotalText.setText(getString(R.string.total_label) + String.format("%.2f", pizza.price()));
    }

    /**
     * Handles the up button click to return to the parent activity.
     * @return true if navigation was handled.
     */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
