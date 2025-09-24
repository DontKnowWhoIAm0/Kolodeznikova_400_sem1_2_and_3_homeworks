<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Login page</title>
    </head>
    <body>
        <%
            String error = request.getParameter("error");
            if ("1".equals(error)) {
        %>
        <p>Invalid username or password.</p>
        <%
            }
        %>
        <form method="post" action="login">
            Login:
            <input type="text" name="login" placeholder="type your login here">
            <br>
            Password:
            <input type="password" name="password" placeholder="type your password here">
            <br>
            <input type="submit" value="Log In">
        </form>
    </body>
</html>
