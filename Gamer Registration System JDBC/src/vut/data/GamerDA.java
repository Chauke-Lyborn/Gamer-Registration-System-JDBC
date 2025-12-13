/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Examiner
 */
public class GamerDA {

    private static Connection conObj;
    private static Statement stmt;
    private static ResultSet resltset;
    private static ArrayList<Gamer> arListGamer = new ArrayList<>();

    public static void initialiseConnection() throws DataStorageException {
        final String USERNAME = "root";
        final String PASSWORD = "chauke";
        final String URL = "jdbc:mysql://localhost/Gamers";

        try {
            conObj = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            stmt = conObj.createStatement();
        } catch (SQLException ex) {
            throw new DataStorageException("Connection failed: " + ex.getMessage());
        }
    }

    public static void addNewGamer(Gamer objGamer) throws DuplicateException {
        try {
            String code = objGamer.getCode();
            String id = objGamer.getId();
            String name = objGamer.getName();
            int age = objGamer.getAge();
            double regFee = objGamer.getRegitrationFee();

            // Declare default values
            String sql = "";

            if (objGamer instanceof AmGamer) {
                AmGamer ag = (AmGamer) objGamer;
                int category = ag.getCategory();

                sql = "INSERT INTO tblGamers (Gamer_Code, Gamer_ID, Full_Name, Age, Category, Years_Registered, Rank, Registration_Fee_Paid) VALUES ("
                        + "'" + code + "', '" + id + "', '" + name + "', " + age + ", "
                        + category + ", NULL, NULL, " + regFee + ")";

            } else if (objGamer instanceof ProGamer) {
                ProGamer pg = (ProGamer) objGamer;
                int regYears = pg.getRegYears();
                int rank = pg.getRank();

                sql = "INSERT INTO tblGamers (Gamer_Code, Gamer_ID, Full_Name, Age, Category, Years_Registered, Rank, Registration_Fee_Paid) VALUES ("
                        + "'" + code + "', '" + id + "', '" + name + "', " + age + ", "
                        + "NULL, " + regYears + ", " + rank + ", " + regFee + ")";
            }

            stmt.executeUpdate(sql);

        } catch (SQLException ex) {
            throw new DuplicateException("Failed to add gamer: " + ex.getMessage());
        }
    }

    public static ArrayList<Gamer> returnAllGamers() throws NotFoundException {
        ArrayList<Gamer> arListGamer = new ArrayList<>();

        try {
            String sql = "SELECT * FROM tblGamers";
            resltset = stmt.executeQuery(sql);

            while (resltset.next()) {
                String code = resltset.getString("Gamer_Code");
                String id = resltset.getString("Gamer_ID");
                String name = resltset.getString("Full_Name");
                int age = resltset.getInt("Age");
                double regFee = resltset.getDouble("Registration_Fee_Paid");

                int category = resltset.getInt("Category");
                int regYears = resltset.getInt("Years_Registered");
                int rank = resltset.getInt("Rank");

                if (category != 0) {
                    AmGamer ag = new AmGamer(id, name, age, category);
                    ag.setCode(code);
                    arListGamer.add(ag);
                } else {
                    ProGamer pg = new ProGamer(id, name, age, regYears, rank);
                    pg.setCode(code);
                    arListGamer.add(pg);
                }
            }

            resltset.close();
        } catch (SQLException ex) {
            throw new NotFoundException("No gamers found: " + ex.getMessage());
        }

        return arListGamer;
    }

 public static double calcAverageAge() throws NotFoundException {

    int totalAge = 0;
    int count = 0;

    try {
        String sql = "SELECT Age, Category FROM tblGamers";
        resltset = stmt.executeQuery(sql);

        while (resltset.next()) {
            int age = resltset.getInt("Age");
            int category = resltset.getInt("Category");

            if (category != 0) {
                totalAge += age;
                count++;
            }
        }

        resltset.close();

        if (count == 0) {
            throw new NotFoundException("No Amateur gamers found.");
        }

        return (double) totalAge / count;

    } catch (SQLException ex) {
        throw new NotFoundException("Error calculating average age: " + ex.getMessage());
    }
}


    public static void updateCategory(String gamerCode, int newCategory) throws NotFoundException {
        try {
            String query = "SELECT * FROM tblGamers WHERE Gamer_Code = '" + gamerCode + "'";
            resltset = stmt.executeQuery(query);

            if (resltset.next()) {
                String gamerID = resltset.getString("Gamer_ID");
                String fullName = resltset.getString("Full_Name");
                int gamerAge = resltset.getInt("Age");

                AmGamer updatedGamer = new AmGamer(gamerID, fullName, gamerAge, newCategory);
                String generatedCode = updatedGamer.genCode();

                String updateQuery = "UPDATE tblGamers SET Category = " + newCategory
                        + " WHERE Gamer_Code = '" + gamerCode + "'";
                stmt.executeUpdate(updateQuery);
            } else {
                throw new NotFoundException("No gamer found with code: " + gamerCode);
            }
        } catch (SQLException sqlEx) {
            throw new NotFoundException("Unable to complete update: " + sqlEx.getMessage());
        }
    }

}
