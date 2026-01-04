package com.vak.sm.service;
import com.vak.sm.model.Course;
import com.vak.sm.repository.CourseRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class CourseService {
  private final CourseRepository courseRepository;
  public CourseService(CourseRepository courseRepository) {
    this.courseRepository = courseRepository;
  }
  @Cacheable("courses")
  public List<Course> findAll() {
    return courseRepository.findAll();
  }
  public Page<Course> findAll(Pageable pageable) {
    return courseRepository.findAll(pageable);
  }
  public Optional<Course> findById(Long id) {
    return courseRepository.findById(id);
  }
  public List<Course> findByDepartmentId(Long departmentId) {
    return courseRepository.findByDepartmentId(departmentId);
  }
  public Page<Course> search(String keyword, Pageable pageable) {
    if (keyword == null || keyword.trim().isEmpty()) {
      return courseRepository.findAll(pageable);
    }
    return courseRepository.searchByKeyword(keyword.trim(), pageable);
  }
  @CacheEvict(value = {"courses", "analytics"}, allEntries = true)
  public Course save(Course course) {
    return courseRepository.save(course);
  }
  @CacheEvict(value = {"courses", "analytics"}, allEntries = true)
  public void deleteById(Long id) {
    courseRepository.deleteById(id);
  }
  public boolean existsByCode(String code) {
    return courseRepository.existsByCode(code);
  }
  public long count() {
    return courseRepository.count();
  }
  public long countByDepartmentId(Long departmentId) {
    return courseRepository.countByDepartmentId(departmentId);
  }
}