package com.example.baitapch12_02.data;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class SQLUtil {

    // Chuyển ResultSet thành bảng HTML
    public static String getHtmlTable(ResultSet results) throws SQLException {
        ResultSetMetaData metaData = results.getMetaData();
        int columnCount = metaData.getColumnCount();
        StringBuilder html = new StringBuilder("<table><tr>");

        for (int i = 1; i <= columnCount; i++) {
            html.append("<th>").append(escape(metaData.getColumnLabel(i))).append("</th>");
        }
        html.append("</tr>");

        while (results.next()) {
            html.append("<tr>");
            for (int i = 1; i <= columnCount; i++) {
                html.append("<td>").append(escape(results.getString(i))).append("</td>");
            }
            html.append("</tr>");
        }
        return html.append("</table>").toString();
    }

    // Tránh dữ liệu trong database bị trình duyệt hiểu là mã HTML
    public static String escape(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
