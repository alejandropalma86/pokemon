package com.alejandro.pokemon;

public class StaticPokemon {

    public static void main(String[] args) {

        //Acceso directo a una variable estática
        System.out.println("Pokémon cargado: " + Pokedex.pokemonActivo);

        // Acceso directo a un método estático
        Pokedex.mostrarInformacion();

        //Modificación del estado estático
        Pokedex.pokemonActivo = "Flareon";
        System.out.println("\nCambio de Pokémon...\n");
        Pokedex.mostrarInformacion();
    }

}
