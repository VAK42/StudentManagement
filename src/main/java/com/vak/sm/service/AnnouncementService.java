package com.vak.sm.service;
import com.vak.sm.model.Announcement;
import com.vak.sm.repository.AnnouncementRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class AnnouncementService {
  private final AnnouncementRepository announcementRepository;
  public AnnouncementService(AnnouncementRepository announcementRepository) {
    this.announcementRepository = announcementRepository;
  }
  public List<Announcement> findAll() { return announcementRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")); }
  public Page<Announcement> findAll(Pageable pageable) { return announcementRepository.findAll(pageable); }
  public Optional<Announcement> findById(Long id) { return announcementRepository.findById(id); }
  public Announcement save(Announcement announcement) { return announcementRepository.save(announcement); }
  public void deleteById(Long id) { announcementRepository.deleteById(id); }
  public List<Announcement> findPinned() { return announcementRepository.findByPinnedTrue(); }
  public List<Announcement> findActive() { return announcementRepository.findByExpiresAtAfterOrExpiresAtIsNullOrderByPinnedDescCreatedAtDesc(LocalDateTime.now()); }
}