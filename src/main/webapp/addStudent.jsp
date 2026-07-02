<html>
<head>
<title>Add Student</title>
</head>
<body>
<h2>Add Student</h2>
<form action="StudentServlet" method="post">
<input type="hidden" name="action" value="add">
Student Id:
<input type="text" name="studentId"><br><br>
Student Name:
<input type="text" name="studentName"><br><br>
Department:
<input type="text" name="department"><br><br>
Marks:
<input type="text" name="Marks"><br><br>
<input type="submit" value="Add Student">
</form>
<br>
<a href="index.jsp">Back</a>
</body>
</html>