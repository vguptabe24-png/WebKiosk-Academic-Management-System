package com.webkiosk.servlet;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Blocks access to every page EXCEPT login.jsp and LoginServlet
 * unless the user already has a valid session (i.e. is logged in).
 */
@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String uri = request.getRequestURI();
        String ctx = request.getContextPath();

        boolean isPublic = uri.equals(ctx + "/login.jsp")
                || uri.equals(ctx + "/")
                || uri.equals(ctx + "/LoginServlet")
                || uri.endsWith(".css")
                || uri.endsWith(".js");

        HttpSession session = request.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("role") != null);

        if (isPublic || loggedIn) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect(ctx + "/login.jsp");
        }
    }
}
