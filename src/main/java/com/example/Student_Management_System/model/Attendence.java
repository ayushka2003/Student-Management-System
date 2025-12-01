package com.example.Student_Management_System.model;

import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Attendence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int rollNo;          // ✅ int type
    private String status;
    private LocalDate date;
    private Long studentId;      // ✅ Long type
    private Long teacherId;       // ✅ int type

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getRollNo() { return rollNo; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

    @Override
    public String toString() {
        return "Attendence [id=" + id + ", rollNo=" + rollNo + ", status=" + status + ", date=" + date + "]";
    }
}
