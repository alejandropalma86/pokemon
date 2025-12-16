package com.alejandro.pokemon;

public class MatrizPokemon {
    public static void main(String[] args) {
        //Declarar y crear un arreglo bidimensional
        String[][] entrenadoresPokemones = {
                {"Ash", "Pikachu", "Bulbasaur"},
                {"Misty", "Staryu", "Psyduck"},
                {"Brock", "Onix", "Geodude"}
        };

        //Recorrer la matriz con dos ciclos for
        for (int i = 0; i < entrenadoresPokemones.length; i++) { // filas
            System.out.println("Entrenador: " + entrenadoresPokemones[i][0]);

            for (int j = 1; j < entrenadoresPokemones[i].length; j++) { // columnas
                System.out.println("   Pokémon: " + entrenadoresPokemones[i][j]);
            }
            System.out.println(); // salto de línea
        }
    }
}



