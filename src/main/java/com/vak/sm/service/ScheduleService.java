package com.vak.sm.service;
import com.vak.sm.model.Schedule;
import com.vak.sm.repository.ScheduleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class ScheduleService {
 private final ScheduleRepository scheduleRepository;
 public ScheduleService(ScheduleRepository scheduleRepository) {
  this.scheduleRepository = scheduleRepository;
 }
 public List<Schedule> findAll() {
  return scheduleRepository.findAll();
 }
 public Page<Schedule> findAll(Pageable pageable) {
  return scheduleRepository.findAll(pageable);
 }
 public Optional<Schedule> findById(Long id) {
  return scheduleRepository.findById(id);
 }
 public List<Schedule> findByCourseId(Long courseId) {
  return scheduleRepository.findByCourseId(courseId);
 }
 public List<Schedule> findByProfessorId(Long professorId) {
  return scheduleRepository.findByProfessorId(professorId);
 }
 public Page<Schedule> findBySemester(String semester, Pageable pageable) {
  return scheduleRepository.findBySemester(semester, pageable);
 }
 public Schedule save(Schedule schedule) {
  return scheduleRepository.save(schedule);
 }
 public void deleteById(Long id) {
  scheduleRepository.deleteById(id);
 }
 public long count() {
  return scheduleRepository.count();
 }
}