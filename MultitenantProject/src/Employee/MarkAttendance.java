package Employee;

import java.sql.*;
import java.util.*;

import Main.CreateConnection;

public class MarkAttendance {

    public static void AttEmp() throws Exception {
        // public static void main(String[] args) throws Exception {

        // ================= Mark Attendance =================

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        int tenant_id = EmpRegistration.tenId;
        int emp_id = EmpRegistration.empId;

        System.out.println(" -----Mark your attendance-----");

        System.out.print("Status (PRESENT/ABSENT): ");
        String status = sc.next();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance (tenant_id,emp_id,work_date,status) VALUES (?,?,Now(),?)");

        ps.setInt(1, tenant_id);
        ps.setInt(2, emp_id);
        ps.setString(3, status);

        ps.executeUpdate();
        System.out.println(" --Marked Attendance-- ");
    }
}
