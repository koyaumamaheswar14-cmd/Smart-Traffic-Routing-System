<h2>Login</h2>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style2.css">
<div class="form-container">
 <h2>Create Account</h2>
<form action="<%=request.getContextPath()%>/signin" method="post">
    <input type="email" name="email" placeholder="Email" required><br>
    <input type="password" name="password" placeholder="Password" required><br>
    <button type="submit">Login</button>
</form>

<a href="signup.jsp">Create new account</a>
</div>
