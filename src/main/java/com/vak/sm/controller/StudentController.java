package com.vak.sm.controller;
import com.vak.sm.model.Student;
import com.vak.sm.model.StudentStatus;
import com.vak.sm.service.DepartmentService;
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
@RequestMapping("/students")
public class StudentController {
  private final StudentService studentService;
  private final DepartmentService departmentService;
  public StudentController(StudentService studentService, DepartmentService departmentService) {
    this.studentService = studentService;
    this.departmentService = departmentService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "") String keyword, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Student> studentPage = studentService.search(keyword, PageRequest.of(page, size, Sort.by("lastName")));
    model.addAttribute("students", studentPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", studentPage.getTotalPages());
    model.addAttribute("totalItems", studentPage.getTotalElements());
    model.addAttribute("keyword", keyword);
    return "studentList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("student", new Student());
    model.addAttribute("departments", departmentService.findAll());
    model.addAttribute("statuses", StudentStatus.values());
    model.addAttribute("isEdit", false);
    return "studentForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return studentService.findById(id).map(student -> {
      model.addAttribute("student", student);
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("statuses", StudentStatus.values());
      model.addAttribute("isEdit", true);
      return "studentForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Student Not Found");
      return "redirect:/students";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("student") Student student, BindingResult result, @RequestParam(required = false) Long departmentId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("statuses", StudentStatus.values());
      model.addAttribute("isEdit", student.getId() != null);
      return "studentForm";
    }
    if (student.getId() == null) {
      if (studentService.existsByEmail(student.getEmail())) {
        result.rejectValue("email", "error.student", "Email Already Exists");
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("statuses", StudentStatus.values());
        model.addAttribute("isEdit", false);
        return "studentForm";
      }
      if (studentService.existsByStudentCode(student.getStudentCode())) {
        result.rejectValue("studentCode", "error.student", "Student ID Already Exists");
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("statuses", StudentStatus.values());
        model.addAttribute("isEdit", false);
        return "studentForm";
      }
    }
    if (departmentId != null) {
      departmentService.findById(departmentId).ifPresent(student::setDepartment);
    }
    studentService.save(student);
    redirectAttributes.addFlashAttribute("successMessage", "Student Saved Successfully");
    return "redirect:/students";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    studentService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Student Deleted Successfully");
    return "redirect:/students";
  }
  @GetMapping("/view/{id}")
  public String view(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return studentService.findById(id).map(student -> {
      model.addAttribute("student", student);
      return "studentView";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Student Not Found");
      return "redirect:/students";
    });
  }
}