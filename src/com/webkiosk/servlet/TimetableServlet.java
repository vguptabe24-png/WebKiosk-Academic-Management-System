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

@WebServlet("/TimetableServlet")
public class TimetableServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM timetable ORDER BY FIELD(day,'Mon','Tue','Wed','Thu','Fri','Sat'), period");
            ResultSet rs = ps.executeQuery();
            List<String[]> timetableList = new ArrayList<>();
            while (rs.next()) {
                timetableList.add(new String[] {
                        rs.getString("course"),
                        rs.getString("semester"),
                        rs.getString("day"),
                        String.valueOf(rs.getInt("period")),
                        rs.getString("subject")
                });
            }
            request.setAttribute("timetableList", timetableList);
        } catch (SQLException e) {
            throw new ServletException("Database error loading timetable", e);
        }

        request.getRequestDispatcher("timetable.jsp").forward(request, response);
    }
}
