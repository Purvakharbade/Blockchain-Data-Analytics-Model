package DigitalMarketing;
import java.sql.*;
import java.security.MessageDigest;

public class BlockchainMarketing {

    // --- Database connection method ---
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/Digital_Marketing";
        String user = "root";
        String pass = "Purva@#3105*";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    // --- SHA-256 Hash for Blockchain ---
    public static String generateHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // --- Fraud Detection Logic ---
    public static int detectFraudClicks(int clicks) {
        // Very basic demo logic: assume 10% of clicks are bots
        return (int) (clicks * 0.10);
    }

    // --- Calculate CTR ---
    public static double calculateCTR(int impressions, int clicks) {
        if (impressions == 0) return 0;
        return (double) clicks / impressions;
    }

    // --- Insert Analytics + Blockchain Hash ---
    public static void saveAnalytics(String adId, int impressions, int clicks) {
        try {
            Connection con = getConnection();

            int fraudClicks = detectFraudClicks(clicks);
            double ctr = calculateCTR(impressions, clicks - fraudClicks);

            // Create a data block for blockchain hashing
            String blockData = adId + "|" + impressions + "|" + clicks + "|" + fraudClicks + "|" + ctr;
            String hash = generateHash(blockData);

            String query = "INSERT INTO ad_events(ad_id, impressions, clicks, fraud_clicks, ctr, analytics_hash) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, adId);
            ps.setInt(2, impressions);
            ps.setInt(3, clicks);
            ps.setInt(4, fraudClicks);
            ps.setDouble(5, ctr);
            ps.setString(6, hash);

            ps.executeUpdate();
            System.out.println("✔ Data Analytics + Blockchain Hash Stored Successfully!");
            System.out.println("Blockchain Hash: " + hash);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // --- Display All Blockchain-Protected Records ---
    public static void displayRecords() {
        try {
            Connection con = getConnection();
            String query = "SELECT * FROM ad_events";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n========= VERIFIED MARKETING REPORTS =========");

            while (rs.next()) {
                System.out.println("Ad ID: " + rs.getString("ad_id"));
                System.out.println("Impressions: " + rs.getInt("impressions"));
                System.out.println("Clicks: " + rs.getInt("clicks"));
                System.out.println("Fraud Clicks: " + rs.getInt("fraud_clicks"));
                System.out.println("CTR: " + rs.getDouble("ctr"));
                System.out.println("Blockchain Hash: " + rs.getString("analytics_hash"));
                System.out.println("--------------------------------------------");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

