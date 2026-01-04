package com.vak.sm.controller;
import com.vak.sm.model.Department;
import com.vak.sm.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/departments")
public class DepartmentController {
  private final DepartmentService departmentService;
  public DepartmentController(DepartmentService departmentService) {
    this.departmentService = departmentService;
  }
  @GetMapping
  public String list(Model model) {
    model.addAttribute("departments", departmentService.findAll());
    return "departmentList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("department", new Department());
    model.addAttribute("isEdit", false);
    return "departmentForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return departmentService.findById(id).map(department -> {
      model.addAttribute("department", department);
      model.addAttribute("isEdit", true);
      return "departmentForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Department Not Found");
      return "redirect:/departments";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("department") Department department, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("isEdit", department.getId() != null);
      return "departmentForm";
    }
    if (department.getId() == null && departmentService.existsByCode(department.getCode())) {
      result.rejectValue("code", "error.department", "Department Code Already Exists");
      model.addAttribute("isEdit", false);
      return "departmentForm";
    }
    departmentService.save(department);
    redirectAttributes.addFlashAttribute("successMessage", "Department Saved Successfully");
    return "redirect:/departments";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    departmentService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Department Deleted Successfully");
    return "redirect:/departments";
  }
}