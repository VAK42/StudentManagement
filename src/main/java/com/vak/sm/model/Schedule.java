package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "schedule")
public class Schedule {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "courseId", nullable = false)
  private Course course;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "professorId")
  private Professor professor;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "classroomId")
  private Classroom classroom;
  @NotBlank(message = "Day Of Week Is Required")
  @Column(nullable = false)
  private String dayOfWeek;
  @NotBlank(message = "Start Time Is Required")
  @Column(nullable = false)
  private String startTime;
  @NotBlank(message = "End Time Is Required")
  @Column(nullable = false)
  private String endTime;
  @NotBlank(message = "Semester Is Required")
  @Column(nullable = false)
  private String semester;
  public Schedule() {}
  public Schedule(Course course, String dayOfWeek, String startTime, String endTime, String semester) {
    this.course = course;
    this.dayOfWeek = dayOfWeek;
    this.startTime = startTime;
    this.endTime = endTime;
    this.semester = semester;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Course getCourse() { return course; }
  public void setCourse(Course course) { this.course = course; }
  public Professor getProfessor() { return professor; }
  public void setProfessor(Professor professor) { this.professor = professor; }
  public Classroom getClassroom() { return classroom; }
  public void setClassroom(Classroom classroom) { this.classroom = classroom; }
  public String getDayOfWeek() { return dayOfWeek; }
  public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
  public String getStartTime() { return startTime; }
  public void setStartTime(String startTime) { this.startTime = startTime; }
  public String getEndTime() { return endTime; }
  public void setEndTime(String endTime) { this.endTime = endTime; }
  public String getSemester() { return semester; }
  public void setSemester(String semester) { this.semester = semester; }
  public String getTimeSlot() { return startTime + " - " + endTime; }
}