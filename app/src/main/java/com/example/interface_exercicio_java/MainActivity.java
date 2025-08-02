package com.example.interface_exercicio_java;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        Pessoa pessoa1 = new Pessoa("Chico Liso");
        Bateria bateria1 = new Bateria();
        Musico musico1 = new Musico(bateria1,pessoa1);
        musico1.tocarInstrumento();

        Log.d("TAZ","----------------");

        Pessoa pessoa2 = new Pessoa("Chiquinha Tocatudo");
        Guitarra guitarra2 = new Guitarra();
        Musico musico2 = new Musico(guitarra2,pessoa2);
        musico2.tocarInstrumento();
        guitarra2.ajustePrevio();

        Log.d("TAZ","----------------");

        Pessoa pessoa3 = new Pessoa("Nelso da Gaita");
        Violino violino3 = new Violino();
        Musico musico3 = new Musico(violino3,pessoa3);
        musico3.tocarInstrumento();

        Log.d("TAZ", "---------------");

        Pessoa pessoa4 = new Pessoa("Zezinho Oliva");
        Guitarra guitarra4 = new Guitarra();
        Musico musico4 = new Musico(guitarra4, pessoa4);
        musico4.tocarInstrumento();
        guitarra4.ajustePrevio();

    }
}