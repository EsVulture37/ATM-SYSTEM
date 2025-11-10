package atm;

import java.sql.*;

public class SQLManage {
    Connection con;

    SQLManage() throws SQLException {
        String usr = "root";
        String pass = "4094";  // CHANGE TO YOUR MYSQL PASSWORD
        String url = "jdbc:mysql://localhost:3306/atm";
        con = DriverManager.getConnection(url, usr, pass);
    }

    public ResultSet check(String card, String pin) throws SQLException {
        String sql = "SELECT * FROM users WHERE card = ? AND pin = ?";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setString(1, card);
        pstmt.setString(2, pin);
        return pstmt.executeQuery();
    }

    public void deposit(int amt, int id) throws SQLException {
        String sql = "UPDATE users SET bal = bal + ? WHERE id = ?";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, amt);
        pstmt.setInt(2, id);
        pstmt.executeUpdate();

        String trans = "INSERT INTO transactions (id, amount, stat, bal) VALUES (?, ?, 'dep', (SELECT bal FROM users WHERE id = ?))";
        pstmt = con.prepareStatement(trans);
        pstmt.setInt(1, id);
        pstmt.setInt(2, amt);
        pstmt.setInt(3, id);
        pstmt.executeUpdate();
    }

    public int withdraw(int amt, int id) throws SQLException {
        String checkBal = "SELECT bal FROM users WHERE id = ?";
        PreparedStatement pstmt = con.prepareStatement(checkBal);
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        rs.next();
        int bal = rs.getInt("bal");

        if (bal >= amt) {
            String sql = "UPDATE users SET bal = bal - ? WHERE id = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, amt);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();

            String trans = "INSERT INTO transactions (id, amount, stat, bal) VALUES (?, ?, 'wit', (SELECT bal FROM users WHERE id = ?))";
            pstmt = con.prepareStatement(trans);
            pstmt.setInt(1, id);
            pstmt.setInt(2, amt);
            pstmt.setInt(3, id);
            pstmt.executeUpdate();
            return 1;
        }
        return 0;
    }

    public void pinchange(String pin, int id) throws SQLException {
        String sql = "UPDATE users SET pin = ? WHERE id = ?";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setString(1, pin);
        pstmt.setInt(2, id);
        pstmt.executeUpdate();
    }

    public int balCheck(int id) throws SQLException {
        String sql = "SELECT bal FROM users WHERE id = ?";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        rs.next();
        return rs.getInt("bal");
    }

    public ResultSet stmt(int id) throws SQLException {
        String sql = "SELECT * FROM transactions WHERE id = ? ORDER BY transid DESC LIMIT 10";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, id);
        return pstmt.executeQuery();
    }

    // ADD THIS METHOD
    public void addUser(String card, String pin, String name, int bal) throws SQLException {
        String sql = "INSERT INTO users (card, pin, uname, bal) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setString(1, card);
        pstmt.setString(2, pin);
        pstmt.setString(3, name);
        pstmt.setInt(4, bal);
        pstmt.executeUpdate();
    }
}