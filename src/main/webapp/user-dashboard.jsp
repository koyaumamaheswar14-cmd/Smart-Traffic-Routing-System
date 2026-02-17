<%
    Integer uid = (Integer) session.getAttribute("userId");
    if (uid == null) {
        response.sendRedirect("login.jsp");
        return;
    }

   
    String username = (String) session.getAttribute("username");
    if(username == null) username = "User";

%>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

    <title>User Dashboard</title>

    
</head>

<body>

<!-- 🔹 NAVBAR -->
<div class="navbar">
    <div class="logo">Smart Navigation</div>

    <div class="nav-links">
        <a href="<%=request.getContextPath()%>/user-dashboard.jsp">Dashboard</a>
        <a href="<%=request.getContextPath()%>/shortest-path.jsp">Shortest Path</a>
        <a href="<%=request.getContextPath()%>/view-map.jsp">View Map</a>
        <a href="<%=request.getContextPath()%>/previous-routes.jsp">Routes</a>
        <a class="logout" href="<%=request.getContextPath()%>/logout">Logout</a>
    </div>
</div>

<!-- 🔹 MAIN CONTENT -->
<div class="container">

    <div class="welcome-box glass-box">
<h2>Welcome, <%= username %></h2>
        <p>Select an option below to explore navigation features.</p>
    </div>

    <div class="cards">

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/shortest-path.jsp'">
            <h3>Find Shortest Path</h3>
            <p>Get the best route suggestion based on distance and traffic conditions.</p>
        </div>

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/view-map.jsp'">
            <h3>View Map</h3>
            <p>Explore locations, roads, and navigation points visually.</p>
        </div>

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/previous-routes.jsp'">
            <h3>Previous Routes</h3>
            <p>See your saved and recently searched routes anytime.</p>
        </div>

    </div>

    <div class="footer">
        Smart Navigation System • User Dashboard
    </div>

</div>

</body>
</html>
