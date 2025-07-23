
package travel.management.system;

import java.sql.*;

public class Conn
{
    Connection c;
    Statement s;
    Conn()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/TravelManagementSystem";
            String username = "root";
            String password = "7416829732";
            c = DriverManager.getConnection(url, username, password);
            s = c.createStatement();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
