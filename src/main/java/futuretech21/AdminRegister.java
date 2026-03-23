package futuretech21;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/AdminRegister") 
public class AdminRegister extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String formType = request.getParameter("formType");

        try (Connection con = DBConnection.getConnection()) {
            if ("student".equals(formType)) {
                String sql = "INSERT INTO students (name, contact, email, domain) VALUES (?, ?, ?, ?)";
                
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, request.getParameter("name"));    // JSP: name="name"
                    ps.setString(2, request.getParameter("contact")); // JSP: name="contact"
                    ps.setString(3, request.getParameter("email"));   // JSP: name="email"
                    ps.setString(4, request.getParameter("domain"));  // JSP: name="domain"
                    ps.executeUpdate();
                }
            } else if ("admin".equals(formType)) {
                String sql = "INSERT INTO admins (name, email, password) VALUES (?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, request.getParameter("admin_name"));
                    ps.setString(2, request.getParameter("admin_email"));
                    ps.setString(3, request.getParameter("admin_pass"));
                    ps.executeUpdate();
                }
            }
            response.sendRedirect("AdminRegister?msg=success");
            
        } catch (Exception e) {
            e.printStackTrace(); 
            response.sendRedirect("AdminRegister?msg=error");
        }
    }
}

//DATABASE ---
/*---admin section---
 create database futuretech;
use futuretech;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sid VARCHAR(20),
    name VARCHAR(100) NOT NULL,
    contact VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    domain VARCHAR(50) NOT NULL
);
SELECT * FROM students;
CREATE TABLE IF NOT EXISTS admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);
SELECT * FROM admins;*/
