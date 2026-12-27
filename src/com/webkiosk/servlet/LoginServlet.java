package com.webkiosk.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.webkiosk.dao.DBConnection;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try (Connection con = DBConnection.getConnection()) {

            if ("student".equals(role)) {
                String sql = "SELECT * FROM students WHERE roll_no = ? AND password = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    HttpSession session = request.getSession();
                    session.setAttribute("role", "student");
                    session.setAttribute("studentId", rs.getInt("id"));
                    session.setAttribute("name", rs.getString("name"));
                    response.sendRedirect("StudentDashboardServlet");
                } else {
                    request.setAttribute("error", "Invalid roll number or password");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                }

            } else if ("admin".equals(role)) {
                String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    HttpSession session = request.getSession();
                    session.setAttribute("role", "admin");
                    session.setAttribute("name", rs.getString("username"));
                    response.sendRedirect("AdminDashboardServlet");
                } else {
                    request.setAttribute("error", "Invalid admin credentials");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("error", "Please select a role");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            throw new ServletException("Database error during login", e);
        }
    }
}
