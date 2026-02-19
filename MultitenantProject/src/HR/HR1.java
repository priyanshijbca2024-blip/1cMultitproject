package HR;

import java.util.Scanner;

import SuperAdmin.AddHr;
import SuperAdmin.ExitHR;
import SuperAdmin.ViewHR;

public class HR1 {
    // public static void main(String[] args) throws Exception {
    public static void hr1() throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println("--- HR Management ---");
            System.out.println(" 1.  Add Managers ");
            System.out.println(" 2.  Exit Managers ");
            System.out.println(" 3.  View Managers ");
            System.out.println("--- auditor Management ---");
            System.out.println(" 4.  Add auditor ");
            System.out.println(" 5.  Exit auditor ");
            System.out.println(" 6.  View auditor ");
            System.out.println(" 7. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                // ================= Add Manager =================
                case 1:
                    AddManager.addManager();

                    // ================= Exit Manager =================
                    break;

                case 2:
                    ExitManager.MExit();
                    break;
                // ================= View manager =================
                case 3:
                    ViewManager.MView();
                    break;

                // ================= Add auditor =================

                case 4:
                    AddAuditor.addAuditor();
                    break;

                // ================= Exit auditor ===============

                case 5:
                    ExitAuditor.Audexit();
                    break;

                // ================= View auditor =================
                case 6:
                    ViewAuditor.AudView();
                    break;

                case 7:
                    System.out.println(" close ");
                    run = false;
                    break;
            }
        }
    }
}
