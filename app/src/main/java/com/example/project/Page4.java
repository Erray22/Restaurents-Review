package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Page4 extends AppCompatActivity {
    TextView QualiteService, QualitePlats, PrixMoyen;
    Button Update, Delete, Cancel;
    Database database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page4);

        database = new Database(this);

        QualiteService = findViewById(R.id.qualiteService);
        QualitePlats = findViewById(R.id.qualitePlats);
        PrixMoyen = findViewById(R.id.prixMoyen);
        AfficherData();

        Delete = findViewById(R.id.del);
        Delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the Intent that started this activity
                int selectedID = getIntent().getIntExtra("selectedID",-1);
                boolean isDeleted = database.SupprimerDb(selectedID);
                if (isDeleted){
                    Toast.makeText(Page4.this, "Evaluation deleted successfully", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(Page4.this, "Failed to delete evaluation", Toast.LENGTH_LONG).show();
                }
            }
        });

        Update = findViewById(R.id.maj);
        Update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent4 = new Intent(Page4.this, Page5.class);
                int selectedID = getIntent().getIntExtra("selectedID",-1);
                intent4.putExtra("selectedID", selectedID);
                startActivity(intent4);
            }
        });

        Cancel = findViewById(R.id.back);
        Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent0 = new Intent(Page4.this, Page3.class);
                startActivity(intent0);
            }
        });
    }
    /* Méthode pour afficher l'addresse de restaurant , la qualité de service , la qualité des plats
    et le prix moyen */
    private void AfficherData() {
        Intent intent = getIntent();
        QualiteService.setText(intent.getStringExtra("qualiteService"));
        QualitePlats.setText(intent.getStringExtra("qualitePlats"));
        PrixMoyen.setText(intent.getStringExtra("prixMoyen"));
    }
}