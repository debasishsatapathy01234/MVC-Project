package com.emp.Servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.DAO.ViewEmpDAO;
import com.emp.bean.EmpBean;

@WebServlet("/view")
public class viewEmpServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		ArrayList<EmpBean> al=new ViewEmpDAO().retriveData();
		req.setAttribute("list", al);
		req.getRequestDispatcher("ViewEmployee.jsp").forward(req, resp);
	}

}
