package controller;

import model.User;
import dao.UserDAO;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = new User(name, email, password);
        UserDAO dao = new UserDAO();

        if (dao.registerUser(user)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        } else {
            response.getWriter().println("Registration Failed");
        }
    }

}
