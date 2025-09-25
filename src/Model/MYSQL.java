
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author User
 */
public class MYSQL {

    private static Connection c;
    private static final String username = "root";
    private static final String password = "";
    private static final String database = "attendance_system";

    public static Statement createConnection() throws Exception {

        if (c == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + database, username, password);
        }

        Statement s = c.createStatement();
        return s;

    }

    public static void iud(String query) {
        try {

            createConnection().executeUpdate(query);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static ResultSet search(String query) throws Exception {

        ResultSet r = createConnection().executeQuery(query);

        return r;

    }

    public static Object c() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
