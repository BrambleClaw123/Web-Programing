package com.example.baitapch12_02.controller;

import com.example.baitapch12_02.data.DBConnection;
import com.example.baitapch12_02.data.SQLUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@WebServlet("/sqlGateway")
public class SqlGatewayServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String sql = request.getParameter("sqlStatement");
        String result = "";

        if (sql != null && !sql.trim().isEmpty()) {
            try (Connection connection = DBConnection.getConnection();
                 Statement statement = connection.createStatement()) {

                // execute() trả về true nếu câu lệnh cho ra bảng kết quả (SELECT)
                if (statement.execute(sql)) {
                    try (ResultSet results = statement.getResultSet()) {
                        result = SQLUtil.getHtmlTable(results);
                    }
                } else {
                    // INSERT, UPDATE, DELETE trả về số dòng; CREATE, DROP trả về 0
                    int rows = statement.getUpdateCount();
                    result = "<p>Query returned successfully. " + rows + " row(s) affected.</p>";
                }
            } catch (SQLException e) {
                result = "<p>" + SQLUtil.escape(e.getMessage()) + "</p>";
            }
        }

        request.setAttribute("sqlStatement", sql);
        request.setAttribute("sqlResult", result);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}
