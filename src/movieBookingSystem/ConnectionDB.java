package movieBookingSystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB 
{
	String driver ="oracle.jdbc.OracleDriver";
	String url ="jdbc:oracle:thin:@localhost:1521:Free";
	String user = "prasad";
	String pwd = "prasad";
	
	public Connection getCon()
	{
		Connection con =null;
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(url,user,pwd);
			System.out.println("Connection sucessfully!!");
			System.out.println("Auto-Commit :" +con.getAutoCommit());
			con.setAutoCommit(false);
			System.out.println("Auto-Commit :" +con.getAutoCommit());
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return con;
	}

}
