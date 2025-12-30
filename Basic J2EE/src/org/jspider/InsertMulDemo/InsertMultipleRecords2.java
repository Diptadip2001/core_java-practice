package org.jspider.InsertMulDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertMultipleRecords2 {

    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");

            conn = DriverManager.getConnection("jdbc:mysql://localhost:3307?user=root&password=admin");
            ps = conn.prepareStatement("insert into btm.student values(?,?)");
//            ps.setInt(1, 5);
//            ps.setString(2, "Ashish");
//            ps.executeUpdate();
            ps.setInt(1, 6);
            ps.setString(2, "Diya");
            ps.executeUpdate();
            System.out.println("Record inserted");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
