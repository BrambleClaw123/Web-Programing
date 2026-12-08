package com.example.baitapc12_01.controller;

import com.example.baitapc12_01.data.ProductDAO;
import com.example.baitapc12_01.model.Cart;
import com.example.baitapc12_01.model.LineItem;
import com.example.baitapc12_01.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(value = "/cart")
public class CartServlet extends HttpServlet {

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("shop".equals(action)) {
            response.sendRedirect("index.jsp");
            return;
        }

        String productCode = request.getParameter("productCode");
        String quantityStr = request.getParameter("quantity");

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
        }

        if ("add".equals(action) && productCode != null) {
            try {
                Product product = productDAO.getProduct(productCode);
                if (product != null) {
                    cart.addItem(new LineItem(product, 1));
                }
            } catch (SQLException e) {
                throw new ServletException("Không đọc được sản phẩm " + productCode, e);
            }
            session.setAttribute("cart", cart);
        }
        else if (productCode != null && quantityStr != null) {
            try {
                int newQty = Integer.parseInt(quantityStr.trim());
                cart.updateItem(productCode, newQty);
                session.setAttribute("cart", cart);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        request.getRequestDispatcher("/cart.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}