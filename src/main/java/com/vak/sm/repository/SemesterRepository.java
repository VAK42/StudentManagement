package com.vak.sm.repository;
import com.vak.sm.model.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface SemesterRepository extends JpaRepository<Semester, Long> {
  Optional<Semester> findByName(String name);
  Optional<Semester> findByCurrentTrue();
  boolean existsByName(String name);
}