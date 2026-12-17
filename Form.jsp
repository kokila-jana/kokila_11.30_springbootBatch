<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String Name=request.getParameter("name");
String Password=request.getParameter("pass");
String Email=request.getParameter("mail");
String Phone=request.getParameter("phone");
String Gender=request.getParameter("gender");
String a[]=request.getParameterValues("course");
for(String i:a)
{
	out.print(i);
}

%>
<h1>Name:<%=Name %></h1>
<h1>Password:<%=Password %></h1>
<h1>Email:<%=Email %></h1>
<h1>Phone:<%=Phone %></h1>
<h1>Gender:<%=Gender %></h1>
</body>
</html>