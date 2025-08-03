package com.example.project;

import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MyViewHolder extends RecyclerView.ViewHolder{
    TextView nameRestaurant;
    RatingBar nbStars;
    public MyViewHolder(@NonNull View itemView, RecyclerViewOnClick recyclerViewOnClick) {
        super(itemView);
        nameRestaurant = itemView.findViewById(R.id.nameRestau);
        nbStars = itemView.findViewById(R.id.ratingRestau);

        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (recyclerViewOnClick != null){
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION){
                        recyclerViewOnClick.onItemClick(position);
                    }
                }
            }
        });
    }
}
