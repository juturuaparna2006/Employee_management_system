package com.EmployeeServelet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/DeleteEmployee")
public class DeleteEmployee extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("userid"));

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM employee  WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            if (i > 0) {

                out.println("<h2>Employee Deleted Successfully!</h2>");

            } else {

                out.println("<h2>Employee Not Found!</h2>");

            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
            out.println("<h3>" + e.getMessage() + "</h3>");

        }

    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);

    }
}