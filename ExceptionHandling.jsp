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
        try
        {
        String s=request.getParameter("a");
        String s1=request.getParameter("b");
        int a=Integer.parseInt(s);
        int b=Integer.parseInt(s1);
        int c=a/b;
        out.print(c);
        }
        catch(Exception e)
        {
        	out.print(e);
        }
        finally
        {
        	out.print("hello");
        }
        %>



</body>
</html>