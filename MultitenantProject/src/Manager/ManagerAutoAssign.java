package Manager;

    import Main.CreateConnection;
    import java.sql.*;
    import java.util.*;

  public class ManagerAutoAssign {
      public static int EmpAAssign() throws Exception {
    
        // public static void main(String[] args) throws Exception {
    
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();
    
        // ================= Auto Assign employes to manager =================
    
        // System.out.print("Enter Tenant ID: ");
        int tenant_id = AddEmployees.tenid;
    
        PreparedStatement ps = con.prepareStatement(
            "select m.manager_id from managers m left join employees e on m.manager_id = e.manager_id where m.tenant_id=? and m.active=1 group by m.manager_id, m.manager_name having count(e.emp_id)<10 limit 1 ");
        ps.setInt(1, tenant_id);
        ResultSet rs = ps.executeQuery();
    
        if (rs.next()) {
          return rs.getInt(1);
        }
        return -1;
    
      }
    
    }
