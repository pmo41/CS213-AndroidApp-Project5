package com.example.cs213_androidapp_project5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/**
 * Adapter class for the RecyclerView to display pizza options.
 * @author wnguy
 */
public class PizzaAdapter extends RecyclerView.Adapter<PizzaAdapter.PizzaViewHolder> {

    private Context context;
    private ArrayList<PizzaOption> pizzaOptions;
    private OnItemClickListener listener;

    /**
     * Interface for handling item clicks.
     */
    public interface OnItemClickListener {
        void onItemClick(PizzaOption option);
    }

    /**
     * Constructor for PizzaAdapter.
     * @param context the application context.
     * @param pizzaOptions the list of pizza options to display.
     * @param listener the click listener for items.
     */
    public PizzaAdapter(Context context, ArrayList<PizzaOption> pizzaOptions, OnItemClickListener listener) {
        this.context = context;
        this.pizzaOptions = pizzaOptions;
        this.listener = listener;
    }

    /**
     * Inflates the item layout.
     * @param parent the parent ViewGroup.
     * @param viewType the view type.
     * @return a new PizzaViewHolder.
     */
    @NonNull
    @Override
    public PizzaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.pizza_item, parent, false);
        return new PizzaViewHolder(view);
    }

    /**
     * Binds data to the view holder.
     * @param holder the PizzaViewHolder.
     * @param position the position in the list.
     */
    @Override
    public void onBindViewHolder(@NonNull PizzaViewHolder holder, int position) {
        PizzaOption option = pizzaOptions.get(position);
        holder.pizzaTypeText.setText(option.getType());
        holder.pizzaStyleText.setText(option.getStyle());
        holder.pizzaImage.setImageResource(option.getImageResourceId());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(option));
    }

    /**
     * Gets the number of items in the list.
     * @return item count.
     */
    @Override
    public int getItemCount() {
        return pizzaOptions.size();
    }

    /**
     * ViewHolder class for pizza items.
     */
    public static class PizzaViewHolder extends RecyclerView.ViewHolder {
        ImageView pizzaImage;
        TextView pizzaTypeText;
        TextView pizzaStyleText;

        /**
         * Constructor for PizzaViewHolder.
         * @param itemView the item view.
         */
        public PizzaViewHolder(@NonNull View itemView) {
            super(itemView);
            pizzaImage = itemView.findViewById(R.id.pizza_image);
            pizzaTypeText = itemView.findViewById(R.id.pizza_type_text);
            pizzaStyleText = itemView.findViewById(R.id.pizza_style_text);
        }
    }
}
