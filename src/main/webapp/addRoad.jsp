<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style2.css">

<title>Add Road</title>

</head>

<body>
<div class="form-container">
<h2>Add Road</h2>

<form action="<%=request.getContextPath()%>/addRoad" method="post">
    <input name="source" placeholder="Source Location" required>
    <input name="destination" placeholder="Destination Location" required>
    <input name="distance" type="number" placeholder="Distance" required>
    <button>Add Road</button>
</form>

<a href="index.jsp">Back</a>
</div>
</body>
</html>
