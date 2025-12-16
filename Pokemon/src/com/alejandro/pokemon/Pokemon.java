package com.alejandro.pokemon;

public class Pokemon {
    //Atributo
    private String nombre;

    //Constructor
    public Pokemon(String nombre) {
        this.nombre = nombre;
    }

    //Método de instancia (necesita un objeto para usarse)
    public void atacar() {
        System.out.println(nombre + " usa un ataque!");
    }
}







