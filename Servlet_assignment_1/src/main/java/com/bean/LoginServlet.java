package com.bean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("uname");
        String password = request.getParameter("pwd");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        if (name == null || name.isBlank() ||
            password == null || !password.matches("[A-Za-z0-9]+")) {

            out.println("<h2>Invalid Username or Password!</h2>");
            out.println("<a href='LoginServlet.html'>Try Again</a>");

        } else {

            response.sendRedirect("welcomeServlet");
        }
    }
}