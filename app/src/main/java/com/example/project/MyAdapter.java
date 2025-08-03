package com.example.project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private final RecyclerViewOnClick recyclerViewOnClick;
    private Context context;
    private ArrayList<String> NameRestaurant;
    private ArrayList<Float> NbStars;
    public MyAdapter(Context context, ArrayList<String> NameRestaurant, ArrayList<Float> NbStars,
                     RecyclerViewOnClick recyclerViewOnClick) {
        this.context = context;
        this.NameRestaurant = NameRestaurant;
        this.NbStars = NbStars;
        this.recyclerViewOnClick = recyclerViewOnClick;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.activity_items, parent,false);
        return new MyViewHolder(v, recyclerViewOnClick);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.nameRestaurant.setText(NameRestaurant.get(position));
        holder.nbStars.setRating(NbStars.get(position));
    }

    @Override
    public int getItemCount() {
        return NameRestaurant.size();
    }
}
