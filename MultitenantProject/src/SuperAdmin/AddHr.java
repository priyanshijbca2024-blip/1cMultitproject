package SuperAdmin;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class AddHr {

    public static void addHR() throws Exception {

        // public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        // ================= Add HR =================

        System.out.print("Enter Tenant ID: ");
        int tenant_id = sc.nextInt();

        PreparedStatement p = con.prepareStatement(
                "SELECT HR_id FROM HR WHERE tenant_id=? AND exit_date IS NULL");
        p.setInt(1, tenant_id);
        ResultSet rs = p.executeQuery();

        if (rs.next()) {
            System.out.println("An active HR already exists for this company.");
            return;
        }

        System.out.print("HR Name: ");
        String HR_name = sc.next();

        System.out.print("HR Code: ");
        String HR_code = sc.next();

        PreparedStatement ps = con
                .prepareStatement(
                        "insert into HR(tenant_id,HR_name,HR_code,join_date) values (?,?,?,now())");

        ps.setInt(1, tenant_id);
        ps.setString(2, HR_name);
        ps.setString(3, HR_code);

        ps.executeUpdate();

        System.out.println(" HR Added Successfully");
    }
}
