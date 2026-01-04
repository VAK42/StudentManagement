package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "department")
public class Department {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "Department Name Is Required")
  @Size(min = 2, max = 100)
  @Column(nullable = false)
  private String name;
  @NotBlank(message = "Department Code Is Required")
  @Size(min = 2, max = 10)
  @Column(nullable = false, unique = true)
  private String code;
  public Department() {}
  public Department(String name, String code) {
    this.name = name;
    this.code = code;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getCode() { return code; }
  public void setCode(String code) { this.code = code; }
}