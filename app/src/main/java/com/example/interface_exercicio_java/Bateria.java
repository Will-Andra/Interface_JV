package com.example.interface_exercicio_java;

import android.util.Log;

public class Bateria implements Instrumento{
    @Override
    public void somInstrumento() {
        Log.d("TAZ","Bateria emitindo som");
    }

    @Override
    public void amplificador() {
        Log.d("TAZ","Sem amplificador");
    }
}
