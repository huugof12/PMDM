package com.example.listahugo;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";

    private final ArrayList<Videojuego> videojuegos = new ArrayList<>();
    private AdaptadorVideojuegos adaptador;
    private RequestQueue cola;
    private CircularProgressIndicator pbCargando;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pbCargando = findViewById(R.id.pbCargando);
        adaptador = new AdaptadorVideojuegos(videojuegos);

        RecyclerView rvLista = findViewById(R.id.rvLista);
        rvLista.setLayoutManager(new LinearLayoutManager(this));
        rvLista.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        rvLista.setAdapter(adaptador);

        cola = Volley.newRequestQueue(this);
        cargarVideojuegos();
    }

    private void cargarVideojuegos() {
        pbCargando.setVisibility(View.VISIBLE);
        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET,
                URL_LISTAR,
                null,
                respuesta -> {
                    pbCargando.setVisibility(View.GONE);
                    rellenarLista(respuesta);
                },
                error -> {
                    pbCargando.setVisibility(View.GONE);
                    Log.e(TAG, "Error al cargar la lista", error);
                    Toast.makeText(this, R.string.error_servidor, Toast.LENGTH_LONG).show();
                }
        );
        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {
        videojuegos.clear();
        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);
                videojuegos.add(new Videojuego(
                        objeto.getInt("id"),
                        objeto.getString("titulo"),
                        objeto.getString("plataforma"),
                        objeto.getString("imagen")
                ));
            }
        } catch (JSONException e) {
            Log.e(TAG, "Error al leer el JSON", e);
            Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
        }
        adaptador.notifyDataSetChanged();
    }
}