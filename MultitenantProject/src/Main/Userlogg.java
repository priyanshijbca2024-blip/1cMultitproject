package Main;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class Userlogg {
    public static int role_choose;
    public static int a;

    public static void User() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {
            System.out.print("Enter Username: ");
            String username = sc.next();

            System.out.print("Enter Password: ");
            String password_hash = sc.next();

            PreparedStatement ps = con
                    .prepareStatement("SELECT * FROM users WHERE username=? and password_hash=?");

            ps.setString(1, username);
            ps.setString(2, password_hash);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println(" Access allowed");

            } else {
                System.out.println(" Access denied");
                a = 2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}