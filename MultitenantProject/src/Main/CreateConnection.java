package Main;

import java.util.*;
import java.sql.*;

public class CreateConnection {
    public static Connection getConnection() {

        Connection con = null;
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/tenants", "root", "priya@43#2005");

        }

        catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    public static void main(String[] args) {

        Connection con = getConnection();
        if (con != null) {
            System.out.println(" success");
        } else {
            System.out.println("failed");
        }
    }
}
