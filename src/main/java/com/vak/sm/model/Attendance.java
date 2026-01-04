package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
@Table(name = "attendance")
public class Attendance {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "studentId", nullable = false)
  private Student student;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "courseId", nullable = false)
  private Course course;
  @NotNull(message = "Date Is Required")
  @Column(nullable = false)
  private LocalDate attendanceDate;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AttendanceStatus status = AttendanceStatus.PRESENT;
  private String remarks;
  public Attendance() {}
  public Attendance(Student student, Course course, LocalDate attendanceDate, AttendanceStatus status) {
    this.student = student;
    this.course = course;
    this.attendanceDate = attendanceDate;
    this.status = status;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Student getStudent() { return student; }
  public void setStudent(Student student) { this.student = student; }
  public Course getCourse() { return course; }
  public void setCourse(Course course) { this.course = course; }
  public LocalDate getAttendanceDate() { return attendanceDate; }
  public void setAttendanceDate(LocalDate attendanceDate) { this.attendanceDate = attendanceDate; }
  public AttendanceStatus getStatus() { return status; }
  public void setStatus(AttendanceStatus status) { this.status = status; }
  public String getRemarks() { return remarks; }
  public void setRemarks(String remarks) { this.remarks = remarks; }
}