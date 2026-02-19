package HR;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class AddManager {

    public static void addManager() throws Exception {

        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        // ================= Add managers =================

        System.out.print("Enter Tenant ID: ");
        int tenant_id = sc.nextInt();

        System.out.print("Manager Name: ");
        String manager_name = sc.next();

        System.out.print("Manager Code: ");
        String manager_code = sc.next();

        PreparedStatement ps = con
                .prepareStatement(
                        "insert into managers(tenant_id,manager_name,manager_code,join_date) values (?,?,?,now())");

        ps.setInt(1, tenant_id);
        ps.setString(2, manager_name);
        ps.setString(3, manager_code);

        ps.executeUpdate();

        System.out.println(" Manager Added Successfully");
    }
}