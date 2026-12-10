package com.example.listahugo;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "id";
    private static final String TAG = "DetalleActivity";
    private static final String URL_VER = "http://10.0.2.2/api/ver.php";

    private ImageView ivImagenDetalle;
    private TextView tvTituloDetalle;
    private TextView tvPlataformaDetalle;
    private TextView tvErrorDetalle;
    private CircularProgressIndicator pbDetalle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivImagenDetalle = findViewById(R.id.ivImagenDetalle);
        tvTituloDetalle = findViewById(R.id.tvTituloDetalle);
        tvPlataformaDetalle = findViewById(R.id.tvPlataformaDetalle);
        tvErrorDetalle = findViewById(R.id.tvErrorDetalle);
        pbDetalle = findViewById(R.id.pbDetalle);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        cargarDetalle(id);
    }

    private void cargarDetalle(int id) {
        String url = Uri.parse(URL_VER).buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build()
                .toString();

        RequestQueue cola = Volley.newRequestQueue(this);
        pbDetalle.setVisibility(View.VISIBLE);

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                respuesta -> {
                    pbDetalle.setVisibility(View.GONE);
                    mostrarDetalle(respuesta);
                },
                error -> {
                    pbDetalle.setVisibility(View.GONE);
                    Log.e(TAG, "Error al cargar el detalle", error);
                    if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
                        mostrarError(R.string.error_no_existe);
                    } else {
                        mostrarError(R.string.error_servidor);
                    }
                }
        );
        cola.add(peticion);
    }

    private void mostrarDetalle(JSONObject objeto) {
        try {
            String titulo = objeto.getString("titulo");
            String plataforma = objeto.getString("plataforma");
            String imagen = objeto.getString("imagen");

            tvErrorDetalle.setVisibility(View.GONE);
            ivImagenDetalle.setVisibility(View.VISIBLE);
            tvTituloDetalle.setVisibility(View.VISIBLE);
            tvPlataformaDetalle.setVisibility(View.VISIBLE);

            tvTituloDetalle.setText(titulo);
            tvPlataformaDetalle.setText(plataforma);
            Glide.with(this)
                    .load(imagen)
                    .into(ivImagenDetalle);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(titulo);
            }
        } catch (JSONException e) {
            Log.e(TAG, "Error al leer el JSON del detalle", e);
            Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
        }
    }

    private void mostrarError(int idMensaje) {
        ivImagenDetalle.setVisibility(View.GONE);
        tvTituloDetalle.setVisibility(View.GONE);
        tvPlataformaDetalle.setVisibility(View.GONE);
        tvErrorDetalle.setText(idMensaje);
        tvErrorDetalle.setVisibility(View.VISIBLE);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}