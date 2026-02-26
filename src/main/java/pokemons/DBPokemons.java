package pokemons;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DBPokemons {
    private static final String READ_ALL = "SELECT * FROM pokemon";
    private static final String CREATE = "INSERT INTO pokemon (name, type, trainer_id) VALUES (?, ?, ?)";
    private static final String DELETE = "DELETE FROM pokemon WHERE pokemon_id = ?";
    private static final String EDIT = "UPDATE pokemon SET name = ?, type = ?, trainer_id = ? WHERE pokemon_id = ?";

    public void printAllPokemons() {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(READ_ALL);
            final ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                System.out.println("pokemon ID: " + resultSet.getInt("pokemon_id") +
                        ", name: " + resultSet.getString("name") +
                        ", type: " + resultSet.getString("type") +
                        ", trainer ID: " + resultSet.getInt("trainer_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addPokemon(Scanner scanner) {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(CREATE);
            System.out.print("Enter pokemon's name: ");
            String name = scanner.next();
            preparedStatement.setString(1, name);
            System.out.print("Enter pokemon's type: ");
            String type = scanner.next();
            preparedStatement.setString(2, type);
            System.out.print("Enter pokemon's trainerID: ");
            int trainerID = scanner.nextInt();
            preparedStatement.setInt(3, trainerID);
            preparedStatement.executeUpdate();
            System.out.println("Pokemon has been added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletePokemon(Scanner scanner) {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(DELETE);
            System.out.print("Enter pokemon's ID: ");
            int pokemonID = scanner.nextInt();
            preparedStatement.setInt(1, pokemonID);
            preparedStatement.executeUpdate();
            System.out.println("Pokemon has been deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editPokemon(Scanner scanner) {
        try (Connection connection = HikariDBSource.getConnection()) {
            final PreparedStatement preparedStatement = connection.prepareStatement(EDIT);
            System.out.print("Enter pokemon's new name: ");
            String name = scanner.next();
            preparedStatement.setString(1, name);
            System.out.print("Enter pokemon's new type: ");
            String type = scanner.next();
            preparedStatement.setString(2, type);
            System.out.print("Enter pokemon's new trainerID: ");
            int trainerID = scanner.nextInt();
            preparedStatement.setInt(3, trainerID);
            System.out.print("Enter pokemon's ID: ");
            int pokemonID = scanner.nextInt();
            preparedStatement.setInt(4, pokemonID);
            preparedStatement.executeUpdate();
            System.out.println("Pokemon has been updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
