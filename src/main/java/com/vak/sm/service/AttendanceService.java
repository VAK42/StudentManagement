package com.vak.sm.service;
import com.vak.sm.model.Attendance;
import com.vak.sm.model.AttendanceStatus;
import com.vak.sm.repository.AttendanceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Service
public class AttendanceService {
  private final AttendanceRepository attendanceRepository;
  public AttendanceService(AttendanceRepository attendanceRepository) {
    this.attendanceRepository = attendanceRepository;
  }
  public List<Attendance> findAll() { return attendanceRepository.findAll(); }
  public Page<Attendance> findAll(Pageable pageable) { return attendanceRepository.findAll(pageable); }
  public Optional<Attendance> findById(Long id) { return attendanceRepository.findById(id); }
  public Attendance save(Attendance attendance) { return attendanceRepository.save(attendance); }
  public void deleteById(Long id) { attendanceRepository.deleteById(id); }
  public List<Attendance> findByStudentId(Long studentId) { return attendanceRepository.findByStudentId(studentId); }
  public List<Attendance> findByCourseId(Long courseId) { return attendanceRepository.findByCourseId(courseId); }
  public List<Attendance> findByDate(LocalDate date) { return attendanceRepository.findByAttendanceDate(date); }
  public long countByStudentAndStatus(Long studentId, AttendanceStatus status) { return attendanceRepository.countByStudentIdAndStatus(studentId, status); }
}