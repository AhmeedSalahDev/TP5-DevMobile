package com.example.tp5;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class Activity_Resultat extends AppCompatActivity {
    TextView txtResult, txtEtat;
    Button btnCall, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity2);
        txtResult = findViewById(R.id.txtIMC);
        txtEtat = findViewById(R.id.txtEtat);
        btnCall = findViewById(R.id.btnCall);
        btnBack = findViewById(R.id.btnBack);

        String prenom = getIntent().getStringExtra("prenom");
        double imc = getIntent().getDoubleExtra("imc", 0);
        String sexe = getIntent().getStringExtra("sexe");

        String civilite = "Femme".equals(sexe) ? "Madame" : "Monsieur";
        txtResult.setText(civilite + " " + prenom + " votre IMC est : " + String.format("%.2f", imc));

        int couleur;
        if (imc < 18.5) {
            txtEtat.setText("maigreur");
            couleur = R.color.colorOrange;
        } else if (imc < 25) {
            txtEtat.setText("normal");
            couleur = R.color.colorGreen;
        } else if (imc < 30) {
            txtEtat.setText("surpoids");
            couleur = R.color.colorOrange;
        } else {
            txtEtat.setText("obésité");
            couleur = R.color.colorRed;
        }
        txtEtat.setTextColor(ContextCompat.getColor(this, couleur));

        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent call = new Intent(Intent.ACTION_DIAL);
                call.setData(Uri.parse("tel:123"));
                startActivity(call);
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
