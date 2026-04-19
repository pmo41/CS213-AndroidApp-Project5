package com.example.cs213_androidapp_project5;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity for reviewing the current order.
 * @author wnguy
 */
public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        
        // This is a placeholder for now to make the app runnable
        setContentView(R.layout.activity_order_summary);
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
