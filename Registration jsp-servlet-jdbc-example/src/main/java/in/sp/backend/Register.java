package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String firstname = req.getParameter("firstname");
        String lastname = req.getParameter("lastname");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String address = req.getParameter("address");
        String contactno = req.getParameter("contactno");

        try {
            Class.forName("com.mysql.jdbc.Driver"); // Correct driver
            String jdbcUrl = "jdbc:mysql://localhost:3306/employees?useSSL=false&serverTimezone=UTC";
            String dbUser = "root"; // Ideally, these should be from a config file or environment variables
            String dbPassword = "admin"; // Ideally, these should be from a config file or environment variables

            try (Connection con = DriverManager.getConnection(jdbcUrl, dbUser, dbPassword);
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO employee (first_name, last_name, username, password, address, contact) VALUES (?, ?, ?, ?, ?, ?)")) {

                ps.setString(1, firstname);
                ps.setString(2, lastname);
                ps.setString(3, username);
                ps.setString(4, password);
                ps.setString(5, address);
                ps.setString(6, contactno);

                int count = ps.executeUpdate();
                if (count > 0) {
                    out.print("<h3 style='color:green'>User registered successfully</h3>");
                    // Optionally, redirect to a success page:
                    // res.sendRedirect("success.html");
                } else {
                    out.print("<h3 style='color:red'>User not registered successfully</h3>");
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            out.print("<h3 style='color:red'>Error occurred: " + e.getMessage() + "</h3>");
        }
        RequestDispatcher rd = req.getRequestDispatcher("/register.html");
        rd.include(req, res);
    }
}
