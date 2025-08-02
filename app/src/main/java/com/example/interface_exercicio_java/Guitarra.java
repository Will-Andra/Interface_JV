package com.example.interface_exercicio_java;

import android.util.Log;

public class Guitarra implements Instrumento{
    @Override
    public void somInstrumento() {
        Log.d("TAZ","Guitarra emitindo som");
    }

    @Override
    public void amplificador() {
        Log.d("TAZ","Com amplificador");
    }

    public void ajustePrevio(){
        Log.d("TAZ", "Necessário ajuste prévio");

    }
}
