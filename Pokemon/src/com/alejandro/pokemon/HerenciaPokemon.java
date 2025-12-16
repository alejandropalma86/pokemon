package com.alejandro.pokemon;

//Clase base
public class HerenciaPokemon {
    protected String nombre;
    protected int nivel;

    public HerenciaPokemon(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
    }

    public void atacar() {
        System.out.println(nombre + " usa un ataque básico.");
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + ", Nivel: " + nivel);
    }
}




