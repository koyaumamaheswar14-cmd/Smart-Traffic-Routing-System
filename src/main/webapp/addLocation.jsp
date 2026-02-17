<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style2.css">

<title>Add Location</title>

</head>

<body>
<div class="form-container">
<h2>Add New Location</h2>

<form action="<%=request.getContextPath()%>/addLocation" method="post">
    <input type="text" name="name" placeholder="Enter Location Name" required>
    <button type="submit">Add Location</button>
</form>

<a href="index.jsp">Back</a>
</div>
</body>
</html>
