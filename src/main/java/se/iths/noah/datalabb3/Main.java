package se.iths.noah.datalabb3;

import se.iths.noah.datalabb3.model.Person;
import se.iths.noah.dbconnection.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        boolean done = false;
        while (!done) {
            IO.println("1. Add person \n 2. List persons \n 3. Exit");
            switch (IO.readln("What do you want to do?: ")) {

                case "1":
                    savePerson(IO.readln("first name: "),
                            IO.readln("last name: "), LocalDate.parse(IO.readln("date of birth: ")),
                            Double.parseDouble(IO.readln("income: ")));
                    break;
                case "2":
                    getAllPersons().forEach(System.out::println);
                    break;
                case "3":
                    done = true;
                    IO.println("Goodbye!");
                    break;
                default:
                    IO.println("Please enter a valid option");
                    break;

            }
        }


    }

    public static List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person";
        try (Connection connection = DatabaseManager.getInstance().getConnection()) {
            IO.println(connection.getMetaData().getDatabaseProductName());
            IO.println(connection.getCatalog());
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            Person person;
            while (rs.next()) {
                Integer id = rs.getInt("person_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                LocalDate dob = rs.getDate("dob").toLocalDate();
                double income = rs.getDouble("income");
                person = new Person(id, firstName, lastName, dob, income);

                persons.add(person);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
        return persons;
    }

    public static int savePerson(String firstName, String lastName,
                                 LocalDate dob, double income) {
        int rows = 0;
        String sql = "INSERT INTO person " +
                "(first_name, last_name, dob, income)" +
                " VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseManager.getInstance().getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setDate(3, java.sql.Date.valueOf(dob));
            stmt.setDouble(4, income);
            rows = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }
}
