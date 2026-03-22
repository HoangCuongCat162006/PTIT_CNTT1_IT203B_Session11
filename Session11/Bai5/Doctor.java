package Session11.Bai5;

public class Doctor {
    private String doctorId;
    private String fullName;
    private String specialty;
    private String shiftDate;

    public Doctor() {
    }

    public Doctor(String doctorId, String fullName, String specialty, String shiftDate) {
        this.doctorId = doctorId;
        this.fullName = fullName;
        this.specialty = specialty;
        this.shiftDate = shiftDate;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getShiftDate() {
        return shiftDate;
    }

    public void setShiftDate(String shiftDate) {
        this.shiftDate = shiftDate;
    }
}