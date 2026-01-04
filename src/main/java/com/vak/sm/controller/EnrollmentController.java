package com.vak.sm.controller;
import com.vak.sm.model.Enrollment;
import com.vak.sm.service.CourseService;
import com.vak.sm.service.EnrollmentService;
import com.vak.sm.service.StudentService;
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
@RequestMapping("/enrollments")
public class EnrollmentController {
  private final EnrollmentService enrollmentService;
  private final StudentService studentService;
  private final CourseService courseService;
  public EnrollmentController(EnrollmentService enrollmentService, StudentService studentService, CourseService courseService) {
    this.enrollmentService = enrollmentService;
    this.studentService = studentService;
    this.courseService = courseService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Enrollment> enrollmentPage = enrollmentService.findAll(PageRequest.of(page, size, Sort.by("id").descending()));
    model.addAttribute("enrollments", enrollmentPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", enrollmentPage.getTotalPages());
    model.addAttribute("totalItems", enrollmentPage.getTotalElements());
    return "enrollmentList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("enrollment", new Enrollment());
    model.addAttribute("students", studentService.findAll());
    model.addAttribute("courses", courseService.findAll());
    model.addAttribute("statuses", com.vak.sm.model.EnrollmentStatus.values());
    model.addAttribute("isEdit", false);
    return "enrollmentForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return enrollmentService.findById(id).map(enrollment -> {
      model.addAttribute("enrollment", enrollment);
      model.addAttribute("students", studentService.findAll());
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("statuses", com.vak.sm.model.EnrollmentStatus.values());
      model.addAttribute("isEdit", true);
      return "enrollmentForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Enrollment Not Found");
      return "redirect:/enrollments";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("enrollment") Enrollment enrollment, BindingResult result, @RequestParam Long studentId, @RequestParam Long courseId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("students", studentService.findAll());
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("isEdit", enrollment.getId() != null);
      return "enrollmentForm";
    }
    if (enrollment.getId() == null && enrollmentService.existsByStudentAndCourseAndSemester(studentId, courseId, enrollment.getSemester())) {
      result.rejectValue("semester", "error.enrollment", "Student Already Enrolled In This Course For This Semester");
      model.addAttribute("students", studentService.findAll());
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("isEdit", false);
      return "enrollmentForm";
    }
    studentService.findById(studentId).ifPresent(enrollment::setStudent);
    courseService.findById(courseId).ifPresent(enrollment::setCourse);
    enrollmentService.save(enrollment);
    redirectAttributes.addFlashAttribute("successMessage", "Enrollment Saved Successfully");
    return "redirect:/enrollments";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    enrollmentService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Enrollment Deleted Successfully");
    return "redirect:/enrollments";
  }
  @GetMapping("/grade/{id}")
  public String showGradeForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return enrollmentService.findById(id).map(enrollment -> {
      model.addAttribute("enrollment", enrollment);
      return "enrollmentGrade";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Enrollment Not Found");
      return "redirect:/enrollments";
    });
  }
  @PostMapping("/grade/{id}")
  public String saveGrade(@PathVariable Long id, @RequestParam Double score, @RequestParam(required = false) com.vak.sm.model.EnrollmentStatus enrollmentStatus, RedirectAttributes redirectAttributes) {
    enrollmentService.findById(id).ifPresent(enrollment -> {
      enrollment.setScore(score);
      if (enrollmentStatus != null) {
        enrollment.setEnrollmentStatus(enrollmentStatus);
      }
      enrollmentService.save(enrollment);
    });
    redirectAttributes.addFlashAttribute("successMessage", "Grade Saved Successfully");
    return "redirect:/enrollments";
  }
}