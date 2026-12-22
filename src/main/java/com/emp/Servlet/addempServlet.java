package com.emp.Servlet;

import java.io.IOException;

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

        if(rowCount==1)
        {
            req.setAttribute("msg", "DATA INSERTED SUCCESSFULLY");
            System.out.println("Data Inserted Successfully.");
        }
        else
        {
            req.setAttribute("msg", "DATA NOT INSERTED");
            System.out.println("Data Not Inserted...");
        }

        req.getRequestDispatcher("AddEmp.jsp").forward(req, res);
    }
}