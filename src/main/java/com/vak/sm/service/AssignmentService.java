package com.vak.sm.service;
import com.vak.sm.model.Assignment;
import com.vak.sm.repository.AssignmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Service
public class AssignmentService {
  private final AssignmentRepository assignmentRepository;
  public AssignmentService(AssignmentRepository assignmentRepository) {
    this.assignmentRepository = assignmentRepository;
  }
  public List<Assignment> findAll() { return assignmentRepository.findAll(); }
  public Page<Assignment> findAll(Pageable pageable) { return assignmentRepository.findAll(pageable); }
  public Optional<Assignment> findById(Long id) { return assignmentRepository.findById(id); }
  public Assignment save(Assignment assignment) { return assignmentRepository.save(assignment); }
  public void deleteById(Long id) { assignmentRepository.deleteById(id); }
  public List<Assignment> findByCourseId(Long courseId) { return assignmentRepository.findByCourseId(courseId); }
  public List<Assignment> findUpcoming() { return assignmentRepository.findByDueDateAfter(LocalDate.now()); }
  public List<Assignment> findPastDue() { return assignmentRepository.findByDueDateBefore(LocalDate.now()); }
}