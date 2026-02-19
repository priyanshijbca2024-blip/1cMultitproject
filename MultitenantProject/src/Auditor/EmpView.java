package Auditor;


import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class EmpView {
    
    public static void EmpView() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM employees");

        System.out.println(" All Employees Detail ");
        System.out.println("emp_Id | tenant_Id | emp_code | join_date  | exit_date");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            System.out.println(
                    rs.getInt("emp_id") + "    |    " +
                            rs.getInt("tenant_id") + "    |   " +
                            rs.getString("emp_code") + " | " +
                            rs.getDate("join_date") + " | " +
                            rs.getDate("exit_date"));

        }
}
}
