<%
    Integer uid = (Integer) session.getAttribute("userId");
    String role = (String) session.getAttribute("role");

    if (uid == null || role == null || !role.equalsIgnoreCase("ADMIN")) {
        response.sendRedirect("login.jsp");
        return;
    }

    String username = (String) session.getAttribute("username");
    if (username == null) username = "Admin";
%>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

    <title>Admin Dashboard</title>

   
</head>

<body>

<!-- 🔹 NAVBAR -->
<div class="navbar">
    <div class="logo">Campus Navigation - Admin</div>

    <div class="welcome-center">WELCOME</div>

    <a class="logout" href="<%=request.getContextPath()%>/logout">Logout</a>
</div>

<!-- 🔹 MAIN CONTENT -->
<div class="container">

    <div class="header-card glass-box">
        <h2>Admin Dashboard</h2>
        <p>Manage campus locations, roads, traffic network, and user activities from here.</p>
    </div>

    <div class="cards">

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/add-location.jsp'">
            <h3>Add Locations</h3>
            <p>Create new campus places like Library, CSE Block, Canteen, Hostel, etc.</p>
        </div>

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/add-road.jsp'">
            <h3>Add Roads</h3>
            <p>Connect locations with distance/weight to build the campus road network.</p>
        </div>

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/traffic-network.jsp'">
            <h3>Traffic Network</h3>
            <p>View all campus connections and analyze shortest route possibilities.</p>
        </div>

        <div class="card glass-box" onclick="window.location.href='<%=request.getContextPath()%>/user-activity.jsp'">
            <h3>User Activity</h3>
            <p>Track route searches, recent navigation history, and user interactions.</p>
        </div>

    </div>

    <div class="footer">
        Campus Navigation System • Admin Panel
    </div>

</div>

</body>
</html>
