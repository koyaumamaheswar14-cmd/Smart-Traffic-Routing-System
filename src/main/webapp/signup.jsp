<h2>Create Account</h2>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style2.css">
<div class="form-container">
<form action="<%=request.getContextPath()%>/signup" method="post">

    <input type="text" name="username" placeholder="Username" required><br>

    <input type="email" name="email" placeholder="Email" required><br>

    <input type="password" name="password" placeholder="Password" required><br>

    <select name="role" required>
        <option value="">-- Select Role --</option>
        <option value="USER">User</option>
        <option value="ADMIN">Admin</option>
    </select><br>

    <button type="submit">Sign Up</button>
</form>

<a href="login.jsp">Already have an account?</a>
</div>