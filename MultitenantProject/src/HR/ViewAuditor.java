package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

import Main.CreateConnection;

public class ViewAuditor {
    public static void AudView() throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM auditors");

        System.out.println(" All auditors Detail ");
        System.out.println("auditor_Id | tenant_Id | auditor_code | join_date  | exit_date");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            System.out.println(
                    rs.getInt("auditor_id") + "    |    " +
                            rs.getInt("tenant_id") + "    |   " +
                            rs.getString("auditor_code") + " | " +
                            rs.getDate("join_date") + " | " +
                            rs.getDate("exit_date"));

        }
        System.out.println();
    }
}
