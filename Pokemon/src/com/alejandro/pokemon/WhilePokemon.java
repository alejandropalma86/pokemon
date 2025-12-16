package com.alejandro.pokemon;

public class WhilePokemon {
    public static void main(String[] args) {
        int energia = 5; //Puntos de energía del ataque

        System.out.println("¡Comienza el ataque!");
        while (energia > 0) {
            System.out.println("Pikachu usa Impactrueno  (energía restante: " + energia + ")");
            energia--; // se consume energía en cada ataque
        }
        System.out.println("Pikachu está cansado... ya no puede atacar.");
    }
}

