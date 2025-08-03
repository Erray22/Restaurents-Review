package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class Page1 extends AppCompatActivity {

    // Déclaration des attribues
    TextInputEditText Firstname, SecondName, PhoneNumber, Email;
    Button Login, Reset, View;
    Database database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page1);

        // Récupération des Zones de texts depuis les layouts
        Firstname = findViewById(R.id.nom);
        SecondName = findViewById(R.id.prenom);
        PhoneNumber = findViewById(R.id.number);
        Email = findViewById(R.id.email);

        database = new Database(this);
        // Récupération des boutons depuis les layouts
        Login = findViewById(R.id.inscrire);
        Login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom1 = Firstname.getText().toString();
                String nom2 = SecondName.getText().toString();
                String numero = PhoneNumber.getText().toString();
                String adresse = Email.getText().toString();
                // Affichage d'une boîte de dialogue d'erreur si l'un des champs est vide
                if (nom1.isEmpty() || nom2.isEmpty() || numero.isEmpty() || adresse.isEmpty())
                    new AlertDialog.Builder(Page1.this)
                            .setTitle("Error !")
                            .setMessage("One or many fields are required .")
                            .setPositiveButton(android.R.string.ok, null)
                            .show();
                // Basic email validation (checks for "@")
                else if (!adresse.contains("@")) {
                    new AlertDialog.Builder(Page1.this)
                            .setTitle("Invalid Email")
                            .setMessage("Please enter a valid email address (including '@').")
                            .setPositiveButton(android.R.string.ok, null)
                            .show();
                    return; // Exit the function if email is invalid
                }
                else {
                    Toast.makeText(Page1.this, "Welcome back "+nom1+" "+nom2, Toast.LENGTH_LONG).show();
                    Intent intent1 = new Intent(Page1.this, Page2.class);
                    startActivity(intent1);
                    }
                }
        });
        // L'appui sur le bouton reset permet D'éffacer les informations saisies
        Reset = findViewById(R.id.raz);
        Reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Firstname.setText("");
                SecondName.setText("");
                PhoneNumber.setText("");
                Email.setText("");
            }
        });
        View = findViewById(R.id.afficher);
        View.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent ViewIntent = new Intent(Page1.this, Page3.class);
                startActivity(ViewIntent);
            }
        });

    }
}