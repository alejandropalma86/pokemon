package com.alejandro.pokemon;

public class Pokedex {

    //Variable estática
    public static String pokemonActivo = "Charmander";

    //Constante estática
    public static final int NIVEL_INICIAL = 5;

    //Método estático: comportamiento Global
    public static void mostrarInformacion() {
        System.out.println("Pokémon activo: " + pokemonActivo);
        System.out.println("Nivel inicial: " + NIVEL_INICIAL);
        System.out.println("Tipo: Fuego ");
    }
}
