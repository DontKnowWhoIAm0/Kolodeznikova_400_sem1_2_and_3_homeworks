<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Sign Up page</title>
    </head>

    <body>
    <%
        String error = request.getParameter("error");
        if ("1".equals(error)) {
    %>
    <p>Blank login or password</p>
    <%
    } else if ("2".equals(error)) {
    %>
    <p>Such login already exists</p>
    <%
        }
    %>
    <form method="post" action="signup">
        Login:
        <input type="text" name="login" placeholder="type your login here">
        <br>
        Password:
        <input type="password" name="password" placeholder="create password">
        <br>
        <input type="submit" value="Sign Up">
    </form>

    </body>
</html>