package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
@Table(name = "assignment")
public class Assignment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "Title Is Required")
  @Column(nullable = false)
  private String title;
  private String description;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "courseId", nullable = false)
  private Course course;
  @NotNull(message = "Due Date Is Required")
  @Column(nullable = false)
  private LocalDate dueDate;
  @NotNull(message = "Total Points Is Required")
  @Min(value = 1, message = "Minimum Points Is 1")
  private Integer totalPoints;
  @Enumerated(EnumType.STRING)
  private AssignmentType assignmentType = AssignmentType.HOMEWORK;
  public Assignment() {}
  public Assignment(String title, Course course, LocalDate dueDate, Integer totalPoints) {
    this.title = title;
    this.course = course;
    this.dueDate = dueDate;
    this.totalPoints = totalPoints;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public Course getCourse() { return course; }
  public void setCourse(Course course) { this.course = course; }
  public LocalDate getDueDate() { return dueDate; }
  public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
  public Integer getTotalPoints() { return totalPoints; }
  public void setTotalPoints(Integer totalPoints) { this.totalPoints = totalPoints; }
  public AssignmentType getAssignmentType() { return assignmentType; }
  public void setAssignmentType(AssignmentType assignmentType) { this.assignmentType = assignmentType; }
}