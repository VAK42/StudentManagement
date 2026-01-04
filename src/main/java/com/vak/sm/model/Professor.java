package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "professor")
public class Professor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "First Name Is Required")
  @Column(nullable = false)
  private String firstName;
  @NotBlank(message = "Last Name Is Required")
  @Column(nullable = false)
  private String lastName;
  @NotBlank(message = "Email Is Required")
  @Email(message = "Invalid Email Format")
  @Column(nullable = false, unique = true)
  private String email;
  @NotBlank(message = "Employee ID Is Required")
  @Column(nullable = false, unique = true)
  private String employeeCode;
  private String phone;
  private String specialization;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "departmentId")
  private Department department;
  public Professor() {}
  public Professor(String firstName, String lastName, String email, String employeeCode) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.employeeCode = employeeCode;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }
  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getEmployeeCode() { return employeeCode; }
  public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }
  public String getSpecialization() { return specialization; }
  public void setSpecialization(String specialization) { this.specialization = specialization; }
  public Department getDepartment() { return department; }
  public void setDepartment(Department department) { this.department = department; }
  public String getFullName() { return firstName + " " + lastName; }
}