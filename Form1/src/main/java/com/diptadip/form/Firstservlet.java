package com.diptadip.form;

import java.beans.Statement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.io.*;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Firstservlet extends HttpServlet {
	
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String sid = req.getParameter("i");
        int id = Integer.parseInt(sid);
        String name = req.getParameter("nm");
        String dept = req.getParameter("dp");
        String sperc = req.getParameter("pr");
        double perc = Double.parseDouble(sperc);

        PrintWriter out = res.getWriter();
        out.println("<html><body bgcolor='orange'><h1>Student name is " + name + " from " + dept + "</h1></body></html>");
        out.close();

        Connection con = null;
        PreparedStatement psmt = null;
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3307?user=root&password=admin");
            psmt = con.prepareStatement("INSERT INTO btm.student2  VALUES (?,?,?,?)");
            psmt.setInt(1, id);
            psmt.setString(2, name);
            psmt.setString(3, dept);
            psmt.setDouble(4, perc);
            psmt.executeUpdate();
            System.out.println("Record inserted");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if (psmt != null) {
                try {
                    psmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
