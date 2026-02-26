package crud;

import pokemons.DBPokemons;

import java.util.Scanner;

public class CRUDPokemons {
    public static void main(String[] args) {

        DBPokemons db = new DBPokemons();

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while(isRunning) {
            System.out.println("***************************");
            System.out.println("      POKEMON'S MENU      ");
            System.out.println("***************************");
            System.out.println("1. Show all pokemons");
            System.out.println("2. Create new pokemon");
            System.out.println("3. Delete existing pokemon");
            System.out.println("4. Edit existing pokemon");
            System.out.println("5. Exit menu");
            System.out.println("***************************");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch(choice) {
                case 1 -> db.printAllPokemons();
                case 2 -> db.addPokemon(scanner);
                case 3 -> db.deletePokemon(scanner);
                case 4 -> db.editPokemon(scanner);
                case 5 -> isRunning = false;
                default -> System.out.println("Invalid input!");
            }
        }

        System.out.println("Menu has been closed!");
    }
}
