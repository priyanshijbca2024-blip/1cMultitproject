package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

import Main.CreateConnection;

public class ExitAuditor {

    public static void Audexit() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM auditors where exit_date is null ");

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

        try {
            System.out.println("Auditor ID: ");
            int auditor_id = sc.nextInt();

            PreparedStatement pe = con.prepareStatement("update auditors set exit_date=now() where auditor_id =? ");

            pe.setInt(1, auditor_id);
            pe.executeUpdate();

            System.out.println("auditor exited successfully!");
            System.out.println();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
