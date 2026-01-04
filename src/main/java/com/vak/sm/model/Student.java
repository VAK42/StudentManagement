package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
@Table(name = "student")
public class Student {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "First Name Is Required")
  @Size(min = 1, max = 50)
  @Column(nullable = false)
  private String firstName;
  @NotBlank(message = "Last Name Is Required")
  @Size(min = 1, max = 50)
  @Column(nullable = false)
  private String lastName;
  @NotBlank(message = "Email Is Required")
  @Email(message = "Invalid Email Format")
  @Column(nullable = false, unique = true)
  private String email;
  @NotBlank(message = "Student ID Is Required")
  @Column(nullable = false, unique = true)
  private String studentCode;
  private LocalDate dateOfBirth;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "departmentId")
  private Department department;
  @Enumerated(EnumType.STRING)
  private StudentStatus status = StudentStatus.ACTIVE;
  public Student() {}
  public Student(String firstName, String lastName, String email, String studentCode, Department department) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.studentCode = studentCode;
    this.department = department;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }
  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getStudentCode() { return studentCode; }
  public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
  public LocalDate getDateOfBirth() { return dateOfBirth; }
  public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
  public Department getDepartment() { return department; }
  public void setDepartment(Department department) { this.department = department; }
  public StudentStatus getStatus() { return status; }
  public void setStatus(StudentStatus status) { this.status = status; }
  public String getFullName() { return firstName + " " + lastName; }
}