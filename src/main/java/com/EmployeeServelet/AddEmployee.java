package com.EmployeeServelet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddEmployee")
public class AddEmployee extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("userid"));
        String name = request.getParameter("username");
        String email = request.getParameter("usermail");
        String depart = request.getParameter("userdepart");
        long phone = Long.parseLong(request.getParameter("userphone"));

        try {

            Connection con = DBConnection.getConnection();

            String sql= "INSERT INTO employee(id,name,email,depart,phone) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, depart);
            ps.setLong(5, phone);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h2>Employee Added Successfully</h2>");
            } else {
                out.println("<h2>Employee Not Added</h2>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println(e.getMessage());
        }
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}