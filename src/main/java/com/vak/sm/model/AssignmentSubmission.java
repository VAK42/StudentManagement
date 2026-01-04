package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "assignmentSubmission")
public class AssignmentSubmission {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "assignmentId", nullable = false)
  private Assignment assignment;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "studentId", nullable = false)
  private Student student;
  private Double pointsEarned;
  private String feedback;
  @Enumerated(EnumType.STRING)
  private SubmissionStatus submissionStatus = SubmissionStatus.PENDING;
  public AssignmentSubmission() {}
  public AssignmentSubmission(Assignment assignment, Student student) {
    this.assignment = assignment;
    this.student = student;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Assignment getAssignment() { return assignment; }
  public void setAssignment(Assignment assignment) { this.assignment = assignment; }
  public Student getStudent() { return student; }
  public void setStudent(Student student) { this.student = student; }
  public Double getPointsEarned() { return pointsEarned; }
  public void setPointsEarned(Double pointsEarned) { this.pointsEarned = pointsEarned; }
  public String getFeedback() { return feedback; }
  public void setFeedback(String feedback) { this.feedback = feedback; }
  public SubmissionStatus getSubmissionStatus() { return submissionStatus; }
  public void setSubmissionStatus(SubmissionStatus submissionStatus) { this.submissionStatus = submissionStatus; }
  public Double getPercentage() {
    if (pointsEarned != null && assignment != null && assignment.getTotalPoints() > 0) {
      return (pointsEarned / assignment.getTotalPoints()) * 100;
    }
    return null;
  }
}