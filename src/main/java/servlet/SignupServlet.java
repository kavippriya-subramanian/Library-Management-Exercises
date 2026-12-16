package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.UserDAO;
import model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User(username, password, email);

        UserDAO dao = new UserDAO();

        boolean result = dao.register(user);

        out.println("<html><body>");

        if (result) {
            out.println("<h2>Registration Successful!</h2>");
            out.println("<a href='login1.html'>Login Here</a>");
        } else {
            out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Username may already exist.</p>");
        }

        out.println("<br>Register Number: 721225ADDA21");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}