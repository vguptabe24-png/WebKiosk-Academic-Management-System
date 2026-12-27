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

@WebServlet("/StudentDashboardServlet")
public class StudentDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"student".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        int studentId = (int) session.getAttribute("studentId");

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement psProfile = con.prepareStatement("SELECT * FROM students WHERE id = ?");
            psProfile.setInt(1, studentId);
            ResultSet rsProfile = psProfile.executeQuery();
            if (rsProfile.next()) {
                request.setAttribute("studentName", rsProfile.getString("name"));
                request.setAttribute("rollNo", rsProfile.getString("roll_no"));
                request.setAttribute("course", rsProfile.getString("course"));
                request.setAttribute("semester", rsProfile.getString("semester"));
            }

            PreparedStatement psAtt = con.prepareStatement("SELECT * FROM attendance WHERE student_id = ?");
            psAtt.setInt(1, studentId);
            ResultSet rsAtt = psAtt.executeQuery();
            List<String[]> attendanceList = new ArrayList<>();
            while (rsAtt.next()) {
                int present = rsAtt.getInt("present_count");
                int total = rsAtt.getInt("total_count");
                double pct = total == 0 ? 0 : (present * 100.0 / total);
                attendanceList.add(new String[] {
                        rsAtt.getString("subject"),
                        String.valueOf(present),
                        String.valueOf(total),
                        String.format("%.1f", pct)
                });
            }
            request.setAttribute("attendanceList", attendanceList);

            PreparedStatement psMarks = con.prepareStatement("SELECT * FROM marks WHERE student_id = ?");
            psMarks.setInt(1, studentId);
            ResultSet rsMarks = psMarks.executeQuery();
            List<String[]> marksList = new ArrayList<>();
            while (rsMarks.next()) {
                marksList.add(new String[] {
                        rsMarks.getString("subject"),
                        rsMarks.getString("exam_type"),
                        String.valueOf(rsMarks.getInt("marks_obtained")),
                        String.valueOf(rsMarks.getInt("max_marks"))
                });
            }
            request.setAttribute("marksList", marksList);

            PreparedStatement psNotice = con.prepareStatement("SELECT * FROM notices ORDER BY posted_date DESC");
            ResultSet rsNotice = psNotice.executeQuery();
            List<String[]> noticeList = new ArrayList<>();
            while (rsNotice.next()) {
                noticeList.add(new String[] {
                        rsNotice.getString("title"),
                        rsNotice.getString("content"),
                        rsNotice.getString("posted_date")
                });
            }
            request.setAttribute("noticeList", noticeList);

        } catch (SQLException e) {
            throw new ServletException("Database error loading dashboard", e);
        }

        request.getRequestDispatcher("studentDashboard.jsp").forward(request, response);
    }
}
