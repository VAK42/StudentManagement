package com.vak.sm.service;
import com.vak.sm.model.Semester;
import com.vak.sm.repository.SemesterRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class SemesterService {
 private final SemesterRepository semesterRepository;
 public SemesterService(SemesterRepository semesterRepository) {
  this.semesterRepository = semesterRepository;
 }
 public List<Semester> findAll() { return semesterRepository.findAll(); }
 public Optional<Semester> findById(Long id) { return semesterRepository.findById(id); }
 public Semester save(Semester semester) { return semesterRepository.save(semester); }
 public void deleteById(Long id) { semesterRepository.deleteById(id); }
 public Optional<Semester> findByName(String name) { return semesterRepository.findByName(name); }
 public Optional<Semester> findCurrent() { return semesterRepository.findByCurrentTrue(); }
 public boolean existsByName(String name) { return semesterRepository.existsByName(name); }
}