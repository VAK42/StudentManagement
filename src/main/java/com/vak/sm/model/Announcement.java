package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "announcement")
public class Announcement {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "Title Is Required")
  @Column(nullable = false)
  private String title;
  @NotBlank(message = "Content Is Required")
  @Column(nullable = false, length = 2000)
  private String content;
  @Enumerated(EnumType.STRING)
  private AnnouncementPriority priority = AnnouncementPriority.NORMAL;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "departmentId")
  private Department department;
  @Column(nullable = false)
  private LocalDateTime createdAt = LocalDateTime.now();
  private LocalDateTime expiresAt;
  private boolean pinned = false;
  public Announcement() {}
  public Announcement(String title, String content) {
    this.title = title;
    this.content = content;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public AnnouncementPriority getPriority() { return priority; }
  public void setPriority(AnnouncementPriority priority) { this.priority = priority; }
  public Department getDepartment() { return department; }
  public void setDepartment(Department department) { this.department = department; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public LocalDateTime getExpiresAt() { return expiresAt; }
  public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }
  public boolean isPinned() { return pinned; }
  public void setPinned(boolean pinned) { this.pinned = pinned; }
}