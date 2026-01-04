package com.vak.sm.repository;
import com.vak.sm.model.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
  List<Schedule> findByCourseId(Long courseId);
  List<Schedule> findByProfessorId(Long professorId);
  List<Schedule> findByClassroomId(Long classroomId);
  List<Schedule> findBySemester(String semester);
  List<Schedule> findByDayOfWeek(String dayOfWeek);
  Page<Schedule> findBySemester(String semester, Pageable pageable);
}