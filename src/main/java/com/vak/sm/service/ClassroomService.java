package com.vak.sm.service;
import com.vak.sm.model.Classroom;
import com.vak.sm.model.RoomType;
import com.vak.sm.repository.ClassroomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class ClassroomService {
  private final ClassroomRepository classroomRepository;
  public ClassroomService(ClassroomRepository classroomRepository) {
    this.classroomRepository = classroomRepository;
  }
  public List<Classroom> findAll() {
    return classroomRepository.findAll();
  }
  public Optional<Classroom> findById(Long id) {
    return classroomRepository.findById(id);
  }
  public List<Classroom> findByBuilding(String building) {
    return classroomRepository.findByBuilding(building);
  }
  public List<Classroom> findByRoomType(RoomType roomType) {
    return classroomRepository.findByRoomType(roomType);
  }
  public Classroom save(Classroom classroom) {
    return classroomRepository.save(classroom);
  }
  public void deleteById(Long id) {
    classroomRepository.deleteById(id);
  }
  public boolean existsByRoomNumber(String roomNumber) {
    return classroomRepository.existsByRoomNumber(roomNumber);
  }
  public long count() {
    return classroomRepository.count();
  }
}