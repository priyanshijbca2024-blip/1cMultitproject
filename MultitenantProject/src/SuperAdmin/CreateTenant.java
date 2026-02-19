package SuperAdmin;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class CreateTenant {

    public static void createTenant() throws Exception {
        // public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        System.out.println(" Already exist :");

        ViewTenant.Viewtenant();

        // ================= Create Tenant =================

        try {
            System.out.println("Tenant Id : ");
            int tenant_id = sc.nextInt();

            System.out.println("Tenant name : ");
            String tenant_name = sc.next();

            System.out.println("Status (Active/Inactive) ");
            String status = sc.next();

            PreparedStatement pi = con.prepareStatement("insert into tenants_table values(?,?,?,Now())");

            pi.setInt(1, tenant_id);
            pi.setString(2, tenant_name);
            pi.setString(3, status);
            pi.executeUpdate();

            System.out.println(" tenant created successfully");
            System.out.println();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}