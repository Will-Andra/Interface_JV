package com.example.interface_exercicio_java;

import android.util.Log;

import java.sql.SQLOutput;

public class Musico {
    private Instrumento instrumento;
    private Pessoa pessoa;


    public Musico(Instrumento instrumento, Pessoa pessoa){
        this.instrumento = instrumento;
        this.pessoa = pessoa;
    }

    public void tocarInstrumento(){
        Log.d("TAZ","Musico " + pessoa.getNome() + " tocando o instrumento");
        instrumento.somInstrumento();
        instrumento.amplificador();

    }
}
