package ru.kpfu.itis.Kolodeznikova.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = "/*", filterName = "Authentication")
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpSession session = ((HttpServletRequest) request).getSession(false);

        String uri = ((HttpServletRequest) request).getRequestURI();
        boolean isLogin = uri.endsWith("/login") || uri.endsWith("login.ftl");
        boolean isSignup = uri.endsWith("/signup") || uri.endsWith("signup.ftl");
        boolean isStatic = uri.contains("/css/") || uri.contains("/js/") || uri.contains("/img/");

        if (session == null && (!((HttpServletRequest) request).getRequestURI().contains("login"))) {
            ((HttpServletResponse) response).sendRedirect("login");
        } else {
            chain.doFilter(request, response);
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}