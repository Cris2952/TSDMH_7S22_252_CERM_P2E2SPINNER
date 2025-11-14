package com.example.tsdmh_7s22_252_p2e3_cerm;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PrincipalActivity extends AppCompatActivity {
    Spinner spestados;
    String[] strestados;
    List<String> ListEstados;
    ArrayAdapter<String> adaptador;
    TextView lblestado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        strestados = new String[]{"Nuevo leon","CDMX","Durango","Guanajuato","Estado de México"};
        spestados = findViewById(R.id.spestados);
        lblestado = findViewById(R.id.lblestado);
        ListEstados = new ArrayList<>();
        Collections.addAll(ListEstados, strestados);
        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,ListEstados);
        spestados.setAdapter(adaptador);

        spestados.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
}