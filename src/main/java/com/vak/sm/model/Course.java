package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "course")
public class Course {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "Course Title Is Required")
  @Size(min = 2, max = 150)
  @Column(nullable = false)
  private String title;
  @NotBlank(message = "Course Code Is Required")
  @Size(min = 2, max = 15)
  @Column(nullable = false, unique = true)
  private String code;
  @NotNull(message = "Credits Are Required")
  @Min(value = 1, message = "Minimum 1 Credit")
  @Max(value = 12, message = "Maximum 12 Credits")
  private Integer credits;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "departmentId")
  private Department department;
  public Course() {}
  public Course(String title, String code, Integer credits, Department department) {
    this.title = title;
    this.code = code;
    this.credits = credits;
    this.department = department;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getCode() { return code; }
  public void setCode(String code) { this.code = code; }
  public Integer getCredits() { return credits; }
  public void setCredits(Integer credits) { this.credits = credits; }
  public Department getDepartment() { return department; }
  public void setDepartment(Department department) { this.department = department; }
}