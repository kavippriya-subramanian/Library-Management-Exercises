package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        out.println("<html><body>");
        out.println("<h2>Library Review Details</h2>");

        if (session == null ||
            session.getAttribute("memberName") == null) {

            out.println("Session Expired! Please login again.");

        } else {

            String name = (String) session.getAttribute("memberName");
            String book = (String) session.getAttribute("bookTitle");

            String condition = request.getParameter("condition");
            String content = request.getParameter("content");
            String service = request.getParameter("service");

            out.println("Member Name: " + name + "<br>");
            out.println("Book Title: " + book + "<br>");
            out.println("Book Condition: " + condition + "<br>");
            out.println("Book Content: " + content + "<br>");
            out.println("Library Service: " + service + "<br>");

            out.println("<br>Session ID: " + session.getId());

            out.println("<br><br>");
            out.println("<a href='ReviewServlet?action=logout'>Logout</a>");
        }

        out.println("<br><br>Register Number: YOUR REGISTER NUMBER");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        out.println("<html><body>");
        out.println("<h2>Logged Out Successfully!</h2>");
        out.println("Your session has been invalidated.");

        out.println("<br><br>Register Number: 721225ADDA21");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}