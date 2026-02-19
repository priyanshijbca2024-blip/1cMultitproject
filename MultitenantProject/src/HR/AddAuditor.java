package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class AddAuditor {

    public static void addAuditor() throws Exception {

        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        // ================= Add auditor =================

        System.out.print("Enter Tenant ID: ");
        int tenant_id = sc.nextInt();

        System.out.print("Auditor Name: ");
        String auditor_name = sc.next();

        System.out.print("Auditor Code: ");
        String auditor_code = sc.next();

        PreparedStatement ps = con
                .prepareStatement(
                        "insert into auditors(tenant_id,auditor_name,auditor_code,join_date) values (?,?,?,now())");

        ps.setInt(1, tenant_id);
        ps.setString(2, auditor_name);
        ps.setString(3, auditor_code);

        ps.executeUpdate();

        System.out.println(" auditor Added Successfully");
    }
}