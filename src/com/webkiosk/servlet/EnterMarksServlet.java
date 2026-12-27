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

@WebServlet("/EnterMarksServlet")
public class EnterMarksServlet extends HttpServlet {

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

        request.getRequestDispatcher("enterMarks.jsp").forward(request, response);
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
        String examType = request.getParameter("examType");
        int obtained = Integer.parseInt(request.getParameter("obtained"));
        int max = Integer.parseInt(request.getParameter("max"));

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO marks (student_id, subject, exam_type, marks_obtained, max_marks) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setString(2, subject);
            ps.setString(3, examType);
            ps.setInt(4, obtained);
            ps.setInt(5, max);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ServletException("Database error saving marks", e);
        }

        response.sendRedirect("EnterMarksServlet");
    }
}
