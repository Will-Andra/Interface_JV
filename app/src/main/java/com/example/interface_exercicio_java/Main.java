package com.example.interface_exercicio_java;

public class Main {
    public static void main(String[] args) {

            Pessoa pessoa1 = new Pessoa("Chico Liso");
            Bateria bateria1 = new Bateria();
            Musico musico1 = new Musico(bateria1,pessoa1);
            musico1.tocarInstrumento();

    }

}
