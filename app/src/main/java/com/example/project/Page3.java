package com.example.project;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Page3 extends AppCompatActivity implements RecyclerViewOnClick{
    RecyclerView listData;
    Button Back;
    Database database;
    MyAdapter myAdapter;
    ArrayList<String> nameRestaurant;
    ArrayList<Float> nbStars;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page3);

        database = new Database(this);
        listData = findViewById(R.id.list);
        nameRestaurant = new ArrayList<>();
        nbStars = new ArrayList<>();
        myAdapter = new MyAdapter(this, nameRestaurant, nbStars, this);
        listData.setAdapter(myAdapter);
        AfficherDb();
        listData.setLayoutManager(new LinearLayoutManager(this));

        Back = findViewById(R.id.back);
        Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Page3.this, Page2.class);
                startActivity(intent);
            }
        });
    }
    // Méthode pour afficher le nom de restaurant et le nombre d'étoiles
    private void AfficherDb() {
        Cursor cursor = database.getdata();
        if (cursor.getCount() == 0){
            Toast.makeText(Page3.this,"Restaurant not found !", Toast.LENGTH_SHORT).show();
        }
        else {
            while (cursor.moveToNext()){
                nameRestaurant.add(cursor.getString(1));
                nbStars.add(Float.parseFloat(cursor.getString(6)));
            }
        }
    }
    @Override
    public void onItemClick(int position) {
        Intent intent3 = new Intent(Page3.this, Page4.class);

        // Passer l'id de l'élement selectionné de RecyclerView de Page3 vers Page4
        Cursor cursor = database.getdata();
        cursor.moveToPosition(position);
        int selectedID = Integer.parseInt(cursor.getString(0));
        intent3.putExtra("selectedID", selectedID);

        // Passer les autres données de l'evaluation de Page3 vers Page4 (qualiteService, qualitePlats, prixMoyen)
        String qualiteService = cursor.getString(3);
        intent3.putExtra("qualiteService", qualiteService);
        String qualitePlats = cursor.getString(4);
        intent3.putExtra("qualitePlats", qualitePlats);
        String prixMoyen = String.valueOf(Float.parseFloat(cursor.getString(5)));
        String textPrix = prixMoyen+"£";
        intent3.putExtra("prixMoyen", textPrix);

        startActivity(intent3);
    }
}