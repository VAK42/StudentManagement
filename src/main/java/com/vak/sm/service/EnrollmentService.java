package com.vak.sm.service;
import com.vak.sm.model.Enrollment;
import com.vak.sm.model.EnrollmentStatus;
import com.vak.sm.repository.EnrollmentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class EnrollmentService {
  private final EnrollmentRepository enrollmentRepository;
  public EnrollmentService(EnrollmentRepository enrollmentRepository) {
    this.enrollmentRepository = enrollmentRepository;
  }
  public List<Enrollment> findAll() {
    return enrollmentRepository.findAll();
  }
  public Page<Enrollment> findAll(Pageable pageable) {
    return enrollmentRepository.findAll(pageable);
  }
  public Optional<Enrollment> findById(Long id) {
    return enrollmentRepository.findById(id);
  }
  public List<Enrollment> findByStudentId(Long studentId) {
    return enrollmentRepository.findByStudentId(studentId);
  }
  public List<Enrollment> findByCourseId(Long courseId) {
    return enrollmentRepository.findByCourseId(courseId);
  }
  public Page<Enrollment> findByStudentIdPaged(Long studentId, Pageable pageable) {
    return enrollmentRepository.findByStudentIdPaged(studentId, pageable);
  }
  @CacheEvict(value = "analytics", allEntries = true)
  public Enrollment save(Enrollment enrollment) {
    return enrollmentRepository.save(enrollment);
  }
  @CacheEvict(value = "analytics", allEntries = true)
  public void deleteById(Long id) {
    enrollmentRepository.deleteById(id);
  }
  public boolean existsByStudentAndCourseAndSemester(Long studentId, Long courseId, String semester) {
    return enrollmentRepository.existsByStudentIdAndCourseIdAndSemester(studentId, courseId, semester);
  }
  public long count() {
    return enrollmentRepository.count();
  }
  public long countByCourseId(Long courseId) {
    return enrollmentRepository.countByCourseId(courseId);
  }
  public long countByStatus(EnrollmentStatus status) {
    return enrollmentRepository.countByEnrollmentStatus(status);
  }
  public List<Object[]> getGradeDistribution() {
    return enrollmentRepository.countByGradeLetter();
  }
  public Double getAverageScore() {
    return enrollmentRepository.getAverageScore();
  }
  public List<Object[]> getEnrollmentsBySemester() {
    return enrollmentRepository.countBySemester();
  }
}