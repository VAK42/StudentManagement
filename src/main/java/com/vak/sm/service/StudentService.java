package com.vak.sm.service;
import com.vak.sm.model.Student;
import com.vak.sm.model.StudentStatus;
import com.vak.sm.repository.StudentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class StudentService {
 private final StudentRepository studentRepository;
 public StudentService(StudentRepository studentRepository) {
  this.studentRepository = studentRepository;
 }
 public List<Student> findAll() {
  return studentRepository.findAll();
 }
 public Page<Student> findAll(Pageable pageable) {
  return studentRepository.findAll(pageable);
 }
 public Optional<Student> findById(Long id) {
  return studentRepository.findById(id);
 }
 public List<Student> findByDepartmentId(Long departmentId) {
  return studentRepository.findByDepartmentId(departmentId);
 }
 public List<Student> findByStatus(StudentStatus status) {
  return studentRepository.findByStatus(status);
 }
 public Page<Student> search(String keyword, Pageable pageable) {
  if (keyword == null || keyword.trim().isEmpty()) {
   return studentRepository.findAll(pageable);
  }
  return studentRepository.searchByKeyword(keyword.trim(), pageable);
 }
 @CacheEvict(value = "analytics", allEntries = true)
 public Student save(Student student) {
  return studentRepository.save(student);
 }
 @CacheEvict(value = "analytics", allEntries = true)
 public void deleteById(Long id) {
  studentRepository.deleteById(id);
 }
 public boolean existsByEmail(String email) {
  return studentRepository.existsByEmail(email);
 }
 public boolean existsByStudentCode(String studentCode) {
  return studentRepository.existsByStudentCode(studentCode);
 }
 public long count() {
  return studentRepository.count();
 }
 public long countByDepartmentId(Long departmentId) {
  return studentRepository.countByDepartmentId(departmentId);
 }
 public long countByStatus(StudentStatus status) {
  return studentRepository.countByStatus(status);
 }
}