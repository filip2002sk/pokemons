package pokemons;

public class Main {
    public static void main(String[] args) {
        DBPokemons dbPokemons = new DBPokemons();
        DBTrainers dbTrainers = new DBTrainers();

        System.out.println("--------- PRINTING POKEMONS ---------");
        dbPokemons.printAllPokemons();

        /*System.out.println("--------- ADDING POKEMON ---------");
        dbPokemons.addPokemon("Gengar", "Ghost", 4);*/

        /*System.out.println("--------- PRINTING POKEMONS ---------");
        dbPokemons.printAllPokemons();*/

        /*System.out.println("--------- DELETING POKEMON ---------");
        dbPokemons.deletePokemon(11);*/

        /*System.out.println("--------- PRINTING POKEMONS ---------");
        dbPokemons.printAllPokemons();*/

        /*System.out.println("--------- EDITING POKEMON ---------");
        dbPokemons.editPokemon("Alakazam");*/

        /*System.out.println("--------- PRINTING POKEMONS ---------");
        dbPokemons.printAllPokemons();*/

        System.out.println("--------- PRINTING TRAINERS ---------");
        dbTrainers.printAllTrainers();
    }
}
