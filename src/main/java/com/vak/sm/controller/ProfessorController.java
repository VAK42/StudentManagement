package com.vak.sm.controller;
import com.vak.sm.model.Professor;
import com.vak.sm.service.DepartmentService;
import com.vak.sm.service.ProfessorService;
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
@RequestMapping("/professors")
public class ProfessorController {
  private final ProfessorService professorService;
  private final DepartmentService departmentService;
  public ProfessorController(ProfessorService professorService, DepartmentService departmentService) {
    this.professorService = professorService;
    this.departmentService = departmentService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "") String keyword, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Professor> professorPage = professorService.search(keyword, PageRequest.of(page, size, Sort.by("lastName")));
    model.addAttribute("professors", professorPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", professorPage.getTotalPages());
    model.addAttribute("totalItems", professorPage.getTotalElements());
    model.addAttribute("keyword", keyword);
    return "professorList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("professor", new Professor());
    model.addAttribute("departments", departmentService.findAll());
    model.addAttribute("isEdit", false);
    return "professorForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return professorService.findById(id).map(professor -> {
      model.addAttribute("professor", professor);
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("isEdit", true);
      return "professorForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Professor Not Found");
      return "redirect:/professors";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("professor") Professor professor, BindingResult result, @RequestParam(required = false) Long departmentId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("departments", departmentService.findAll());
      model.addAttribute("isEdit", professor.getId() != null);
      return "professorForm";
    }
    if (departmentId != null) {
      departmentService.findById(departmentId).ifPresent(professor::setDepartment);
    }
    professorService.save(professor);
    redirectAttributes.addFlashAttribute("successMessage", "Professor Saved Successfully");
    return "redirect:/professors";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    professorService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Professor Deleted Successfully");
    return "redirect:/professors";
  }
}