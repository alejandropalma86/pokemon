package com.alejandro.pokemon;

import java.util.ArrayList;

public class ArrayListNivelesPokemon {
    public static void main(String[] args) {
        //Crear un ArrayList de enteros para guardar niveles
        ArrayList<Integer> niveles = new ArrayList<>();

        //Agregar niveles de Pokemones
        niveles.add(5);   //Pikachu nivel 5
        niveles.add(8);   //Charmander nivel 8
        niveles.add(10);  //Bulbasaur nivel 10

        //Mostrar la lista completa
        System.out.println("Niveles iniciales: " + niveles);

        //Acceder a un nivel por su índice
        System.out.println("El primer nivel es: " + niveles.get(0));

        //Modificar un nivel (Charmander sube de 8 a 12)
        niveles.set(1, 12);
        System.out.println("Después de entrenar a Charmander: " + niveles);

        //Eliminar un nivel (Bulbasaur ya no está en la lista)
        niveles.remove(2);
        System.out.println("Después de quitar a Bulbasaur: " + niveles);

        //Recorrer la lista con for-each
        System.out.println("Niveles actuales en el equipo:");
        for (int nivel : niveles) {
            System.out.println(" - Nivel " + nivel);
        }

        //Tamaño del ArrayList
        System.out.println("Cantidad de Pokemones en la lista: " + niveles.size());
    }
}

