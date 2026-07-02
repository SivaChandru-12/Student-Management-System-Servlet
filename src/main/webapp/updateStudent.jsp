<html>

<head>
<title>Update Marks</title>
</head>

<body>

<h2>Update Student Marks</h2>

<form action="StudentServlet" method="post">

<input type="hidden" name="action" value="update">

Student ID :

<input type="text" name="studentId">

<br><br>

New Marks :

<input type="text" name="marks">

<br><br>

<input type="submit" value="Update">

</form>

<br>

<a href="index.jsp">Home</a>

</body>

</html>