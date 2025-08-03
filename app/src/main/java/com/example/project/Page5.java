package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;


public class Page5 extends AppCompatActivity {
    TextInputEditText newPrixMoyen;
    RatingBar newNbEtoiles;
    Spinner newQualitePlats, newQualiteService;
    Button Uptade;
    Database database;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page5);

        newQualiteService = findViewById(R.id.rating11);
        newQualitePlats = findViewById(R.id.rating22);
        newPrixMoyen = findViewById(R.id.avg1);
        newNbEtoiles = findViewById(R.id.rating33);

        // Create adapter for Spinner data (replace with your desired options)
        String[] ratingOptions = {"Excellent", "Good", "Average", "Poor"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ratingOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Set adapter to both Spinners
        newQualiteService.setAdapter(adapter);
        newQualitePlats.setAdapter(adapter);
        database = new Database(this);

        Uptade = findViewById(R.id.maj_1);
        Uptade.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String new_qs = newQualiteService.getSelectedItem().toString();
                String new_qp = newQualitePlats.getSelectedItem().toString();
                float new_prix = Float.parseFloat(newPrixMoyen.getText().toString());
                float new_nbe = newNbEtoiles.getRating();
                if (new_nbe == 0.0f) {
                    // Handle case where user hasn't selected a rating
                    Toast.makeText(Page5.this, "Please select a rating!", Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedID = getIntent().getIntExtra("selectedID",-1);
                System.out.println("l'ID de l'élement selectionné : "+ selectedID);
                boolean isUpdated = database.ModifierDb(selectedID, new_qs, new_qp, new_prix, new_nbe);
                if (isUpdated){
                    Toast.makeText(Page5.this, "Evaluation uptaded successfully", Toast.LENGTH_LONG).show();
                    Intent intent5 = new Intent(Page5.this, Page3.class);
                    startActivity(intent5);
                    finish();
                } else {
                    Toast.makeText(Page5.this, "Failed to uptade evaluation", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}