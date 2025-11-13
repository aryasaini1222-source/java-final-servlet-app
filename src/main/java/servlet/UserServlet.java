package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

public class UserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");

        User user = new User(name, email, mobile);
        UserDAO dao = new UserDAO();

        if (dao.saveUser(user)) {
            req.setAttribute("username", name);
            RequestDispatcher rd = req.getRequestDispatcher("success.jsp");
            rd.forward(req, resp);
        } else {
            RequestDispatcher rd = req.getRequestDispatcher("error.jsp");
            rd.forward(req, resp);
        }
    }
}
