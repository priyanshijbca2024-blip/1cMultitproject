package SuperAdmin;

import java.util.*;
import java.sql.*;
import Main.CreateConnection;

public class ViewTenant {

     public static void Viewtenant() throws Exception {
    //public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("select*from tenants_table");
        ResultSet rs = ps.executeQuery();

        System.out.println("Tenant_Id | tenant_name | status | created_at");

        while (rs.next()) {
            System.out.println(rs.getInt("tenant_Id") + "       |   " +
                    rs.getString("tenant_name") + "  |  " +
                    rs.getString("status") + " | " +
                    rs.getDate("created_at"));
        }
        System.out.println();

    }

}
