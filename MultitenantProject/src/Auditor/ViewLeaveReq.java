package Auditor;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class ViewLeaveReq {
    public static void LeaveReq() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("select*from leave_requests ");

        ResultSet r = ps.executeQuery();

        System.out.println("LeaveID | EmpID | Type |    From    |     To     | Status ");

        while (r.next()) {
            System.out.println(r.getInt("leave_id") + "     |  " +
                    r.getLong("emp_id") + "  |  " +
                    r.getString("leave_type") + "  | " +
                    r.getDate("from_date") + " | " +
                    r.getDate("to_date") + " | " +
                    r.getString("status"));
        }
    }
}
