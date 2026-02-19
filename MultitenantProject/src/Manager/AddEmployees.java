package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class AddEmployees {

    public static int tenid;

    public static void AddEmp() throws Exception {

        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {
            // ================= show pending reqests =================
            PreparedStatement ps = con
                    .prepareStatement(
                            "SELECT reg_id,username, tenant_id FROM employee_registration WHERE status='PENDING'");
            ResultSet rs = ps.executeQuery();

            System.out.println(" Pending Employees:");
            System.out.println(" Reg ID | Username | Tenant ");
            while (rs.next()) {
                System.out.println("   " +
                        rs.getInt("reg_id") + "    |  " +
                        rs.getString("username") + "  |   " +
                        rs.getInt("tenant_id"));
            }

            // ================= start added process =================

            System.out.print("Enter Reg_ID to process: ");
            int reg_id = sc.nextInt();

            System.out.print("Approve (yes/no): ");
            sc.nextLine();
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("yes")) {

                System.out.println("Employee Code: ");
                String emp_code = sc.nextLine();

                PreparedStatement pemp = con.prepareStatement(
                        "SELECT username, tenant_id FROM employee_registration WHERE reg_id=?");
                pemp.setInt(1, reg_id);
                ResultSet s = pemp.executeQuery();

                String emp_name;
                int tenant_id;

                if (s.next()) {
                    emp_name = s.getString("username");
                    tenid = tenant_id = s.getInt("tenant_id");
                } else {
                    System.out.println("Invalid Reg ID");
                    return;
                }

                //// ================= assisgn manager =================

                int manager_id = ManagerAutoAssign.EmpAAssign();

                if (manager_id == -1) {
                    System.out.println(" No manager available (all have 10 employees)");
                    return;
                }
                PreparedStatement emp = con.prepareStatement(
                        "INSERT INTO employees (manager_id, tenant_id, emp_name, emp_code, join_date) VALUES (?, ?, ?, ?, NOW())");
                emp.setInt(1, manager_id);
                emp.setInt(2, tenant_id);
                emp.setString(3, emp_name);
                emp.setString(4, emp_code);
                emp.executeUpdate();

                // ================= show assiging manger =================

                PreparedStatement mp = con.prepareStatement(
                        "SELECT manager_name FROM managers WHERE manager_id=?");
                mp.setInt(1, manager_id);
                ResultSet mrs = mp.executeQuery();

                String manager_name = "";
                if (mrs.next()) {
                    manager_name = mrs.getString("manager_name");
                }
                System.out.println(" Employee Added under Manager : " + manager_name + " of Tenant " + tenant_id);

                // ================= update pending requests =================

                PreparedStatement up = con.prepareStatement(
                        "UPDATE employee_registration SET status='APPROVED' WHERE reg_id=?");
                up.setInt(1, reg_id);
                up.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}
