package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

import Main.CreateConnection;

public class ExitManager {

    public static void MExit() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM managers where exit_date is null");

        System.out.println(" All Manager Detail ");
        System.out.println("manager_Id | tenant_Id | manager_code | join_date  | exit_date");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            System.out.println(
                    rs.getInt("manager_id") + "    |    " +
                            rs.getInt("tenant_id") + "    |   " +
                            rs.getString("manager_code") + " | " +
                            rs.getDate("join_date") + " | " +
                            rs.getDate("exit_date"));

        }

        try {
            System.out.println("Manager ID: ");
            int manager_id = sc.nextInt();

            PreparedStatement pe = con.prepareStatement("update managers set exit_date=now() where manager_id =? ");

            pe.setInt(1, manager_id);
            pe.executeUpdate();

            System.out.println("Manager exited successfully!");
            System.out.println();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
