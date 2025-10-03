package com.aperture.signozodiacal;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.lang.ref.ReferenceQueue;

public class ActivityMain extends AppCompatActivity {

    EditText txtNombre;
    EditText txtDia;
    EditText txtMes;
    Button btnCalculo;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inicializarComponentes();

        btnCalculo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {calcularSignoZodiaco();}
        });
    }

    private void inicializarComponentes(){
        txtNombre = findViewById(R.id.txtNombre);
        txtDia = findViewById(R.id.txtDia);
        txtMes = findViewById(R.id.txtMes);
        btnCalculo = findViewById(R.id.btnCalculo);
        txtResultado = findViewById(R.id.txtResultado);
    }

    private void calcularSignoZodiaco(){
        int dia = Integer.parseInt(txtDia.getText().toString());
        int mes = Integer.parseInt(txtMes.getText().toString());
        String nombre  = txtNombre.getText().toString();
        String url = "https://7c67-201-163-190-4.ngrok-free.app/Rest_SignoZodiacal/api/signo/zodiaco?nombre="+nombre+"&dia="+dia+"&mes=03"+mes;
        RequestQueue rq = Volley.newRequestQueue(getBaseContext());
        Response.Listener<String> rl = new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                JsonObject jso = (JsonObject) JsonParser.parseString(response);
                txtResultado.setText(jso.get("result").getAsString());
            }
        };
        Response.ErrorListener rel = new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                txtResultado.setText("Ocurrió Un Fallo Inesperado");
            }
        };
        StringRequest sr = new StringRequest(Request.Method.GET, url, rl, rel);
        rq.add(sr);
    }
}