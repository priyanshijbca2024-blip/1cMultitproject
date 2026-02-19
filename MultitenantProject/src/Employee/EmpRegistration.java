package Employee;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class EmpRegistration {
    public static String empname;
    public static int tenId;
    public static int empId;

    public static int role_choose;
    public static int a;

    public static void Emprigs() throws Exception {

        // public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();
        boolean run = true;
        while (run) {
            System.out.println("1. Login");
            System.out.println("2. Employee Register");
            System.out.println("3. Exit");
            System.out.println(" Enter choice ");
            int choice = sc.nextInt();

            // ================= LOGIN =================

            if (choice == 1) {
                try {
                    System.out.println(" Tenant ID: ");
                    int tenant_id = sc.nextInt();

                    System.out.print("Enter Username: ");
                    String emp_name = sc.next();

                    System.out.print("Enter Password: ");
                    String emp_code = sc.next();

                    PreparedStatement ps = con
                            .prepareStatement(
                                    "SELECT * FROM employees WHERE tenant_id=? and emp_name=? and emp_code=? AND exit_date IS NULL");
                    ps.setInt(1, tenant_id);
                    ps.setString(2, emp_name);
                    ps.setString(3, emp_code);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        System.out.println(" Access allowed");
                        empname = emp_name;
                        tenId = tenant_id;
                        empId = rs.getInt("emp_id");

                        Employee1.Emplist();
                    } else {
                        System.out.println(" Access denied (Wrong details OR employee exited) ");
                        a = 2;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            // ================= REGISTER =================
            else if (choice == 2) {
                System.out.println("=== Employee Registration ===");
                try {
                    System.out.print("Enter Username: ");
                    String username = sc.next();
                    // empname = username;

                    System.out.print("Enter Password: ");
                    String password = sc.next();

                    PreparedStatement ps = con
                            .prepareStatement("INSERT INTO users (role_id, username, password_hash) VALUES (?, ?, ?)");

                    ps.setInt(1, 4); // 4 = EMPLOYEE
                    ps.setString(2, username);
                    ps.setString(3, password);
                    ps.executeUpdate();

                    PreparedStatement pr = con.prepareStatement("select*from tenants_table WHERE status = 'Active'");
                    ResultSet rs = pr.executeQuery();

                    System.out.println("Tenant_Id | tenant_name ");
                    while (rs.next()) {
                        System.out.println(rs.getInt("tenant_Id") + "       |   " +
                                rs.getString("tenant_name") + "  |  ");
                    }

                    System.out.println(" Enter Tenant ID: ");
                    int tenantId = sc.nextInt();

                    PreparedStatement pq = con.prepareStatement(
                            "INSERT INTO employee_registration (username,password, tenant_id) VALUES (?,?,?)");
                    // users
                    pq.setString(1, username);
                    pq.setString(2, password);
                    pq.setInt(3, tenantId);
                    pq.executeUpdate();
                    System.out.println(" Registered successfully");
                    System.out.println(" Waiting for manager approval...");
                    break;

                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (choice == 3) {
                System.out.println("close");
                run = false;

            }

        }
    }
}
