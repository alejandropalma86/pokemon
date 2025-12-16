package com.alejandro.pokemon;

public class ArregloNiveles {
    public static void main(String[] args) {
        //Declarar y crear un arreglo de enteros con los niveles
        int[] niveles = {12, 15, 10, 8};

        System.out.println("Niveles de los Pokemones:");
        for (int i = 0; i < niveles.length; i++) {
            System.out.println("Pokémon en posición " + i + " tiene nivel " + niveles[i]);
        }
    }
}



