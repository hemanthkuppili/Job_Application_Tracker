
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.model.User;
import com.demo.serivce.UserService;
import com.demo.serivce.UserServiceImpl;
import com.demo.exceptions.JobApplicationException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            User user = userService.login(email, password);

            HttpSession session = request.getSession();

            session.setAttribute("loggedInUser", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("role", user.getRole());

            response.sendRedirect(
                request.getContextPath() + "/dashboard"
            );

        } catch (JobApplicationException e) {

            request.setAttribute("error", e.getMessage());

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Something went wrong. Please try again."
            );

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
