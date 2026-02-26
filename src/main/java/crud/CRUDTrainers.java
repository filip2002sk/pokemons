package crud;

import pokemons.DBTrainers;

import java.util.Scanner;

public class CRUDTrainers {
    public static void main(String[] args) {

        DBTrainers db = new DBTrainers();

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while(isRunning) {
            System.out.println("***************************");
            System.out.println("      TRAINER'S MENU      ");
            System.out.println("***************************");
            System.out.println("1. Show all trainers");
            System.out.println("2. Create new trainer");
            System.out.println("3. Delete existing trainer");
            System.out.println("4. Edit existing trainer");
            System.out.println("5. Exit menu");
            System.out.println("***************************");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch(choice) {
                case 1 -> db.printAllTrainers();
                case 2 -> db.addTrainer(scanner);
                case 3 -> db.deleteTrainer(scanner);
                case 4 -> db.editTrainer(scanner);
                case 5 -> isRunning = false;
                default -> System.out.println("Invalid input!");
            }
        }

        System.out.println("Menu has been closed!");
    }
}
