<html>
<head>
<title>Find Student</title>
</head>
<body>

<h2>Find Student</h2>

<form action="StudentServlet" method="post">

<input type="hidden" name="action" value="find">

Student ID :
<input type="text" name="studentId">

<br><br>

<input type="submit" value="Find">

</form>

<br>

<a href="index.jsp">Back</a>

</body>
</html>