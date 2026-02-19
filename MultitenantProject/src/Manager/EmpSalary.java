
package Manager;

import Main.CreateConnection;
import java.sql.*;
import java.time.*;
import java.util.*;

public class EmpSalary {

        public static void Emppay() throws Exception {

                Scanner sc = new Scanner(System.in);
                Connection con = CreateConnection.getConnection();
                con.setAutoCommit(false); // transaction

                try {
                        System.out.print("Tenant ID: ");
                        int tenantId = sc.nextInt();

                        System.out.print("Month (YYYY-MM): ");
                        String month = sc.next();

                        YearMonth ym = YearMonth.parse(month);

                        // ================= Payroll Run =================
                        PreparedStatement runPs = con.prepareStatement(
                                        "INSERT INTO payroll_runs (tenant_id, month, run_date, status) VALUES (?, ?,NOW(), 'COMPLETED')",
                                        Statement.RETURN_GENERATED_KEYS);
                        runPs.setInt(1, tenantId);
                        runPs.setString(2, month);
                        runPs.executeUpdate();

                        ResultSet runRs = runPs.getGeneratedKeys();
                        runRs.next();
                        int payrollId = runRs.getInt(1);

                        // ================= Employees =================
                        PreparedStatement empPs = con.prepareStatement(
                                        "SELECT emp_id, emp_name FROM employees WHERE tenant_id=? AND exit_date IS NULL");
                        empPs.setInt(1, tenantId);
                        ResultSet empRs = empPs.executeQuery();

                        while (empRs.next()) {
                                int empId = empRs.getInt("emp_id");
                                String empName = empRs.getString("emp_name");

                                // ================= Salary =================
                                PreparedStatement salPs = con.prepareStatement(
                                                "SELECT basic, hra, allowance FROM salary_structure " +
                                                                "WHERE tenant_id=? AND emp_id=? " +
                                                                "ORDER BY effective_from DESC LIMIT 1");
                                salPs.setInt(1, tenantId);
                                salPs.setInt(2, empId);

                                ResultSet salRs = salPs.executeQuery();
                                if (!salRs.next())
                                        continue;

                                double monthlySalary = salRs.getDouble("basic") +
                                                salRs.getDouble("hra") +
                                                salRs.getDouble("allowance");

                                // ================= Working Days =================
                                int workingDays = 0;
                                for (int d = 1; d <= ym.lengthOfMonth(); d++) {
                                        DayOfWeek day = LocalDate.of(ym.getYear(), ym.getMonth(), d).getDayOfWeek();
                                        if (day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY)
                                                workingDays++;
                                }

                                // ================= Attendance =================
                                PreparedStatement attPs = con.prepareStatement(
                                                "SELECT COUNT(*) FROM attendance WHERE tenant_id=? AND emp_id=? " +
                                                                "AND status='PRESENT' AND MONTH(work_date)=? AND YEAR(work_date)=?");
                                attPs.setInt(1, tenantId);
                                attPs.setInt(2, empId);
                                attPs.setInt(3, ym.getMonthValue());
                                attPs.setInt(4, ym.getYear());

                                ResultSet attRs = attPs.executeQuery();
                                attRs.next();
                                int presentDays = attRs.getInt(1);

                                // ================= Leaves =================
                                PreparedStatement leavePs = con.prepareStatement(
                                                "SELECT IFNULL(SUM(DATEDIFF(LEAST(to_date, ?), GREATEST(from_date, ?)) + 1),0) "
                                                                +
                                                                "FROM leave_requests WHERE tenant_id=? AND emp_id=? AND status='APPROVED' "
                                                                +
                                                                "AND to_date >= ? AND from_date <= ?");
                                leavePs.setDate(1, java.sql.Date.valueOf(ym.atEndOfMonth()));
                                leavePs.setDate(2, java.sql.Date.valueOf(ym.atDay(1)));
                                leavePs.setInt(3, tenantId);
                                leavePs.setInt(4, empId);
                                leavePs.setDate(5, java.sql.Date.valueOf(ym.atDay(1)));
                                leavePs.setDate(6, java.sql.Date.valueOf(ym.atEndOfMonth()));

                                ResultSet leaveRs = leavePs.executeQuery();
                                leaveRs.next();
                                int leaveDays = leaveRs.getInt(1);

                                int paidDays = presentDays + leaveDays;
                                double grossPay = (monthlySalary / workingDays) * paidDays;

                                // ================= Deductions =================
                                PreparedStatement dedPs = con.prepareStatement(
                                                "SELECT IFNULL(SUM(amount),0) FROM deductions WHERE tenant_id=? AND emp_id=?");
                                dedPs.setInt(1, tenantId);
                                dedPs.setInt(2, empId);

                                ResultSet dedRs = dedPs.executeQuery();
                                dedRs.next();
                                double totalDeduction = dedRs.getDouble(1);

                                double netPay = grossPay - totalDeduction;

                                // ================= Insert Payroll =================
                                PreparedStatement insPs = con.prepareStatement(
                                                "INSERT INTO payroll_details " +
                                                                "(payroll_id, tenant_id, emp_id, emp_name, gross_pay, total_deductions, net_pay) "
                                                                +
                                                                "VALUES (?,?,?,?,?,?,?)");
                                insPs.setInt(1, payrollId);
                                insPs.setInt(2, tenantId);
                                insPs.setInt(3, empId);
                                insPs.setString(4, empName);
                                insPs.setDouble(5, grossPay);
                                insPs.setDouble(6, totalDeduction);
                                insPs.setDouble(7, netPay);
                                insPs.executeUpdate();
                        }

                        con.commit();
                        System.out.println(" Payroll Generated Successfully");

                } catch (Exception e) {
                        con.rollback();
                        e.printStackTrace();
                }
        }
}