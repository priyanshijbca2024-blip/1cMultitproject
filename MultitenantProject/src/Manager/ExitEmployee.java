package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class ExitEmployee {
    public static void EmpExit() throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM employees where exit_date is null");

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

        try {
            System.out.println("Employee ID: ");
            int emp_id = sc.nextInt();

            PreparedStatement pe = con
                    .prepareStatement("update employees set exit_date=now() where emp_id =? ");

            pe.setInt(1, emp_id);
            pe.executeUpdate();

            System.out.println("Employee exited successfully!");
            System.out.println();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
