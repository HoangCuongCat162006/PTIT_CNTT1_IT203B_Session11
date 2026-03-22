package Session11.Bai4;

import Session11.Bai1.DBContext;

import java.sql.ResultSet;
import java.sql.Statement;

public class Bai4 {
    public static void main(String[] args) {
        String patientName = "' OR '1'='1"; // input ví dụ
        Statement stmt = null;
        ResultSet rs = null;

        try {
            String safeName = patientName.replace("'", "")
                    .replace("\"", "")
                    .replace(";", "")
                    .replace("--", "");

            String sql = "SELECT * FROM Patients WHERE full_name = '" + safeName + "'";

            stmt = DBContext.getConnection().createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println("Benh nhan: " + rs.getString("full_name"));
            }

        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}