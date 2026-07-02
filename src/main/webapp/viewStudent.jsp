<%@ page import="com.student.bean.Student" %>

<html>

<head>
<title>View Student</title>
</head>

<body>

<%
Student student=(Student)request.getAttribute("student");
%>

<h2>Student Details</h2>

Student ID :
<%=student.getStudentId()%>

<br><br>

Student Name :
<%=student.getStudentName()%>

<br><br>

Department :
<%=student.getDepartment()%>

<br><br>

Marks :
<%=student.getMarks()%>

<br><br>

<a href="index.jsp">Home</a>

</body>

</html>