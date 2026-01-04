package com.vak.sm.service;
import com.vak.sm.model.Department;
import com.vak.sm.repository.DepartmentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class DepartmentService {
  private final DepartmentRepository departmentRepository;
  public DepartmentService(DepartmentRepository departmentRepository) {
    this.departmentRepository = departmentRepository;
  }
  @Cacheable("departments")
  public List<Department> findAll() {
    return departmentRepository.findAll();
  }
  public Optional<Department> findById(Long id) {
    return departmentRepository.findById(id);
  }
  public Optional<Department> findByCode(String code) {
    return departmentRepository.findByCode(code);
  }
  @CacheEvict(value = "departments", allEntries = true)
  public Department save(Department department) {
    return departmentRepository.save(department);
  }
  @CacheEvict(value = "departments", allEntries = true)
  public void deleteById(Long id) {
    departmentRepository.deleteById(id);
  }
  public boolean existsByCode(String code) {
    return departmentRepository.existsByCode(code);
  }
  public long count() {
    return departmentRepository.count();
  }
}