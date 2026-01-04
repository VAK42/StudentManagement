package com.vak.sm.controller;
import com.vak.sm.model.*;
import com.vak.sm.service.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/announcements")
public class AnnouncementController {
  private final AnnouncementService announcementService;
  private final DepartmentService departmentService;
  public AnnouncementController(AnnouncementService announcementService, DepartmentService departmentService) {
    this.announcementService = announcementService;
    this.departmentService = departmentService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Announcement> announcementPage = announcementService.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt")));
    model.addAttribute("announcements", announcementPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", announcementPage.getTotalPages());
    model.addAttribute("totalItems", announcementPage.getTotalElements());
    return "announcementList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("announcement", new Announcement());
    model.addAttribute("departments", departmentService.findAll());
    model.addAttribute("priorities", AnnouncementPriority.values());
    model.addAttribute("isEdit", false);
    return "announcementForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return announcementService.findById(id).map(announcement -> {
      model.addAttribute("announcement", announcement);
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("priorities", AnnouncementPriority.values());
      model.addAttribute("isEdit", true);
      return "announcementForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Announcement Not Found");
      return "redirect:/announcements";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("announcement") Announcement announcement, BindingResult result, @RequestParam(required = false) Long departmentId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("priorities", AnnouncementPriority.values());
      model.addAttribute("isEdit", announcement.getId() != null);
      return "announcementForm";
    }
    if (departmentId != null) { departmentService.findById(departmentId).ifPresent(announcement::setDepartment); }
    announcementService.save(announcement);
    redirectAttributes.addFlashAttribute("successMessage", "Announcement Saved Successfully");
    return "redirect:/announcements";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    announcementService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Announcement Deleted Successfully");
    return "redirect:/announcements";
  }
}