package db;

import java.sql.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DbTest {

//    @Test
//    public void validateUserRecord() throws SQLException {
//        Connection conn = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/testdb", "root", "password");
//        Statement stmt = conn.createStatement();
//        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total FROM users WHERE id=1");
//        if(rs.next()) {
//            int count = rs.getInt("total");
//            Assert.assertTrue(count > 0, "User record exists");
//        }
//        conn.close();
//    }
}
