package com.emp.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnect 
{
	private static Connection con=null;
	private DBconnect() {}
	
	static
	{
		try
		{
			Class.forName(DBinfo.driver);
			con=DriverManager.getConnection(DBinfo.url,DBinfo.uname,DBinfo.pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public static Connection getCon()
	{
		return con;
	}
}
