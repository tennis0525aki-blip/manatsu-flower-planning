package flower;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    private static final String DB_URL =
      "jdbc:mysql://localhost:3306/manatsu_flower?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "MN0824";
    private static final String DB_PASS = "Akimana2425";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String u = request.getParameter("username");
        String p = request.getParameter("password");

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            PreparedStatement ps = conn.prepareStatement(
              "SELECT * FROM admins WHERE username=? AND password=?");
            ps.setString(1, u);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                request.getSession().setAttribute("admin", u);
                response.sendRedirect("admin");
            } else {
                request.setAttribute("error", "ユーザー名またはパスワードが違います");
                request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
