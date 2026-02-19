package Auditor;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class Auditorlogg {
    public static int role_choose;
    public static int a;

    public static void auditorlogg() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {

            System.out.println(" Tenant ID: ");
            int tenant_id = sc.nextInt();

            System.out.print("Enter Username: ");
            String auditor_name = sc.next();

            System.out.print("Enter Password: ");
            String auditor_code = sc.next();

            PreparedStatement ps = con
                    .prepareStatement(
                            "SELECT * FROM auditors WHERE tenant_id=? and auditor_name=? and auditor_code=? AND exit_date IS NULL");
            ps.setInt(1, tenant_id);
            ps.setString(2, auditor_name);
            ps.setString(3, auditor_code);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println(" Access allowed");

            } else {
                System.out.println(" Access denied (Wrong details OR HR exited) ");
                a = 2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
