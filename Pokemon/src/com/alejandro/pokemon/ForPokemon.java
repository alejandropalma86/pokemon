package com.alejandro.pokemon;

public class ForPokemon {
    public static void main(String[] args) {
        String[] pokemones = {"Pikachu", "Charmander", "Bulbasaur", "Squirtle"};

        System.out.println("Ciclo FOR tradicional:");
        for (int i = 0; i < pokemones.length; i++) {
            System.out.println("Pokémon en la posición " + i + ": " + pokemones[i]);
        }
    }
}


