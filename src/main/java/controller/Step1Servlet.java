package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String memberName = request.getParameter("memberName");
        String bookTitle = request.getParameter("bookTitle");

        HttpSession session = request.getSession();

        session.setAttribute("memberName", memberName);
        session.setAttribute("bookTitle", bookTitle);

        RequestDispatcher rd =
                request.getRequestDispatcher("rate.html");

        rd.forward(request, response);
    }
}