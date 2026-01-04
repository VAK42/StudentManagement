package com.vak.sm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "classroom")
public class Classroom {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank(message = "Room Number Is Required")
  @Column(nullable = false, unique = true)
  private String roomNumber;
  @NotBlank(message = "Building Is Required")
  @Column(nullable = false)
  private String building;
  @NotNull(message = "Capacity Is Required")
  @Min(value = 1, message = "Minimum Capacity Is 1")
  private Integer capacity;
  @Enumerated(EnumType.STRING)
  private RoomType roomType = RoomType.LECTURE;
  private boolean hasProjector = true;
  private boolean hasWhiteboard = true;
  public Classroom() {}
  public Classroom(String roomNumber, String building, Integer capacity) {
    this.roomNumber = roomNumber;
    this.building = building;
    this.capacity = capacity;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getRoomNumber() { return roomNumber; }
  public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
  public String getBuilding() { return building; }
  public void setBuilding(String building) { this.building = building; }
  public Integer getCapacity() { return capacity; }
  public void setCapacity(Integer capacity) { this.capacity = capacity; }
  public RoomType getRoomType() { return roomType; }
  public void setRoomType(RoomType roomType) { this.roomType = roomType; }
  public boolean isHasProjector() { return hasProjector; }
  public void setHasProjector(boolean hasProjector) { this.hasProjector = hasProjector; }
  public boolean isHasWhiteboard() { return hasWhiteboard; }
  public void setHasWhiteboard(boolean hasWhiteboard) { this.hasWhiteboard = hasWhiteboard; }
  public String getDisplayName() { return building + " - " + roomNumber; }
}