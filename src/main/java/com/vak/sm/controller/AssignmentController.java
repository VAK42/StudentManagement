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
@RequestMapping("/assignments")
public class AssignmentController {
  private final AssignmentService assignmentService;
  private final CourseService courseService;
  public AssignmentController(AssignmentService assignmentService, CourseService courseService) {
    this.assignmentService = assignmentService;
    this.courseService = courseService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Assignment> assignmentPage = assignmentService.findAll(PageRequest.of(page, size, Sort.by("dueDate")));
    model.addAttribute("assignments", assignmentPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", assignmentPage.getTotalPages());
    model.addAttribute("totalItems", assignmentPage.getTotalElements());
    return "assignmentList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("assignment", new Assignment());
    model.addAttribute("courses", courseService.findAll());
    model.addAttribute("assignmentTypes", AssignmentType.values());
    model.addAttribute("isEdit", false);
    return "assignmentForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return assignmentService.findById(id).map(assignment -> {
      model.addAttribute("assignment", assignment);
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("assignmentTypes", AssignmentType.values());
      model.addAttribute("isEdit", true);
      return "assignmentForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Assignment Not Found");
      return "redirect:/assignments";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("assignment") Assignment assignment, BindingResult result, @RequestParam Long courseId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("assignmentTypes", AssignmentType.values());
      model.addAttribute("isEdit", assignment.getId() != null);
      return "assignmentForm";
    }
    courseService.findById(courseId).ifPresent(assignment::setCourse);
    assignmentService.save(assignment);
    redirectAttributes.addFlashAttribute("successMessage", "Assignment Saved Successfully");
    return "redirect:/assignments";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    assignmentService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Assignment Deleted Successfully");
    return "redirect:/assignments";
  }
}