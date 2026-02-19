package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class AddEmpSalary {

    public static void addSalary() throws Exception {
        // public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {

            System.out.println(" Tenant ID: ");
            int tenant_id = sc.nextInt();

            PreparedStatement p = con
                    .prepareStatement(
                            "SELECT emp_id,emp_name  FROM employees WHERE tenant_id=?   AND exit_date IS NULL");
            p.setInt(1, tenant_id);
            ResultSet rs = p.executeQuery();

            System.out.println("Emp_Id | Emp_name ");

            while (rs.next()) {
                System.out.println(rs.getInt("emp_id") + "      |   " +
                        rs.getString("Emp_name") + "  |  ");
            }

            System.out.println(" Emp ID: ");
            int emp_id = sc.nextInt();

            System.out.println(" Emp Name : ");
            String emp_name = sc.next();

            System.out.println("Basic Salary: ");
            double basic = sc.nextDouble();

            System.out.println("House Rent Allowance : ");
            double hra = sc.nextDouble();

            System.out.println("Allowance: ");
            double allowance = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO salary_structure(tenant_id,emp_id,emp_name,effective_from,basic,hra,allowance) VALUES (?,?,?,Now(),?,?,?)");
            ps.setInt(1, tenant_id);
            ps.setInt(2, emp_id);
            ps.setString(3, emp_name);
            ps.setDouble(4, basic);
            ps.setDouble(5, hra);
            ps.setDouble(6, allowance);
            ps.executeUpdate();

            System.out.println(" Salary Structure Added ");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
