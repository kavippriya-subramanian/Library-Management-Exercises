 package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterLibraryServlet")
public class RegisterLibraryServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("memberName");
        String book = request.getParameter("bookTitle");
        String email = request.getParameter("email");
        String genre = request.getParameter("genre");
        String membership = request.getParameter("membership");
        String remarks = request.getParameter("remarks");

        String[] services = request.getParameterValues("services");

        if (name == null || name.isEmpty())
            name = "Not specified";

        if (book == null || book.isEmpty())
            book = "Not specified";

        if (email == null || email.isEmpty())
            email = "Not specified";

        if (genre == null || genre.isEmpty())
            genre = "Not specified";

        if (membership == null || membership.isEmpty())
            membership = "Not specified";

        if (remarks == null || remarks.isEmpty())
            remarks = "Not specified";

        String serviceList = "Not specified";

        if (services != null) {
            serviceList = String.join(", ", services);
        }

        out.println("<html><body>");
        out.println("<h2>Library Registration Details</h2>");

        out.println("<table border='1'>");

        out.println("<tr><td>Member Name</td><td>" + name + "</td></tr>");
        out.println("<tr><td>Book Title</td><td>" + book + "</td></tr>");
        out.println("<tr><td>Email</td><td>" + email + "</td></tr>");
        out.println("<tr><td>Genre</td><td>" + genre + "</td></tr>");
        out.println("<tr><td>Membership</td><td>" + membership + "</td></tr>");
        out.println("<tr><td>Services</td><td>" + serviceList + "</td></tr>");
        out.println("<tr><td>Remarks</td><td>" + remarks + "</td></tr>");

        out.println("</table>");

        out.println("<br>Register Number: 721225ADDA21");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}