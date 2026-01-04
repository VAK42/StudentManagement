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
@RequestMapping("/attendance")
public class AttendanceController {
  private final AttendanceService attendanceService;
  private final StudentService studentService;
  private final CourseService courseService;
  public AttendanceController(AttendanceService attendanceService, StudentService studentService, CourseService courseService) {
    this.attendanceService = attendanceService;
    this.studentService = studentService;
    this.courseService = courseService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, Model model) {
    Page<Attendance> attendancePage = attendanceService.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "attendanceDate")));
    model.addAttribute("attendanceList", attendancePage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", attendancePage.getTotalPages());
    model.addAttribute("totalItems", attendancePage.getTotalElements());
    return "attendanceList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("attendance", new Attendance());
    model.addAttribute("students", studentService.findAll());
    model.addAttribute("courses", courseService.findAll());
    model.addAttribute("statuses", AttendanceStatus.values());
    model.addAttribute("isEdit", false);
    return "attendanceForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return attendanceService.findById(id).map(attendance -> {
      model.addAttribute("attendance", attendance);
      model.addAttribute("students", studentService.findAll());
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("statuses", AttendanceStatus.values());
      model.addAttribute("isEdit", true);
      return "attendanceForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Attendance Record Not Found");
      return "redirect:/attendance";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("attendance") Attendance attendance, BindingResult result, @RequestParam Long studentId, @RequestParam Long courseId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("students", studentService.findAll());
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("statuses", AttendanceStatus.values());
      model.addAttribute("isEdit", attendance.getId() != null);
      return "attendanceForm";
    }
    studentService.findById(studentId).ifPresent(attendance::setStudent);
    courseService.findById(courseId).ifPresent(attendance::setCourse);
    attendanceService.save(attendance);
    redirectAttributes.addFlashAttribute("successMessage", "Attendance Record Saved Successfully");
    return "redirect:/attendance";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    attendanceService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Attendance Record Deleted Successfully");
    return "redirect:/attendance";
  }
}