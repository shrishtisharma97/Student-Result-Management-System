
package com.student;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseTest {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_result_db";
        String username = "root";

        // Apna MySQL root password yahan enter karo
        String password = "Shri@123";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            connection.close();

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        }
    }
}
