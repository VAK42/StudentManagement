package com.vak.sm.controller;
import com.vak.sm.model.Course;
import com.vak.sm.service.CourseService;
import com.vak.sm.service.DepartmentService;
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
@RequestMapping("/courses")
public class CourseController {
  private final CourseService courseService;
  private final DepartmentService departmentService;
  public CourseController(CourseService courseService, DepartmentService departmentService) {
    this.courseService = courseService;
    this.departmentService = departmentService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "") String keyword, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Course> coursePage = courseService.search(keyword, PageRequest.of(page, size, Sort.by("title")));
    model.addAttribute("courses", coursePage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", coursePage.getTotalPages());
    model.addAttribute("totalItems", coursePage.getTotalElements());
    model.addAttribute("keyword", keyword);
    return "courseList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("course", new Course());
    model.addAttribute("departments", departmentService.findAll());
    model.addAttribute("isEdit", false);
    return "courseForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return courseService.findById(id).map(course -> {
      model.addAttribute("course", course);
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("isEdit", true);
      return "courseForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Course Not Found");
      return "redirect:/courses";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("course") Course course, BindingResult result, @RequestParam(required = false) Long departmentId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("isEdit", course.getId() != null);
      return "courseForm";
    }
    if (course.getId() == null && courseService.existsByCode(course.getCode())) {
      result.rejectValue("code", "error.course", "Course Code Already Exists");
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("isEdit", false);
      return "courseForm";
    }
    if (departmentId != null) {
      departmentService.findById(departmentId).ifPresent(course::setDepartment);
    }
    courseService.save(course);
    redirectAttributes.addFlashAttribute("successMessage", "Course Saved Successfully");
    return "redirect:/courses";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    courseService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Course Deleted Successfully");
    return "redirect:/courses";
  }
}