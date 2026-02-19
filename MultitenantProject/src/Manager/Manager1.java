package Manager;

import java.util.*;

public class Manager1 {
    // public static void main(String[] args) throws Exception {
    public static void Manager() throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println("--- Manager Management ---");
            System.out.println(" 1.  Add Employees ");
            System.out.println(" 2.  Exit Employees ");
            System.out.println(" 3.  View Employees ");
            System.out.println(" 4.  Add salary ");
            System.out.println(" 5.  Add Deduction ");
            System.out.println(" 6.  Employee Salary ");
            System.out.println(" 7.  Approve leave");
            System.out.println(" 8. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ================= Add Employees =================

                case 1:
                    AddEmployees.AddEmp();
                    break;

                // ================= Exit Employees ===============

                case 2:
                    ExitEmployee.EmpExit();
                    break;

                // ================= View Employees =================
                case 3:
                    ViewEmployee.EmpView();
                    break;

                // ================= Add salary =================

                case 4:
                    AddEmpSalary.addSalary();
                    break;

                // ================= Add Deduction =================
                case 5:
                    AddDeduction.addDeduction();

                    break;
                // ================= Employee Salary =================
                case 6:
                    EmpSalary.Emppay();
                    break;
                case 7:
                    // ================= Approve leave =================
                    Approveleave.approveleave();
                    break;

                case 8:
                    System.out.println(" HR close ");
                    run = false;
                    break;
            }
        }
    }
}
