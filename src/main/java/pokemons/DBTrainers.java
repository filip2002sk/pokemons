package pokemons;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DBTrainers {
    private static final String READ_ALL = "SELECT * FROM trainer";
    private static final String CREATE = "INSERT INTO trainer (name, age) VALUES (?, ?)";
    private static final String DELETE = "DELETE FROM trainer WHERE trainer_id = ?";
    private static final String EDIT = "UPDATE trainer SET name = ?, age = ? WHERE trainer_id = ?";

    public void printAllTrainers() {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(READ_ALL);
            final ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                System.out.println("trainer ID: " + resultSet.getInt("trainer_id") +
                        ", name: " + resultSet.getString("name") +
                        ", age: " + resultSet.getInt("age"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addTrainer(Scanner scanner) {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(CREATE);
            System.out.print("Enter trainer's name: ");
            String name = scanner.next();
            preparedStatement.setString(1, name);
            System.out.print("Enter trainer's age: ");
            int age = scanner.nextInt();
            preparedStatement.setInt(2, age);
            preparedStatement.executeUpdate();
            System.out.println("Trainer has been added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteTrainer(Scanner scanner) {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(DELETE);
            System.out.print("Enter trainer's ID: ");
            int trainerID = scanner.nextInt();
            preparedStatement.setInt(1, trainerID);
            preparedStatement.executeUpdate();
            System.out.println("Trainer has been deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editTrainer(Scanner scanner) {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(EDIT);
            System.out.print("Enter trainer's new name: ");
            String name = scanner.next();
            preparedStatement.setString(1, name);
            System.out.print("Enter trainer's new age: ");
            int age = scanner.nextInt();
            preparedStatement.setInt(2, age);
            System.out.print("Enter trainer's ID: ");
            int trainerID = scanner.nextInt();
            preparedStatement.setInt(3, trainerID);
            preparedStatement.executeUpdate();
            System.out.println("Trainer has been updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
