package Auditor;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class ViewAtt {
    public static void AttView() throws Exception {
        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("select*from attendance ");

        ResultSet r = ps.executeQuery();

        System.out.println("AttencanceID | Tenant ID | Employee Id |  work Date  | Status ");

        while (r.next()) {
            System.out.println("     " + r.getInt("attendance_id") + "       |    " +
                    r.getString("tenant_id") + "    |      " +
                    r.getString("emp_id") + "      |  " +
                    r.getDate("work_date") + " | " +
                    r.getString("status"));
        }
    }
}
