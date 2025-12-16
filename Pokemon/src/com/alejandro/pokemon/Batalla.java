package com.alejandro.pokemon;

public class Batalla {
    public static void main(String[] args) {
        //Creación de instancias
        Pokemon bulbasaur = new Pokemon("Bulbasaur");
        Pokemon charmander = new Pokemon("Charmander");

        //Uso de métodos de instancia
        bulbasaur.atacar();   // "Bulbasaur usa un ataque!"
        charmander.atacar();  // "Charmander usa un ataque!"
    }
}




