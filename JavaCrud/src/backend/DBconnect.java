package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnect
{
    protected Connection con;
    public DBconnect()
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","Subha@2004");
        }
        catch(ClassNotFoundException | SQLException e)
        {
            System.out.print("ERROR : "+e);
        }
    }

    public void dbclose(){
        try {
            this.con.close();
        }
        catch(SQLException e)
        {
            System.out.print("ERROR : "+e);
        }
    }
}
