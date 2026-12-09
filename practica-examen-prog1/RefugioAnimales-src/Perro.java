package com.mycompany.refugio;

public class Perro extends Animal {

    public Perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String sonido() {
        return "Guau";
    }

    @Override
    public String getTipo() {
        return "Perro";
    }
}
