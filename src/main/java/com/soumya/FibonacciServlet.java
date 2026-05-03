package com.soumya;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/FibonacciServlet")
public class FibonacciServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String input = request.getParameter("terms");

        out.println("<html><body>");
        out.println("<h2>Fibonacci Result</h2>");

        try {
            int n = Integer.parseInt(input);

            if (n < 1 || n > 20) {
                out.println("<p style='color:red;'>Enter number between 1 and 20</p>");
            } else {
                int a = 0, b = 1;
                StringBuilder series = new StringBuilder();
                int nth = 0;

                for (int i = 1; i <= n; i++) {
                    series.append(a);
                    nth = a;

                    if (i < n) series.append(", ");

                    int c = a + b;
                    a = b;
                    b = c;
                }

                out.println("<p>Series: " + series + "</p>");
                out.println("<p>" + n + "th Fibonacci Number: " + nth + "</p>");
            }

        } catch (Exception e) {
            out.println("<p style='color:red;'>Invalid input</p>");
        }

        out.println("<br><a href='index.html'>Go Back</a>");
        out.println("</body></html>");
    }
}