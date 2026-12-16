package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UserDAO;
import model.User;

@WebServlet("/ControllerWelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        User loggedUser = (User) session.getAttribute("user");

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        out.println("<html><body>");

        out.println("<h2>Welcome to Library</h2>");
        out.println("<h3>Hello " + loggedUser.getUsername() + "</h3>");

        out.println("<h3>Registered Library Members</h3>");

        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th></tr>");

        for (User user : users) {
            out.println("<tr>");
            out.println("<td>" + user.getId() + "</td>");
            out.println("<td>" + user.getUsername() + "</td>");
            out.println("<td>" + user.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<br>Register Number: 721225ADDA21");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}