package com.example.interface_exercicio_java;

import android.util.Log;

public class Violino implements Instrumento{
    @Override
    public void somInstrumento() {
        Log.d("TAZ","Violino emitindo som");
    }

    @Override
    public void amplificador() {
        Log.d("TAZ","Com amplificador");
    }
}
