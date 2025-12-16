package com.alejandro.pokemon;

public class ClasesObjetosPokemon {

    //Atributos
    private String nombre;
    private String tipo;
    private int nivel;
    private int salud;

    //Métodos (Comportamiento)
    public void mostrarInfo() {
        System.out.println("Pokémon: "+ nombre + "\n" +
                           "Tipo: " + tipo + "\n" +
                           "Nivel: " + nivel + "\n" +
                           "Salud: " + salud);
    }

    public void atacar(String ataque) {
        System.out.println(nombre + " usa " + ataque + "!");
    }

    //Constructor
    public ClasesObjetosPokemon(String nombre, String tipo, int nivel, int salud) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.salud = salud;
    }

    public static void main(String[] args) {
        //Crear las instancias de Pokemon
        ClasesObjetosPokemon pikachu = new ClasesObjetosPokemon("Pikachu", "Eléctrico", 15, 100);
        ClasesObjetosPokemon charmander = new ClasesObjetosPokemon("Charmander", "Fuego", 12, 95);

        //Usar métodos
        pikachu.mostrarInfo();
        pikachu.atacar("Impactrueno");
        charmander.mostrarInfo();
        charmander.atacar("Llamarada");

    }

}
