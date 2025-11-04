// Save this file as LoginServlet.java
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Display HTML form on GET request
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Login Page</title></head><body>");
        out.println("<h2>User Login</h2>");
        out.println("<form method='post' action='LoginServlet'>");
        out.println("Username: <input type='text' name='username' required><br><br>");
        out.println("Password: <input type='password' name='password' required><br><br>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Handle form submission (POST request)
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieve form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Hardcoded credentials (you can replace with DB validation)
        String validUser = "admin";
        String validPass = "12345";

        out.println("<html><head><title>Login Result</title></head><body>");

        if (username.equals(validUser) && password.equals(validPass)) {
            out.println("<h2>Welcome, " + username + "!</h2>");
            out.println("<p>Login successful. You are now logged in.</p>");
        } else {
            out.println("<h2 style='color:red;'>Invalid username or password!</h2>");
            out.println("<a href='LoginServlet'>Try Again</a>");
        }

        out.println("</body></html>");
    }
}
