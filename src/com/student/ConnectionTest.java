
package com.student;

import java.sql.Connection;

public class ConnectionTest {

    public static void main(String[] args) {

        try {

            Connection con = DatabaseConnection.getConnection();

            if (con != null) {

                System.out.println("Database Connection Successful!");

                con.close();
            }

        } catch (Exception e) {

            System.out.println("Connection Failed!");
            e.printStackTrace();

        }
    }
}

