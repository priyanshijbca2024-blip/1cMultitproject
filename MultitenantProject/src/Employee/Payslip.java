package Employee;

import Main.CreateConnection;
import java.sql.*;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.sql.*;

public class Payslip {
    public static void showPayslip() throws Exception {
        // public static void main(String[] args) throws Exception {

        Connection con = CreateConnection.getConnection();
        Scanner sc = new Scanner(System.in);
        try {

            System.out.println(" Enter tenant Id ");
            int tenant_id = sc.nextInt();

            System.out.println(" Enter Employee Id ");
            int emp_id = sc.nextInt();

            System.out.println(" Enter Month ");
            String month = sc.next();

            YearMonth ym = YearMonth.parse(month);
            String Month = ym.format(DateTimeFormatter.ofPattern("yyyy-MM"));

            PreparedStatement ps = con.prepareStatement(
                    "SELECT gross_pay, total_deductions, net_pay " +
                            "FROM payroll_details pd " +
                            "JOIN payroll_runs pr ON pd.payroll_id = pr.payroll_id " +
                            "WHERE pd.tenant_id=? AND pd.emp_id=? AND pr.month=?");
            ps.setInt(1, tenant_id);
            ps.setInt(2, emp_id);
            ps.setString(3, month);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("--- PAYSLIP ---");
                System.out.println("Tenant ID : " + tenant_id);
                System.out.println("Employee ID : " + emp_id);
                System.out.println("Month       : " + Month);
                System.out.println("Gross Pay   : " + rs.getDouble("gross_pay"));
                System.out.println("Deductions  : " + rs.getDouble("total_deductions"));
                System.out.println("Net Pay     : " + rs.getDouble("net_pay"));
                System.out.println("----------------");
            } else {
                System.out.println("Payslip not available!");
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}
