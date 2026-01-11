package flower;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/manatsu_flower?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "MN0824";
    private static final String DB_PASS = "Akimana2425";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String,String>> list = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT event_id, title FROM flower_events WHERE is_closed=0 ORDER BY event_id");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String,String> m = new HashMap<>();
                m.put("eventId", rs.getString("event_id"));
                m.put("title", rs.getString("title"));
                list.add(m);
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }

        request.setAttribute("events", list);
        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}
