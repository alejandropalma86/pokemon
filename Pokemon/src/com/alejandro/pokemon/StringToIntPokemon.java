package com.alejandro.pokemon;

public class StringToIntPokemon {
    public static void main(String[] args) {
        //Cadena de texto que representa la vida de Pikachu
        String vidaTexto = "120";

        //Convertir String a int
        int vida = Integer.parseInt(vidaTexto);

        System.out.println("La vida de Pikachu es: " + vida);

        //Ejemplo de uso: restar daño
        int daño = 30;
        vida -= daño;

        System.out.println("Después del ataque, la vida de Pikachu es: " + vida);
    }
}



