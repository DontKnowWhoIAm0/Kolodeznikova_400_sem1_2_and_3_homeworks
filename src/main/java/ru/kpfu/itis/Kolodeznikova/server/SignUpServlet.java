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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        resp.sendRedirect("signup.ftl");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if (login == null || password == null || login.isEmpty() || password.isEmpty()) {
            req.setAttribute("error", "1");
            req.getRequestDispatcher("signup.ftl").forward(req, resp);
            return;
        }

        if (users.containsKey(login)) {
            req.setAttribute("error", "2");
            req.getRequestDispatcher("signup.ftl").forward(req, resp);
            return;
        }

        users.put(login, password);
        resp.sendRedirect("login.ftl");
    }

    public static boolean checkLoginAndPassword(String login, String password) {
        return password.equals(users.get(login));
    }
}
