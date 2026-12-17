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
/*String s=request.getParameter("kk");
out.print("Welcome "+s);*/

/*session.setAttribute("User name","Kokila");
String name=(String)session.getAttribute("User name");
out.print(name);*/

/* application.setAttribute("College", "AVs");
String name=(String)application.getAttribute("College");
out.print(name);
*/

String s=config.getServletName();
out.print(s);


%>

</body>
</html>