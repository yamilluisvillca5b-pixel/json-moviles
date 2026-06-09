package com.movil.ejemplo5;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try {

            // SERIALIZACIÓN
            JSONObject notaJson = new JSONObject();

            notaJson.put("titulo", "Estudio de JSON");
            notaJson.put("descripcion", "JSON es un formato ligero para intercambio de datos");

            String jsonString = notaJson.toString();

            Log.d("JSON_TEST", "JSON generado: " + jsonString);

            // DESERIALIZACIÓN
            JSONObject jsonRecibido = new JSONObject(jsonString);

            String titulo = jsonRecibido.getString("titulo");
            String descripcion = jsonRecibido.getString("descripcion");

            Log.d("JSON_TEST", "Titulo: " + titulo);
            Log.d("JSON_TEST", "Descripcion: " + descripcion);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}