package SuperAdmin;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

import Main.CreateConnection;

public class ViewHR {

    public static void HRView() throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM HR ");

        System.out.println(" All HR Detail ");
        System.out.println("HR_Id | tenant_Id | HR_code | join_date  | exit_date");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            System.out.println(
                    rs.getInt("HR_id") + "    |    " +
                            rs.getInt("HR_id") + "    |   " +
                            rs.getString("HR_code") + " | " +
                            rs.getDate("join_date") + " | " +
                            rs.getDate("exit_date"));

        }
        System.out.println();
    }
}
