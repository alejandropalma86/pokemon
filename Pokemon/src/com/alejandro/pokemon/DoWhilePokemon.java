package com.alejandro.pokemon;

import java.util.Random;

public class DoWhilePokemon {
    public static void main(String[] args) {
        int pokebolas = 3;
        boolean capturado = false;
        Random random = new Random();

        do {
            System.out.println("¡Lanzas una pokébola! (Pokébolas restantes: " + pokebolas + ")");
            pokebolas--;

            //50% de probabilidad de capturar
            if (random.nextBoolean()) {
                System.out.println("¡Has capturado a Bulbasaur!");
                capturado = true;
            }

        } while (!capturado && pokebolas > 0);

        if (!capturado) {
            System.out.println("¡Bulbasaur escapó...!");
        }
    }
}

