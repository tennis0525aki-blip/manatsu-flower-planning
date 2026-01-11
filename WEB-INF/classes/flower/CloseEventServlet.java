package flower;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.sql.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/closeEvent")
public class CloseEventServlet extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/manatsu_flower"
        + "?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";

    private static final String DB_USER = "MN0824";
    private static final String DB_PASS = "Akimana2425";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String eventId = request.getParameter("event_id");
        String title = request.getParameter("performance_name");
        boolean closed = Boolean.parseBoolean(request.getParameter("closed"));

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = conn.prepareStatement(
                 "UPDATE flower_events SET is_closed=? WHERE event_id=?")) {

            ps.setBoolean(1, closed);
            ps.setString(2, eventId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new ServletException(e);
        }

        response.sendRedirect(
            "admin?performance_name=" +
            URLEncoder.encode(title, StandardCharsets.UTF_8)
        );
    }
}
