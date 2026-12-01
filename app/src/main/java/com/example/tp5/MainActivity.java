package com.example.tp5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText edtPrenom, edtPoids, edtTaille;
    private Button btnCalculer;
    private RadioButton rbHomme, rbFemme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        edtPrenom = findViewById(R.id.etPrenom);
        edtPoids = findViewById(R.id.etPoids);
        edtTaille = findViewById(R.id.etTaille);
        btnCalculer = findViewById(R.id.btnCalculer);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);

        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String prenom = edtPrenom.getText().toString().trim();
                String sPoids = edtPoids.getText().toString().trim().replace(',', '.');
                String sTaille = edtTaille.getText().toString().trim().replace(',', '.');

                if (prenom.isEmpty() || sPoids.isEmpty() || sTaille.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Remplis le prénom, le poids et la taille", Toast.LENGTH_SHORT).show();
                    return;
                }

                float poids, taille;
                try {
                    poids = Float.parseFloat(sPoids);
                    taille = Float.parseFloat(sTaille);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Valeurs numériques invalides", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (poids <= 0 || taille <= 0 || taille > 3) {
                    Toast.makeText(MainActivity.this, "Poids en kg, taille en mètres (ex. 1.70)", Toast.LENGTH_SHORT).show();
                    return;
                }

                float imc = poids / (taille * taille);
                String sexe = rbHomme.isChecked() ? "Homme" : "Femme";

                Intent i = new Intent(MainActivity.this, Activity_Resultat.class);
                i.putExtra("prenom", prenom);
                i.putExtra("imc", (double) imc);
                i.putExtra("sexe", sexe);
                startActivity(i);
            }
        });
    }
}
