package Employee;

import java.util.Scanner;

public class Employee1 {
    public static void Emplist() throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println(" 1. Mark Attendance ");
            System.out.println(" 2. leave request sent ");
            System.out.println(" 3. payslip ");
            System.out.println(" 4. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                // ================= Mark Attendance =================
                case 1:
                    MarkAttendance.AttEmp();
                    break;
                case 2:
                    // ================= leave request sent =================
                    LeaveRequest.apply();
                    break;
                case 3:
                    // ================= payslip =================
                    Payslip.showPayslip();
                    break;

                case 4:
                    System.out.println(" close ");
                    run = false;
                    break;
            }
        }
    }
}