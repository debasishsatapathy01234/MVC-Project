package com.emp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.emp.bean.EmpBean;

public class ViewEmpDAO
{
	public ArrayList<EmpBean> al=new ArrayList<EmpBean>();

	public ArrayList<EmpBean> retriveData()
	{
		try
		{
			Connection con=DBconnect.getCon();
			PreparedStatement pstmt=con.prepareStatement("select * from employee");
			ResultSet rs=pstmt.executeQuery();

			while(rs.next())
			{
				EmpBean eb=new EmpBean();

				eb.setEmpId(rs.getString(1));
				eb.setEmpFname(rs.getString(2));
				eb.setEmpLname(rs.getString(3));
				eb.setEmpSal(rs.getString(4));
				eb.setEmpAddr(rs.getString(5));

				al.add(eb);

				System.out.println(eb.getEmpId()+" | "
						+eb.getEmpFname()+" | "
						+eb.getEmpLname()+" | "
						+eb.getEmpSal()+" | "
						+eb.getEmpAddr());
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}
}