package com.webkiosk.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.webkiosk.dao.DBConnection;

@WebServlet("/MarkAttendanceServlet")
public class MarkAttendanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT id, name, roll_no FROM students");
            ResultSet rs = ps.executeQuery();
            List<String[]> studentList = new ArrayList<>();
            while (rs.next()) {
                studentList.add(new String[] {
                        String.valueOf(rs.getInt("id")),
                        rs.getString("name"),
                        rs.getString("roll_no")
                });
            }
            request.setAttribute("studentList", studentList);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }

        request.getRequestDispatcher("markAttendance.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        String subject = request.getParameter("subject");
        int present = Integer.parseInt(request.getParameter("present"));
        int total = Integer.parseInt(request.getParameter("total"));

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement check = con.prepareStatement(
                    "SELECT id FROM attendance WHERE student_id = ? AND subject = ?");
            check.setInt(1, studentId);
            check.setString(2, subject);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                PreparedStatement update = con.prepareStatement(
                        "UPDATE attendance SET present_count = ?, total_count = ? WHERE id = ?");
                update.setInt(1, present);
                update.setInt(2, total);
                update.setInt(3, rs.getInt("id"));
                update.executeUpdate();
            } else {
                PreparedStatement insert = con.prepareStatement(
                        "INSERT INTO attendance (student_id, subject, present_count, total_count) VALUES (?, ?, ?, ?)");
                insert.setInt(1, studentId);
                insert.setString(2, subject);
                insert.setInt(3, present);
                insert.setInt(4, total);
                insert.executeUpdate();
            }
        } catch (SQLException e) {
            throw new ServletException("Database error saving attendance", e);
        }

        response.sendRedirect("MarkAttendanceServlet");
    }
}
