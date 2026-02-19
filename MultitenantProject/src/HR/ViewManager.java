package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

import Main.CreateConnection;

public class ViewManager {
    public static void MView() throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM managers");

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

    }
}
