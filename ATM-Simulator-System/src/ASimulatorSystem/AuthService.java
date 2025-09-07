package ASimulatorSystem;

import java.sql.*;

public class AuthService {

    /**
     * Authenticates a user by card number and PIN
     * @param cardNo The card number
     * @param pin The PIN
     * @return true if login is successful, false otherwise
     */
    public static boolean login(String cardNo, String pin) {
        try {
            Conn c1 = new Conn(); // your existing DB connection class
            String query = "SELECT * FROM login WHERE cardno = ? AND pin = ?";
            PreparedStatement ps = c1.conn.prepareStatement(query);
            ps.setString(1, cardNo);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true if user exists, false otherwise
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
