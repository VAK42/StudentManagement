package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "enrollment", uniqueConstraints = @UniqueConstraint(columnNames = {"studentId", "courseId", "semester"}))
public class Enrollment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "studentId", nullable = false)
  private Student student;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "courseId", nullable = false)
  private Course course;
  @NotBlank(message = "Semester Is Required")
  @Column(nullable = false)
  private String semester;
  @Min(value = 0, message = "Score Must Be At Least 0")
  @Max(value = 100, message = "Score Must Be At Most 100")
  private Double score;
  private String gradeLetter;
  @Enumerated(EnumType.STRING)
  private EnrollmentStatus enrollmentStatus = EnrollmentStatus.ENROLLED;
  public Enrollment() {}
  public Enrollment(Student student, Course course, String semester) {
    this.student = student;
    this.course = course;
    this.semester = semester;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Student getStudent() { return student; }
  public void setStudent(Student student) { this.student = student; }
  public Course getCourse() { return course; }
  public void setCourse(Course course) { this.course = course; }
  public String getSemester() { return semester; }
  public void setSemester(String semester) { this.semester = semester; }
  public Double getScore() { return score; }
  public void setScore(Double score) { this.score = score; calculateGradeLetter(); }
  public String getGradeLetter() { return gradeLetter; }
  public void setGradeLetter(String gradeLetter) { this.gradeLetter = gradeLetter; }
  public EnrollmentStatus getEnrollmentStatus() { return enrollmentStatus; }
  public void setEnrollmentStatus(EnrollmentStatus enrollmentStatus) { this.enrollmentStatus = enrollmentStatus; }
  private void calculateGradeLetter() {
    if (score == null) { gradeLetter = null; return; }
    if (score >= 90) gradeLetter = "A";
    else if (score >= 80) gradeLetter = "B";
    else if (score >= 70) gradeLetter = "C";
    else if (score >= 60) gradeLetter = "D";
    else gradeLetter = "F";
  }
}