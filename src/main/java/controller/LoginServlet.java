package controller;

import dao.UserDAO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final Logger logger =
            LogManager.getLogger(LoginServlet.class);

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{

        logger.info("Login request received");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if(dao.validateUser(email,password)){
            HttpSession session = request.getSession();
            session.setAttribute("user", email);
            response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
        }else{
            request.setAttribute("error","Invalid credentials");

            request.getRequestDispatcher("/login.jsp")
                    .forward(request,response);
        }
    }
}
