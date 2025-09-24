package ru.kpfu.itis.Kolodeznikova.server;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;

@WebServlet(name = "SignUp", urlPatterns = "/signup")
public class SignUpServlet extends HttpServlet {

    private static final HashMap<String, String> users = new HashMap<String, String>();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect("signup.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if (login == null || password == null || login.isEmpty() || password.isEmpty()) {
            resp.sendRedirect("signup.jsp?error=1");
            return;
        }

        if (users.containsKey(login)) {
            resp.sendRedirect("signup.jsp?error=2");
            return;
        }

        users.put(login, password);
        resp.sendRedirect("login");
    }

    public static boolean checkLoginAndPassword(String login, String password) {
        return password.equals(users.get(login));
    }
}
