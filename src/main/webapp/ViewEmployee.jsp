<%@ page import="java.util.ArrayList,java.util.Iterator,com.emp.bean.EmpBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Employee</title>
</head>
<body>
    <center>
    <h1>
    <%
    ArrayList<EmpBean> al=(ArrayList<EmpBean>)request.getAttribute("list");

    if(al==null || al.size()==0)
    {
        out.println("Employee Data NOT found!!!");
    }
    else
    {
        Iterator<EmpBean> i=al.iterator();
        while(i.hasNext())
        {
            EmpBean eb=i.next();
            out.println(eb.getEmpId()+" "+eb.getEmpFname()+" "+eb.getEmpLname()+" "+eb.getEmpSal()+" "+eb.getEmpAddr()+"<br><br>");
        }
    }
    %>
    <a href="index.html">Home</a>
    </h1>
    
</body>
</html>