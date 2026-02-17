<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style2.css">

    <title>Smart Traffic Routing</title>

</head>

<body>
<div class="form-container">
    <h2> Smart Campus Route Finder</h2>

    <form action="route" method="post">
        <input type="text" name="source" placeholder="Enter Starting Point" required />
        <input type="text" name="destination" placeholder="Enter Destination" required />
        <button type="submit">Find Shortest Route</button>
    </form>

</div>
</body>
</html>
