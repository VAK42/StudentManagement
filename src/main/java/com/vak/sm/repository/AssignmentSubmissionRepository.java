package com.vak.sm.repository;
import com.vak.sm.model.AssignmentSubmission;
import com.vak.sm.model.SubmissionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface AssignmentSubmissionRepository extends JpaRepository<AssignmentSubmission, Long> {
  List<AssignmentSubmission> findByAssignmentId(Long assignmentId);
  List<AssignmentSubmission> findByStudentId(Long studentId);
  Optional<AssignmentSubmission> findByAssignmentIdAndStudentId(Long assignmentId, Long studentId);
  Page<AssignmentSubmission> findByAssignmentId(Long assignmentId, Pageable pageable);
  long countByAssignmentIdAndSubmissionStatus(Long assignmentId, SubmissionStatus status);
  @Query("SELECT AVG(s.pointsEarned) FROM AssignmentSubmission s WHERE s.assignment.id = :assignmentId AND s.pointsEarned IS NOT NULL")
  Double getAverageScoreByAssignment(Long assignmentId);
}