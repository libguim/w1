package com.example.w1;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

//import java.io.*;
//import jakarta.servlet.http.*;
//import jakarta.servlet.annotation.*;
//import jakarta.servlet.ServletException;

@WebServlet(name = "inputController", urlPatterns = "/calc/input")
public class inputController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("inputController...doGet...");
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/calc/input.jsp");
        dispatcher.forward(req, resp);
    }
}
