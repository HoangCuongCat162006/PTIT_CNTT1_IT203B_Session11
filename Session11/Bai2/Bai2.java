
package Session11.Bai2;

import Session11.Bai1.DBContext;

import java.sql.ResultSet;
import java.sql.Statement;

public class Bai2 {
    public static void main(String[] args) {
        Statement stmt = null;
        ResultSet rs = null;

        try {
            stmt = DBContext.getConnection().createStatement();
            rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");

            while (rs.next()) {
                String name = rs.getString("medicine_name");
                int stock = rs.getInt("stock");

                System.out.println("Thuoc: " + name + " - So luong ton: " + stock);
            }

        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}