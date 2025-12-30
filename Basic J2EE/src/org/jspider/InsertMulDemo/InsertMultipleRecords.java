package org.jspider.InsertMulDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertMultipleRecords {

    public static void main(String[] args) {
        Connection con = null;
        Statement stmt = null;
        String qry1 = "insert into btm.student values(1, 'Shiva')";
        String qry2 = "insert into btm.student values(2, 'Parvathi')";
        String qry3 = "insert into btm.student values(3, 'karthikeya')";
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3307?user=root&password=admin");
            stmt = con.createStatement();
            stmt.executeUpdate(qry1);
            stmt.executeUpdate(qry2);
            stmt.executeUpdate(qry3);
            System.out.println("Record inserted");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if (stmt != null) {
                try {
                    stmt.close();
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
            System.out.println("Cleared all the costly resources!");
        }
    }
}
