package Session11.Bai5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DoctorDAO {

    public ArrayList<Doctor> getAllDoctors() {
        ArrayList<Doctor> list = new ArrayList<>();
        String sql = "SELECT doctor_id, full_name, specialty, shift_date FROM Doctors";

        try (
                Connection conn = DBContext.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                Doctor d = new Doctor(
                        rs.getString("doctor_id"),
                        rs.getString("full_name"),
                        rs.getString("specialty"),
                        rs.getString("shift_date")
                );
                list.add(d);
            }
        } catch (Exception e) {
            System.out.println("Loi lay danh sach bac si: " + e.getMessage());
        }

        return list;
    }

    public boolean existsById(String doctorId) {
        String sql = "SELECT * FROM Doctors WHERE doctor_id = ?";

        try (
                Connection conn = DBContext.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setString(1, doctorId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Loi kiem tra ma bac si: " + e.getMessage());
        }

        return false;
    }

    public boolean addDoctor(Doctor doctor) {
        String sql = "INSERT INTO Doctors(doctor_id, full_name, specialty, shift_date) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = DBContext.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setString(1, doctor.getDoctorId());
            ps.setString(2, doctor.getFullName());
            ps.setString(3, doctor.getSpecialty());
            ps.setString(4, doctor.getShiftDate());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Loi them bac si: " + e.getMessage());
        }

        return false;
    }

    public void statisticBySpecialty() {
        String sql = "SELECT specialty, COUNT(*) AS total FROM Doctors GROUP BY specialty";

        try (
                Connection conn = DBContext.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            System.out.println("=== THONG KE CHUYEN KHOA ===");
            while (rs.next()) {
                System.out.println(
                        rs.getString("specialty") + ": " + rs.getInt("total")
                );
            }
        } catch (Exception e) {
            System.out.println("Loi thong ke: " + e.getMessage());
        }
    }
}