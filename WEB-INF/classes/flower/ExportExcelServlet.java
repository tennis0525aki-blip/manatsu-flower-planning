package flower;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.*;

@WebServlet("/exportExcel")
public class ExportExcelServlet extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/manatsu_flower"
      + "?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";

    private static final String DB_USER = "MN0824";
    private static final String DB_PASS = "Akimana2425";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String eventId = request.getParameter("event_id");
        if (eventId == null || eventId.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "event_id が指定されていません");
            return;
        }

        response.reset();
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        String fileName = eventId + "_村上まなつ宛_フラスタ企画_回答一覧.xlsx";
        String encoded = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replace("+", "%20");
        response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encoded);

        String sql =
            "SELECT name, payment, place, amount, hopes, message " +
            "FROM manatsu_flower_answers " +
            "WHERE event_id = ? " +
            "ORDER BY id";

        try (
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            PreparedStatement ps = conn.prepareStatement(sql);
            Workbook workbook = new XSSFWorkbook()
        ) {

            ps.setString(1, eventId);
            ResultSet rs = ps.executeQuery();

            // ========= シート作成 =========
            XSSFSheet sheet = (XSSFSheet) workbook.createSheet("回答一覧");
            int startRow = 1; // B2
            int startCol = 1;

            // ========= フォント =========
            Font defaultFont = workbook.createFont();
            defaultFont.setFontName("游ゴシック");
            defaultFont.setBold(false);

            // ========= ヘッダースタイル（かなり薄い紫） =========
            XSSFCellStyle headerStyle = (XSSFCellStyle) workbook.createCellStyle();
            headerStyle.setFont(defaultFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);
            headerStyle.setFillForegroundColor(new XSSFColor(new byte[]{
                (byte) 0xE8, (byte) 0xDE, (byte) 0xF7
            }, null));
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // ========= データスタイル（白） =========
            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setFont(defaultFont);
            dataStyle.setAlignment(HorizontalAlignment.LEFT);
            dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);

            // ========= 金額列 =========
            DataFormat df = workbook.createDataFormat();
            CellStyle amountStyle = workbook.createCellStyle();
            amountStyle.cloneStyleFrom(dataStyle);
            amountStyle.setDataFormat(df.getFormat("#,##0"));
            amountStyle.setAlignment(HorizontalAlignment.RIGHT);

            // ========= ヘッダー =========
            String[] headers = {"名前", "お支払方法", "受渡し現場", "金額", "DM希望の有無", "メッセージ"};
            Row headerRow = sheet.createRow(startRow);
            for (int i = 0; i < headers.length; i++) {
                Cell c = headerRow.createCell(startCol + i);
                c.setCellValue(headers[i]);
                c.setCellStyle(headerStyle);
            }

            // ========= データ =========
            int rowNum = startRow + 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(startCol + 0).setCellValue(rs.getString("name"));
                row.createCell(startCol + 1).setCellValue(rs.getString("payment"));
                row.createCell(startCol + 2).setCellValue(rs.getString("place"));
                row.createCell(startCol + 3).setCellValue(rs.getInt("amount"));
                row.createCell(startCol + 4).setCellValue(rs.getString("hopes"));
                row.createCell(startCol + 5).setCellValue(rs.getString("message"));

                for (int i = 0; i < headers.length; i++) {
                    Cell cell = row.getCell(startCol + i);
                    cell.setCellStyle(i == 3 ? amountStyle : dataStyle);
                }
            }

            // ========= 列幅 =========
            sheet.setColumnWidth(startCol + 0, 12 * 256);
            sheet.setColumnWidth(startCol + 1, 12 * 256);
            sheet.setColumnWidth(startCol + 2, 40 * 256);
            sheet.setColumnWidth(startCol + 3, 8 * 256);
            sheet.setColumnWidth(startCol + 4, 13 * 256);
            sheet.autoSizeColumn(startCol + 5);

            // ========= 出力 =========
            workbook.write(response.getOutputStream());
            response.getOutputStream().flush();

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
