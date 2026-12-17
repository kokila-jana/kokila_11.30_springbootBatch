<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="JavaBean" class="morning.JavaBean" scope="session" />
<jsp:setProperty name="JavaBean" property="name" value="kokila" />
<jsp:setProperty name="JavaBean" property="age" value="27" />
<h1>Name:  <jsp:getProperty property="name" name="JavaBean"/></h1>
<h1> Age: <jsp:getProperty property="age" name="JavaBean"/></h1>




</body>
</html>