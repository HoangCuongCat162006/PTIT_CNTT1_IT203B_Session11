CREATE DATABASE IF NOT EXISTS RikkeiCare;
USE RikkeiCare;

DROP TABLE IF EXISTS Doctors;

CREATE TABLE Doctors (
    doctor_id VARCHAR(20) PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    specialty VARCHAR(100) NOT NULL,
    shift_date DATE NOT NULL
);

INSERT INTO Doctors (doctor_id, full_name, specialty, shift_date) VALUES
('D001', 'Nguyen Van An', 'Cardiology', '2025-08-01'),
('D002', 'Tran Thi Binh', 'Neurology', '2025-08-02'),
('D003', 'Le Van Cuong', 'Cardiology', '2025-08-03');

USE RikkeiCare;
SELECT * FROM Doctors;