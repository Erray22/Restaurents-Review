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


public class Page2 extends AppCompatActivity {

    Button Submit, Cancel;
    TextInputEditText nomRestaurant, prixMoyen;
    RatingBar nbEtoiles;
    Spinner qualiteService, qualitePlats;
    Database database;
    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page2);

        database = new Database(this);
        nomRestaurant = findViewById(R.id.nomRestau);
        prixMoyen = findViewById(R.id.avg);
        nbEtoiles = findViewById(R.id.rating3);
        qualiteService = findViewById(R.id.rating1);
        qualitePlats = findViewById(R.id.rating2);

        // Create adapter for Spinner data (replace with your desired options)
        String[] ratingOptions = {"Excellent", "Good", "Average", "Poor"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ratingOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Set adapter to both Spinners
        qualiteService.setAdapter(adapter);
        qualitePlats.setAdapter(adapter);

        Submit = findViewById(R.id.enreg);
        Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = nomRestaurant.getText().toString();
                String qs = qualiteService.getSelectedItem().toString();
                String qp = qualitePlats.getSelectedItem().toString();
                float prix = Float.parseFloat(prixMoyen.getText().toString());
                float nbe = nbEtoiles.getRating();

                if (nbe == 0.0f) {
                    // Handle case where user hasn't selected a rating
                    Toast.makeText(Page2.this, "Please select a rating!", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean isAdded = database.AjouterDb("Mateur", nom, qs, qp, prix, nbe);
                if (isAdded) {
                    Toast.makeText(Page2.this, "Evaluation submitted successfully", Toast.LENGTH_LONG).show();
                    Intent intent2 = new Intent(Page2.this, Page3.class);
                    startActivity(intent2);
                } else {
                    Toast.makeText(Page2.this, "Failed to submit evaluation !", Toast.LENGTH_LONG).show();
                }
            }
        });

        Cancel = findViewById(R.id.back);
        Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent0 = new Intent(Page2.this, Page1.class);
                startActivity(intent0);
            }
        });
    }
}
