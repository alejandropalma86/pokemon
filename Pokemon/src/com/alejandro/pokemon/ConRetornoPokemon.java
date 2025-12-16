package com.alejandro.pokemon;

public class ConRetornoPokemon {

    //Método con retorno: devuelve un valor numérico (daño)
    public int calcularDano() {
        int dano = 40;
        return dano;
    }

    public static void main(String[] args) {
        ConRetornoPokemon charmander = new ConRetornoPokemon();

        //Guardamos el valor que devuelve el método
        int danoAtaque = charmander.calcularDano();

        System.out.println("¡Charmander usa Llamarada y causa " + danoAtaque + " puntos de daño!");
    }
}



