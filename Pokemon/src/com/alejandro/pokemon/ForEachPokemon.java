package com.alejandro.pokemon;

public class ForEachPokemon {
    public static void main(String[] args) {
        String[] pokemones = {"Pikachu", "Charmander", "Bulbasaur", "Squirtle"};

        System.out.println("Ciclo FOR-EACH:");
        for (String pokemon : pokemones) {
            System.out.println("¡Yo elijo a " + pokemon + "!");
        }
    }
}



