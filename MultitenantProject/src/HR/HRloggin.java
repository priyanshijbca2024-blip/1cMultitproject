package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class HRloggin {
    public static int role_choose;
    public static int a;

    public static void HRlogg() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {
            System.out.println(" Tenant ID: ");
            int tenant_id = sc.nextInt();

            System.out.print("Enter Username: ");
            String HR_name = sc.next();

            System.out.print("Enter Password: ");
            String HR_code = sc.next();

            PreparedStatement ps = con
                    .prepareStatement(
                            "SELECT * FROM HR WHERE tenant_id=? and HR_name=? and HR_code=? AND exit_date IS NULL");
            ps.setInt(1, tenant_id);
            ps.setString(2, HR_name);
            ps.setString(3, HR_code);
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
