package com.example.w1.todo;

import com.example.w1.todo.dto.TodoDTO;
import com.example.w1.todo.service.TodoService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "todoReadController", value = "/todo/read")
public class TodoReadController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("todo/read");
        request.setCharacterEncoding("UTF-8");

        Long tno = Long.parseLong(request.getParameter("tno"));
        String title = request.getParameter("title");
        TodoDTO dto = TodoService.INSTANCE.get(tno, title);
        System.out.println(dto);
        request.setAttribute("dto", dto);
        request.getRequestDispatcher("/WEB-INF/todo/read.jsp").forward(request, response);
    }
}
