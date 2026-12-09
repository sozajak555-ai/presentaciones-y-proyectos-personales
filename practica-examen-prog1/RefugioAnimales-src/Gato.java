package com.mycompany.refugio;

public class Gato extends Animal {

    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String sonido() {
        return "Miau";
    }

    @Override
    public String getTipo() {
        return "Gato";
    }
}
