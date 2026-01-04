package com.vak.sm.service;
import com.vak.sm.model.Professor;
import com.vak.sm.repository.ProfessorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class ProfessorService {
 private final ProfessorRepository professorRepository;
 public ProfessorService(ProfessorRepository professorRepository) {
  this.professorRepository = professorRepository;
 }
 public List<Professor> findAll() {
  return professorRepository.findAll();
 }
 public Page<Professor> findAll(Pageable pageable) {
  return professorRepository.findAll(pageable);
 }
 public Optional<Professor> findById(Long id) {
  return professorRepository.findById(id);
 }
 public Page<Professor> search(String keyword, Pageable pageable) {
  if (keyword == null || keyword.trim().isEmpty()) {
   return professorRepository.findAll(pageable);
  }
  return professorRepository.searchByKeyword(keyword.trim(), pageable);
 }
 public Professor save(Professor professor) {
  return professorRepository.save(professor);
 }
 public void deleteById(Long id) {
  professorRepository.deleteById(id);
 }
 public boolean existsByEmail(String email) {
  return professorRepository.existsByEmail(email);
 }
 public long count() {
  return professorRepository.count();
 }
}