package com.example.figgeometrica;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultado = findViewById(R.id.textResultado);

        Rectangulo rect = new Rectangulo(5, 3);

        String texto = "Área: " + rect.calcularArea() +
                "\nPerímetro: " + rect.calcularPerimetro();

        resultado.setText(texto);
    }
}