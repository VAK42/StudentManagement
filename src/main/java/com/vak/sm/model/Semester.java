package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
@Table(name = "semester")
public class Semester {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "Name Is Required")
  @Column(nullable = false, unique = true)
  private String name;
  @NotNull(message = "Start Date Is Required")
  @Column(nullable = false)
  private LocalDate startDate;
  @NotNull(message = "End Date Is Required")
  @Column(nullable = false)
  private LocalDate endDate;
  private boolean current = false;
  public Semester() {}
  public Semester(String name, LocalDate startDate, LocalDate endDate) {
    this.name = name;
    this.startDate = startDate;
    this.endDate = endDate;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public LocalDate getStartDate() { return startDate; }
  public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
  public LocalDate getEndDate() { return endDate; }
  public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
  public boolean isCurrent() { return current; }
  public void setCurrent(boolean current) { this.current = current; }
}