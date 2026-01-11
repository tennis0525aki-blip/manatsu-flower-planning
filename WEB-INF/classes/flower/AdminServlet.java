package flower;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/manatsu_flower"
      + "?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";

    private static final String DB_USER = "MN0824";
    private static final String DB_PASS = "Akimana2425";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        if (request.getSession().getAttribute("admin") == null) {
            response.sendRedirect("adminLogin.jsp");
            return;
        }

        String selectedTitle = request.getParameter("performance_name");

        List<String> titleList = new ArrayList<>();
        List<Map<String,Object>> events = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            try (PreparedStatement ps = conn.prepareStatement(
                "SELECT title FROM flower_events ORDER BY event_id")) {

                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    titleList.add(rs.getString("title"));
                }
            }

            if (selectedTitle != null && !selectedTitle.isEmpty()) {

                try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT e.event_id, e.title, e.is_closed, " +
                    "COUNT(f.id) AS cnt, IFNULL(SUM(f.amount) * 1000, 0) AS total " +
                    "FROM flower_events e " +
                    "LEFT JOIN manatsu_flower_answers f ON e.event_id = f.event_id " +
                    "WHERE e.title = ? " +
                    "GROUP BY e.event_id, e.title, e.is_closed ")) {

                    ps.setString(1, selectedTitle);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        Map<String,Object> m = new HashMap<>();
                        m.put("id", rs.getString("event_id"));
                        m.put("title", rs.getString("title"));
                        m.put("closed", rs.getBoolean("is_closed"));
                        m.put("cnt", rs.getInt("cnt"));
                        m.put("total", rs.getInt("total"));
                        events.add(m);
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }

        request.setAttribute("title_list", titleList);
        request.setAttribute("flower_events", events);
        request.setAttribute("selected_title", selectedTitle);

        request.getRequestDispatcher("/admin.jsp").forward(request, response);
    }
}
