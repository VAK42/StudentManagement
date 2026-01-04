package com.vak.sm.repository;
import com.vak.sm.model.Announcement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
  List<Announcement> findByDepartmentId(Long departmentId);
  List<Announcement> findByPinnedTrue();
  Page<Announcement> findByDepartmentIdOrDepartmentIsNull(Long departmentId, Pageable pageable);
  List<Announcement> findByExpiresAtAfterOrExpiresAtIsNullOrderByPinnedDescCreatedAtDesc(LocalDateTime now);
}