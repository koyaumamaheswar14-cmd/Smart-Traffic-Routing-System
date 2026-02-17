<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Route Result</title>
    <style>
        body {
            font-family: Arial;
            background: #eef2f7;
            text-align: center;
            padding-top: 80px;
        }
        .box {
            background: white;
            padding: 30px;
            width: 400px;
            margin: auto;
            border-radius: 8px;
            box-shadow: 0 0 10px gray;
        }
        a {
            text-decoration: none;
            background: #0066ff;
            color: white;
            padding: 10px 20px;
            display: inline-block;
            margin-top: 20px;
            border-radius: 4px;
        }
        a:hover {
            background: #004bcc;
        }
    </style>
</head>

<body>
<div class="box">
    <h2>Shortest Route Found</h2>

    <h3>
        Distance:
        <span style="color:green;">
            ${sessionScope.distance}
        </span> units
    </h3>

    <a href="index.jsp">Find Another Route</a>
</div>
</body>
</html>
