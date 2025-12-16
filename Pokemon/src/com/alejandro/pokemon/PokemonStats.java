package com.alejandro.pokemon;

public class PokemonStats {

    //Método que muestra estadísticas de un Pokémon
    public void mostrarEstadisticas() {
        //Variables numéricas
        int nivel = 25;
        double peso = 6.9;         //kilogramos
        byte velocidad = 90;       //Velocidad base
        short ataque = 52;
        long experiencia = 15000L; //Experiencia acumulada
        float altura = 0.7f;       //Metros

        //Variables alfanuméricas
        char tipoInicial = 'F';    //F de Fuego
        String nombre = "Charmander";
        String habilidad = "Mar Llamas";

        //Mostrar la información
        System.out.println("Estadísticas de Pokémon:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Nivel: " + nivel);
        System.out.println("Tipo: " + tipoInicial);
        System.out.println("Altura: " + altura + " m");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Velocidad base: " + velocidad);
        System.out.println("Ataque base: " + ataque);
        System.out.println("Experiencia acumulada: " + experiencia);
        System.out.println("Habilidad especial: " + habilidad);
    }
}
