package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class Managerlogg {
    public static int role_choose;
    public static int a;

    public static void Managerloggin() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {

            System.out.println(" Tenant ID: ");
            int tenant_id = sc.nextInt();

            System.out.print("Enter Username: ");
            String manager_name = sc.next();

            System.out.print("Enter Password: ");
            String manager_code = sc.next();

            PreparedStatement ps = con
                    .prepareStatement(
                            "SELECT * FROM managers WHERE tenant_id=? and manager_name=? and manager_code=? AND exit_date IS NULL");
            ps.setInt(1, tenant_id);
            ps.setString(2, manager_name);
            ps.setString(3, manager_code);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println(" Access allowed");
                Manager1.Manager();

            } else {
                System.out.println(" Access denied");
                a = 2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}