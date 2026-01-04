package com.vak.sm.controller;
import com.vak.sm.model.Semester;
import com.vak.sm.service.SemesterService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/semesters")
public class SemesterController {
  private final SemesterService semesterService;
  public SemesterController(SemesterService semesterService) {
    this.semesterService = semesterService;
  }
  @GetMapping
  public String list(Model model) {
    model.addAttribute("semesters", semesterService.findAll());
    return "semesterList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("semester", new Semester());
    model.addAttribute("isEdit", false);
    return "semesterForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return semesterService.findById(id).map(semester -> {
      model.addAttribute("semester", semester);
      model.addAttribute("isEdit", true);
      return "semesterForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Semester Not Found");
      return "redirect:/semesters";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("semester") Semester semester, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("isEdit", semester.getId() != null);
      return "semesterForm";
    }
    if (semester.getId() == null && semesterService.existsByName(semester.getName())) {
      result.rejectValue("name", "error.semester", "Semester Name Already Exists");
      model.addAttribute("isEdit", false);
      return "semesterForm";
    }
    semesterService.save(semester);
    redirectAttributes.addFlashAttribute("successMessage", "Semester Saved Successfully");
    return "redirect:/semesters";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    semesterService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Semester Deleted Successfully");
    return "redirect:/semesters";
  }
}