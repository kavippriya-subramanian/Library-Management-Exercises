package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Cookie;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();

        String username = "Guest";
        int visits = 0;

        if (cookies != null) {
            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    visits = Integer.parseInt(c.getValue());
                }
            }
        }

        visits++;

        Cookie visitCookie = new Cookie("visits",
                String.valueOf(visits));

        visitCookie.setMaxAge(60 * 60 * 24);

        response.addCookie(visitCookie);

        out.println("<html><body>");

        out.println("<h2>Welcome to Library</h2>");
        out.println("<h3>Welcome " + username + "</h3>");

        out.println("<p>Your Visit Count: " + visits + "</p>");

        out.println("<br>Register Number: 721225ADDA21");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}