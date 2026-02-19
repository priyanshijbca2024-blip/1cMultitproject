package Manager;

import java.sql.*;
import java.util.*;
import Main.CreateConnection;

public class Approveleave {

    public static void approveleave() throws Exception {
        // public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT  emp_id, leave_type, from_date, to_date FROM leave_requests WHERE status='PENDING'");

        ResultSet rs = ps.executeQuery();

        System.out.println(" Pending Leave Requests:");
        while (rs.next()) {
            System.out.println(" | EmpID : " + rs.getInt("emp_id") +
                    " | Leave Type : " + rs.getString("leave_type") +
                    " | From " + rs.getDate("from_date") +
                    " | to " + rs.getDate("to_date"));
        }

        System.out.print("Enter Employee ID to update: ");
        int emp_id = sc.nextInt();

        System.out.print("APPROVED or REJECTED: ");
        String status = sc.next();

        PreparedStatement up = con.prepareStatement(
                "UPDATE leave_requests SET status=? WHERE emp_id=?");

        up.setString(1, status);
        up.setInt(2, emp_id);

        up.executeUpdate();
        System.out.println(" Leave Updated!");
    }
}
