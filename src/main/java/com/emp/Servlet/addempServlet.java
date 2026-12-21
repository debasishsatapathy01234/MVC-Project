package com.emp.Servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.DAO.addEmpDao;
import com.emp.bean.EmpBean;

@WebServlet("/aes")
public class addempServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException
    {
        EmpBean bean=new EmpBean();
        bean.setEmpId(req.getParameter("eid"));
        bean.setEmpFname(req.getParameter("efname"));
        bean.setEmpLname(req.getParameter("elname"));
        bean.setEmpSal(req.getParameter("esal"));
        bean.setEmpAddr(req.getParameter("eaddr"));

        int rowCount=new addEmpDao().insertData(bean);

        res.setContentType("text/html");
        PrintWriter pw=res.getWriter();

        if(rowCount==1)
        {
            pw.println("<h2>Employee data inserted successfully</h2>");
            IO.println("Data Inserted Successfully.");
        }
        else if(rowCount==0)
        {
        	throw new RuntimeException("Data Not Inserted...");
        }
        else
        {
            pw.println("<h2>Insertion failed</h2>");
        }
        pw.println("<a href='index.html'>Home</a>");
    }
}