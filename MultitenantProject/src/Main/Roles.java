package Main;

import java.sql.*;
import java.util.*;

import Employee.*;
import HR.*;
import Main.CreateConnection;
import Manager.*;
import SuperAdmin.*;
import Auditor.*;

public class Roles {
    public static int choose;
    public static boolean run = true;

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        while (run) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM roles");

            ResultSet rs = ps.executeQuery();

            System.out
                    .println("----------------------Multi-Tenant HR & Payroll Management System--------------------- ");

            System.out.println("Role ID |  Role Name");
            while (rs.next()) {
                System.out.println("  " +
                        rs.getLong("role_id") + "     | " +
                        rs.getString("role_name"));
            }
            System.out.println("  6     | Exit ");
            System.out.println(" Enter roll id ");
            int roleid = sc.nextInt();
            choose = roleid;

            switch (roleid) {
                case 1:
                    // Super Admin
                    Userlogg.User();
                    if (Userlogg.a == 2) {
                        break;
                    } else {
                        SuperAdmin1.Tenantlist();
                    }
                    break;

                case 2:
                    // HR
                    HRloggin.HRlogg();
                    if (HRloggin.a == 2) {
                        break;
                    } else {
                        HR1.hr1();
                    }
                    break;

                case 3:
                    // Manager
                    Managerlogg.Managerloggin();
                    if (Managerlogg.a == 2) {
                        break;
                    } else {
                        Manager1.Manager();
                    }
                    break;

                case 4:
                    // Employee
                    EmpRegistration.Emprigs();
                    break;
                case 5:
                    // Audittor
                    Auditorlogg.auditorlogg();
                    if (Auditorlogg.a == 2) {
                        break;
                    } else {
                        AUditor1.auditor();
                    }
                    break;

                case 6:
                    System.out.println(" close ");
                    run = false;
                    break;
            }
        }
    }
}