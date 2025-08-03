package com.example.project;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;
public class Database extends SQLiteOpenHelper {
    int idRestaurant;
    public Database(@Nullable Context context) {
        super(context, "Database", null, 2);
    }
    @Override
    public void onCreate(SQLiteDatabase SQLdb) {
        String req="CREATE TABLE ratingAPP (idRestaurant integer primary key autoincrement, nomRestaurant text,adresseRestaurant text, qualiteService text, qualitePlats text, prixMoyen real, nbEtoiles real)";
        SQLdb.execSQL(req);
    }

    @Override
    public void onUpgrade(SQLiteDatabase SQLdb, int oldVersion, int newVersion) {
        String req = "DROP TABLE IF EXISTS ratingAPP";
        SQLdb.execSQL(req);
        onCreate(SQLdb);
    }
    // Création de la méthode AjouterDb qui permet d'ajouter une evaluation d'un restaurant
    public boolean AjouterDb(String adresseRestaurant, String nomRestaurant, String qualiteService, String qualitePlats, float prixMoyen, float nbEtoiles){
        SQLiteDatabase SQLdb = getWritableDatabase();
        ContentValues value = new ContentValues();
        value.put("adresseRestaurant",adresseRestaurant);
        value.put("nomRestaurant",nomRestaurant);
        value.put("qualiteService",qualiteService);
        value.put("qualitePlats",qualitePlats);
        value.put("prixMoyen",prixMoyen);
        value.put("nbEtoiles",nbEtoiles);
        long insertedID = SQLdb.insert("ratingAPP",null,value);
        SQLdb.close();
        return insertedID != 0;
    }
    // Création de la méthode SupprimerDb qui permet de supprimer une evaluation d'un restaurant
    public boolean SupprimerDb(int selectedID) {
        SQLiteDatabase SQLdb = getWritableDatabase();
        int deletedID = SQLdb.delete("ratingAPP", "idRestaurant = ?", new String[]{String.valueOf(selectedID)});  // Use idRestaurant
        SQLdb.close();
        return deletedID > 0;
    }

    // Création de la méthode ModifierDb qui permet de modifier l'evaluation d'un restaurant
    public boolean ModifierDb(int idRestaurant, String newQualiteService, String newQualitePlats, float newPrixMoyen, float newNbEtoiles) {
        SQLiteDatabase SQLdb = getWritableDatabase();
        ContentValues new_value = new ContentValues();
        new_value.put("qualiteService",newQualiteService);
        new_value.put("qualitePlats",newQualitePlats);
        new_value.put("prixMoyen",newPrixMoyen);
        new_value.put("nbEtoiles",newNbEtoiles);
        int updatedID = SQLdb.update("ratingAPP", new_value,"idRestaurant = ?", new String[]{String.valueOf(idRestaurant)});
        SQLdb.close();
        return updatedID > 0;
    }
    public Cursor getdata(){
        SQLiteDatabase SQLdb = this.getWritableDatabase();
        Cursor cursor = SQLdb.rawQuery("select * from ratingAPP",null);
        return cursor;
    }
}
