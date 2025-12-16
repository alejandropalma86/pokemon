package com.alejandro.pokemon;

public class SinRetornoPokemon {

    //Método sin retorno: solo imprime un mensaje
    public void atacar() {
        System.out.println("¡Pikachu usa Impactrueno!");
    }

    public static void main(String[] args) {
        SinRetornoPokemon pikachu = new SinRetornoPokemon();
        pikachu.atacar();  //Llamamos al método
    }
}
