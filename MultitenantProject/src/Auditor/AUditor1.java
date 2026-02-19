package Auditor;

import java.util.*;

public class AUditor1 {
    public static void auditor() throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean run = true;
        while (run) {
            System.out.println("--- Auditor Management ---");
            System.out.println(" 1.  View Employees ");
            System.out.println(" 2.  View Attendance of Employees ");
            System.out.println(" 3.  View Leave Request of Employees");
            System.out.println(" 4. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ================= View Employees =================
                case 1:
                    EmpView.EmpView();
                    break;
                // ================= View Employees =================
                case 2:
                    ViewAtt.AttView();
                    break;
                // ================= View Employees =================
                case 3:
                    ViewLeaveReq.LeaveReq();
                    break;

                case 4:
                    System.out.println(" HR close ");
                    run = false;
                    break;

            }
        }
    }
}
