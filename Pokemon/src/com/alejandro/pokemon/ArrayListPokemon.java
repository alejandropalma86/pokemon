package com.alejandro.pokemon;

import java.util.ArrayList;

public class ArrayListPokemon {
    public static void main(String[] args) {
        //Crear un ArrayList de Strings para guardar Pokemones
        ArrayList<String> pokemones = new ArrayList<>();

        //Agregar Pokémon al ArrayList
        pokemones.add("Pikachu");
        pokemones.add("Charmander");
        pokemones.add("Bulbasaur");
        pokemones.add("Squirtle");

        //Mostrar la lista completa
        System.out.println("Pokemones iniciales: " + pokemones);

        //Acceder a un Pokémon por su índice
        System.out.println("El primer Pokémon es: " + pokemones.get(0));

        //Eliminar un Pokémon
        pokemones.remove("Bulbasaur");
        System.out.println("Después de eliminar a Bulbasaur: " + pokemones);

        //Recorrer el ArrayList con for-each
        System.out.println("Lista de Pokemones en batalla:");
        for (String p : pokemones) {
            System.out.println(" - " + p);
        }

        //Tamaño del ArrayList
        System.out.println("Cantidad de Pokemones en la lista: " + pokemones.size());
    }
}

