package com.example.baitapc12_01.controller;

import com.example.baitapc12_01.data.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/products")
public class ProductListServlet extends HttpServlet {

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("products", productDAO.getAllProducts());
        } catch (SQLException e) {
            throw new ServletException("Không đọc được danh sách sản phẩm", e);
        }
        request.getRequestDispatcher("/WEB-INF/products.jsp").forward(request, response);
    }
}
