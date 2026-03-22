package Session11.Bai3;

import Session11.Bai1.DBContext;

import java.sql.PreparedStatement;

public class Bai3 {
    public static void main(String[] args) {
        String inputId = "Bed_999"; // ví dụ mã giường nhập vào
        PreparedStatement ps = null;

        try {
            String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";
            ps = DBContext.getConnection().prepareStatement(sql);
            ps.setString(1, "Occupied");
            ps.setString(2, inputId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Cap nhat giuong benh thanh cong");
            } else {
                System.out.println("Khong tim thay ma giuong: " + inputId);
            }

        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}