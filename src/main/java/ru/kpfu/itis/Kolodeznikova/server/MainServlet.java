package ru.kpfu.itis.Kolodeznikova.server;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "Main Page", urlPatterns = "/main")
public class MainServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.ftl");
            return;
        }

        String user = (String) session.getAttribute("user");

        String cookieUser = "";
        if (req.getCookies() != null) {
            for (Cookie cookie : req.getCookies()) {
                if ("user".equals(cookie.getName())) {
                    cookieUser = cookie.getValue();
                }
            }
        }

        req.setAttribute("user", user);
        req.setAttribute("cookieUser", cookieUser);
        req.setAttribute("sessionId", session.getId());

        req.getRequestDispatcher("index.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }
}
