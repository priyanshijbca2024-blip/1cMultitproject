package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class ViewEmployee {
    public static void EmpView() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM employees");

        System.out.println(" All Employees Detail ");
        System.out.println("emp_Id | Manager_Id | tenant_Id | emp_code | join_date  | exit_date");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            System.out.println(
                    rs.getInt("emp_id") + "    |    " +
                            rs.getInt("manager_id") + "  |  " +
                            rs.getInt("tenant_id") + "    |   " +
                            rs.getString("emp_code") + " | " +
                            rs.getDate("join_date") + " | " +
                            rs.getDate("exit_date"));

        }
        System.out.println();
    }

}