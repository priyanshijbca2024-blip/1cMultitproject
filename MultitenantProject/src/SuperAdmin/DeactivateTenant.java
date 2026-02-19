package SuperAdmin;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class DeactivateTenant {
    public static void DeActiveTenant() throws Exception {
        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        // ================= De-Activate Tenant =================

        System.out.println(" which Tenant you want to Deactivate :");
        ViewTenant.Viewtenant();

        try {
            System.out.println("Enter tenant Id : ");
            int tenant_id = sc.nextInt();

            PreparedStatement pd = con
                    .prepareStatement("update  tenants_table  set status='InActive' where tenant_id=?");
            pd.setInt(1, tenant_id);

            pd.executeUpdate();
            System.out.println(" Tenant DeActivate successfully");
            System.out.println();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}