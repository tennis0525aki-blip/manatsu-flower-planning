package flower;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.sql.*;

@WebServlet("/flower")
public class FlowerFormServlet extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/manatsu_flower"
      + "?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";

    private static final String DB_USER = "MN0824";
    private static final String DB_PASS = "Akimana2425";

    // ========================
    // フォーム表示(GET)
    // ========================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String eventId = request.getParameter("event_id");

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            PreparedStatement ps = conn.prepareStatement(
                "SELECT is_closed FROM flower_events WHERE event_id=?");
            ps.setString(1, eventId);
            ResultSet rs = ps.executeQuery();

            if (rs.next() && rs.getBoolean(1)) {
                request.getRequestDispatcher("closed.jsp").forward(request, response);
                return;
            }

            request.getRequestDispatcher(
                eventId + "_manatsu_flower_answer_form.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ========================
    // 登録処理(POST)
    // ========================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String eventId = request.getParameter("event_id");

        String name    = request.getParameter("name");
        String payment = request.getParameter("payment");
        String place   = request.getParameter("place");
        String amount  = request.getParameter("amount");
        String hopes   = request.getParameter("hopes");
        String message = request.getParameter("message");

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            // 締切チェック
            PreparedStatement cps = conn.prepareStatement(
                "SELECT is_closed FROM flower_events WHERE event_id=?");
            cps.setString(1, eventId);
            ResultSet crs = cps.executeQuery();

            if (crs.next() && crs.getBoolean(1)) {
                request.getRequestDispatcher("closed.jsp").forward(request, response);
                return;
            }

            // 重複チェック
            PreparedStatement checkPs = conn.prepareStatement(
                "SELECT COUNT(*) FROM manatsu_flower_answers WHERE event_id=? AND name=?");
            checkPs.setString(1, eventId);
            checkPs.setString(2, name);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {

                request.setAttribute("nameError", "この名前は既に登録されています");

                // 入力値保持
                request.setAttribute("nameVal", name);
                request.setAttribute("paymentVal", payment);
                request.setAttribute("placeVal", place);
                request.setAttribute("amountVal", amount);
                request.setAttribute("hopesVal", hopes);
                request.setAttribute("messageVal", message);

                request.getRequestDispatcher(
                    eventId + "_manatsu_flower_answer_form.jsp"
                ).forward(request, response);
                return;
            }

            // 登録
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO manatsu_flower_answers(event_id,name,payment,place,amount,hopes,message) VALUES(?,?,?,?,?,?,?)");
            ps.setString(1, eventId);
            ps.setString(2, name);
            ps.setString(3, payment);
            ps.setString(4, place);
            ps.setInt(5, Integer.parseInt(amount));
            ps.setString(6, hopes);
            ps.setString(7, message);
            ps.executeUpdate();

            response.sendRedirect("complete.jsp");

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
