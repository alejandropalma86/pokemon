package com.alejandro.pokemon;

//Subclase Charmander
public class Charmander extends HerenciaPokemon {
    public Charmander(int nivel) {
        super("Charmander", nivel);
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " usa lanza Llamas!");
    }
}
