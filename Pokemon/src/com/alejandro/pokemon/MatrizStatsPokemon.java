package com.alejandro.pokemon;

public class MatrizStatsPokemon {
    public static void main(String[] args) {
        //Arreglo de nombres de Pokémon
        String[] pokemones = {"Pikachu", "Charmander", "Bulbasaur"};

        //Matriz de estadísticas: {ataque, defensa, velocidad}
        int[][] stats = {
                {55, 40, 90},  // Pikachu
                {52, 43, 65},  // Charmander
                {49, 49, 45}   // Bulbasaur
        };

        //Recorrer los Pokémon y mostrar sus estadísticas
        for (int i = 0; i < pokemones.length; i++) {
            System.out.println("Estadísticas de " + pokemones[i] + ":");
            System.out.println("   Ataque:   " + stats[i][0]);
            System.out.println("   Defensa:  " + stats[i][1]);
            System.out.println("   Velocidad:" + stats[i][2]);
            System.out.println();
        }
    }
}


