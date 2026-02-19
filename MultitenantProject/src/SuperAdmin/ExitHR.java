package SuperAdmin;

import Main.CreateConnection;
import java.sql.*;
import java.util.*;

public class ExitHR {

    public static void HRExit() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = CreateConnection.getConnection();

        try {
            System.out.println("HR ID: ");
            int HR_id = sc.nextInt();

            PreparedStatement pe = con
                    .prepareStatement("update HR set exit_date=now() where HR_id =? AND exit_date IS NULL");
            pe.setInt(1, HR_id);
            pe.executeUpdate();

            System.out.println("HR exited successfully!");
            System.out.println();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
