package com.emp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.emp.bean.EmpBean;

public class addEmpDao
{
    public int insertData(EmpBean eb)
    {
        int rowCount=0;
        try
        {
            Connection con=DBconnect.getCon();
            PreparedStatement pstmt=con.prepareStatement("insert into employee values(?,?,?,?,?)");
            pstmt.setString(1, eb.getEmpId());
            pstmt.setString(2, eb.getEmpFname());
            pstmt.setString(3, eb.getEmpLname());
            pstmt.setInt(4, Integer.parseInt(eb.getEmpSal()));
            pstmt.setString(5, eb.getEmpAddr());

            rowCount=pstmt.executeUpdate();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return rowCount;
    }
}