package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.model.User;
import com.demo.serivce.UserService;
import com.demo.serivce.UserServiceImpl;
import com.demo.exceptions.JobApplicationException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String contact = request.getParameter("contact");

        User user = new User(fullname, email, password, contact);

        try {
            boolean registered = userService.register(user);

            if (registered) {
                response.sendRedirect(
                    request.getContextPath() + "/login.jsp?success=registered");
            } else {
                request.setAttribute("error", "Registration failed");
                request.getRequestDispatcher("/register.jsp")
                       .forward(request, response);
            }

        } catch (JobApplicationException e) {

            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
        }
    }
}
