import java.sql.*;
public class TestSSL {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        // Test with SSL
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/restaurant?useSSL=true&requireSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8",
            "root", "root");
        System.out.println("SSL Connection: SUCCESS");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SHOW STATUS LIKE 'Ssl_cipher'");
        while(rs.next()) {
            System.out.println(rs.getString(1) + " = " + rs.getString(2));
        }
        conn.close();
    }
}
