package SuperAdmin;

import java.util.*;
import java.sql.*;
import Main.CreateConnection;
import Manager.AddEmployees;
import Manager.ExitEmployee;
import Manager.ViewEmployee;

public class SuperAdmin1 {
    public static void Tenantlist() throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {

            System.out.println("--- Tenant Management ---");
            System.out.println(" 1. View Tenants ");
            System.out.println(" 2. Create Tenant ");
            System.out.println(" 3. Deactivate Tenant ");
            System.out.println("--- HR Management ---");
            System.out.println(" 4.  Add HR ");
            System.out.println(" 5.  Exit HR ");
            System.out.println(" 6. View HR ");
            System.out.println(" 7. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ================= View Tenant =================
                case 1:
                    ViewTenant.Viewtenant();
                    break;

                // ================= Create Tenant =================

                case 2:
                    CreateTenant.createTenant();
                    break;

                // ================= De-Activate Tenant =================

                case 3:
                    DeactivateTenant.DeActiveTenant();
                    break;

                // ================= Add HR =================

                case 4:
                    AddHr.addHR();
                    break;

                // ================= Exit HR ===============

                case 5:
                    ExitHR.HRExit();
                    break;

                // ================= View HR =================
                case 6:
                    ViewHR.HRView();
                    break;

                case 7:
                    System.out.println("  close ");
                    run = false;
                    break;
            }
        }
    }
}