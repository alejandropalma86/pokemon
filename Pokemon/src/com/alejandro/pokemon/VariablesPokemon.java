package com.alejandro.pokemon;

public class VariablesPokemon {

    //VARIABLE ESTÁTICA ("Global" Compartida)
    // Es la misma para TODAS las instancias
    public static final int MAX_HP_BASE = 100;

    //VARIABLE DE INSTANCIA ("Global" del Objeto)
    // Es única para cada objeto (instancia) creado.
    private String nombrePokemon;
    private int nivel;

    // Constructor para inicializar las variables de instancia
    public VariablesPokemon(String nombre, int lvl) {
        this.nombrePokemon = nombre;
        this.nivel = lvl;
    }

    public void mostrarEstadisticas() {
        //VARIABLE LOCAL
        //Solo existe dentro de este método (mostrarEstadisticas)
        String estadoAtaque = "Listo para la batalla";

        System.out.println("--- Reporte de Pokémon ---");
        System.out.println("Nombre: " + this.nombrePokemon); //Accede a la Variable de Instancia
        System.out.println("Nivel: " + this.nivel); //Accede a la Variable de Instancia
        System.out.println("HP Base (Regla Global): " + VariablesPokemon.MAX_HP_BASE); //Accede a la Variable Estática
        System.out.println("Estado del Ataque: " + estadoAtaque); //Accede a la Variable Local
    }

    public static void main(String[] args) {
        //Creamos dos instancias diferentes (dos Pokémon distintos)
        VariablesPokemon pika = new VariablesPokemon("Pikachu", 25);
        VariablesPokemon squirtle = new VariablesPokemon("Squirtle", 20);

        System.out.println("### POKÉMON 1 ###");
        pika.mostrarEstadisticas();

        System.out.println("\n### POKÉMON 2 ###");
        squirtle.mostrarEstadisticas();

        //Demostración del alcance Estático (Global):
        //La variable MAX_HP_BASE es la misma para ambos.
        System.out.println("\nDemostración Estática/Global:");
        System.out.println("HP Base desde Pikachu: " + pika.MAX_HP_BASE);
        System.out.println("HP Base desde Squirtle: " + squirtle.MAX_HP_BASE);

        //Si se intenta usar la variable local de 'mostrarEstadisticas' aquí, fallará.
        //String prueba = estadoAtaque; //Error de compilación
    }
}

