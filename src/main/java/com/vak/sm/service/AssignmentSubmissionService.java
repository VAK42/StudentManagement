package com.vak.sm.service;
import com.vak.sm.model.AssignmentSubmission;
import com.vak.sm.repository.AssignmentSubmissionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class AssignmentSubmissionService {
  private final AssignmentSubmissionRepository submissionRepository;
  public AssignmentSubmissionService(AssignmentSubmissionRepository submissionRepository) {
    this.submissionRepository = submissionRepository;
  }
  public List<AssignmentSubmission> findAll() { return submissionRepository.findAll(); }
  public Page<AssignmentSubmission> findAll(Pageable pageable) { return submissionRepository.findAll(pageable); }
  public Optional<AssignmentSubmission> findById(Long id) { return submissionRepository.findById(id); }
  public AssignmentSubmission save(AssignmentSubmission submission) { return submissionRepository.save(submission); }
  public void deleteById(Long id) { submissionRepository.deleteById(id); }
  public List<AssignmentSubmission> findByAssignmentId(Long assignmentId) { return submissionRepository.findByAssignmentId(assignmentId); }
  public List<AssignmentSubmission> findByStudentId(Long studentId) { return submissionRepository.findByStudentId(studentId); }
  public Optional<AssignmentSubmission> findByAssignmentAndStudent(Long assignmentId, Long studentId) { return submissionRepository.findByAssignmentIdAndStudentId(assignmentId, studentId); }
}