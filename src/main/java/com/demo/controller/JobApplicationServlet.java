package com.demo.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exceptions.JobApplicationException;
import com.demo.model.JobApplication;
import com.demo.model.User;
import com.demo.serivce.JobApplicationService;
import com.demo.serivce.JobApplicationServiceImpl;

@WebServlet("/applications")
public class JobApplicationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final JobApplicationService applicationService =
            new JobApplicationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");
        String action = request.getParameter("action");

        try {
            if ("new".equals(action)) {
                request.getRequestDispatcher("/WEB-INF/view/application-form.jsp")
                       .forward(request, response);
                return;
            }

            if ("edit".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                JobApplication existing = applicationService.getApplicationById(id); // adjust method name if different
                if (existing == null || (!"ADMIN".equalsIgnoreCase(user.getRole()) && existing.getUserId() != user.getId())) {
                    throw new JobApplicationException("Application not found or access denied");
                }
                request.setAttribute("application", existing);
                request.getRequestDispatcher("/WEB-INF/view/application-form.jsp")
                       .forward(request, response);
                return;
            }

            List<JobApplication> applications = "ADMIN".equalsIgnoreCase(user.getRole())
                    ? applicationService.getAllApplications() // adjust method name if different
                    : applicationService.getUserApplications(user.getId());

            request.setAttribute("applications", applications);
            request.getRequestDispatcher("/WEB-INF/view/application-list.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid application ID");
            request.getRequestDispatcher("/WEB-INF/view/error.jsp")
                   .forward(request, response);

        } catch (JobApplicationException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp")
                   .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");
        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {
                JobApplication app = new JobApplication(
                        user.getId(),
                        request.getParameter("company"),
                        request.getParameter("jobTitle"),
                        request.getParameter("jobType"),
                        request.getParameter("description")
                );
                applicationService.addApplication(app);

            } else if ("update".equals(action)) {
                JobApplication app = new JobApplication();
                app.setId(Integer.parseInt(request.getParameter("id")));
                app.setUserId(user.getId());
                app.setCompany(request.getParameter("company"));
                app.setJobTitle(request.getParameter("jobTitle"));
                app.setJobType(request.getParameter("jobType"));
                app.setDescription(request.getParameter("description"));
                applicationService.updateApplication(app);

            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                applicationService.deleteApplication(id, user.getId());

            } else if ("status".equals(action)) {
                if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
                    throw new JobApplicationException("Only admin can update application status");
                }
                int id = Integer.parseInt(request.getParameter("id"));
                String status = request.getParameter("status");
                String remarks = request.getParameter("remarks");
                applicationService.updateStatus(id, status, remarks);

            } else {
                throw new JobApplicationException("Invalid action");
            }

            response.sendRedirect(request.getContextPath() + "/applications");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid application ID");
            request.getRequestDispatcher("/WEB-INF/view/error.jsp")
                   .forward(request, response);

        } catch (JobApplicationException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp")
                   .forward(request, response);
        }
    }
}