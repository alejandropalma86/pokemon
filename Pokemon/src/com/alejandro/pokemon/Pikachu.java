package com.alejandro.pokemon;

//Subclase Pikachu
public class Pikachu extends HerenciaPokemon {
    public Pikachu(int nivel) {
        super("Pikachu", nivel);
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " usa Impactrueno!");
    }
}


