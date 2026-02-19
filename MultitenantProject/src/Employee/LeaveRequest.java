package Employee;

import java.sql.*;
import java.util.*;
import Main.CreateConnection;

public class LeaveRequest {
    // public static void main(String[] args) throws Exception {
    public static void apply() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        System.out.println(" Tenant ID: ");
        int tenant_id = sc.nextInt();

        System.out.println(" Emp ID: ");
        int emp_id = sc.nextInt();

        System.out.println(" Emp Name : ");
        String emp_name = sc.next();

        System.out.print("Leave Type (SICK/CASUAL/etc): ");
        String leave_type = sc.next();

        System.out.print("To Date (YYYY-MM-DD): ");
        String to_date = sc.next();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO leave_requests(tenant_id,emp_id,emp_name, leave_type, from_date, to_date, status) VALUES (?,?,?,?,Now(),?,'PENDING')");

        ps.setInt(1, tenant_id);
        ps.setInt(2, emp_id);
        ps.setString(3, emp_name);
        ps.setString(4, leave_type);
        ps.setDate(5, java.sql.Date.valueOf(to_date));
        ps.executeUpdate();
        System.out.println(" Leave Request Sent to Manager ");

    }
}