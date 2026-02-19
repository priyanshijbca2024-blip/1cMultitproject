package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class AddDeduction {

    public static void addDeduction() throws Exception {
        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {
            System.out.println(" Tenant ID: ");
            int tenant_id = sc.nextInt();

            System.out.print(" Employee ID: ");
            int emp_id = sc.nextInt();

            System.out.println(" Emp Name : ");
            String emp_name = sc.next();

            // provident fund

            System.out.print(" Deduction Type (PF/Tax): ");
            String deduction_type = sc.next();

            System.out.print(" Deduction Amount: ");
            double amount = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO deductions(tenant_id,emp_id,emp_name,deduction_type,amount) VALUES (?,?,?,?,?)");
            ps.setInt(1, tenant_id);
            ps.setInt(2, emp_id);
            ps.setString(3, emp_name);
            ps.setString(4, deduction_type);
            ps.setDouble(5, amount);
            ps.executeUpdate();

            System.out.println(" Deduction Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}