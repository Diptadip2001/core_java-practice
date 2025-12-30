package org.jspider.InsertMulDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteRecord {

    public static void main(String[] args) {
        Connection con = null;
        Statement stmt = null;
        String deleteQuery = "DELETE FROM btm.student WHERE id = 3";
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3307?user=root&password=admin");
            stmt = con.createStatement();
            stmt.executeUpdate(deleteQuery);
            System.out.println("Record deleted");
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
