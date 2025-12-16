package com.alejandro.pokemon;

public class ArregloPokemones {
    public static void main(String[] args) {
        //Declarar y crear un arreglo de nombres de Pokémon
        String[] pokemones = {"Pikachu", "Charmander", "Bulbasaur", "Squirtle"};

        //Recorrer el arreglo con un for tradicional
        System.out.println("Lista de Pokemones:");
        for (int i = 0; i < pokemones.length; i++) {
            System.out.println("Posición " + i + ": " + pokemones[i]);
        }

        //Recorrer el arreglo con un for-each
        System.out.println("\n¡Yo elijo a:");
        for (String pokemon : pokemones) {
            System.out.println(pokemon);
        }
    }
}


