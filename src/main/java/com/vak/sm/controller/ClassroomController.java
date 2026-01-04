package com.vak.sm.controller;
import com.vak.sm.model.Classroom;
import com.vak.sm.model.RoomType;
import com.vak.sm.service.ClassroomService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/classrooms")
public class ClassroomController {
  private final ClassroomService classroomService;
  public ClassroomController(ClassroomService classroomService) {
    this.classroomService = classroomService;
  }
  @GetMapping
  public String list(Model model) {
    model.addAttribute("classrooms", classroomService.findAll());
    return "classroomList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("classroom", new Classroom());
    model.addAttribute("roomTypes", RoomType.values());
    model.addAttribute("isEdit", false);
    return "classroomForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return classroomService.findById(id).map(classroom -> {
      model.addAttribute("classroom", classroom);
      model.addAttribute("roomTypes", RoomType.values());
      model.addAttribute("isEdit", true);
      return "classroomForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Classroom Not Found");
      return "redirect:/classrooms";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("classroom") Classroom classroom, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("roomTypes", RoomType.values());
      model.addAttribute("isEdit", classroom.getId() != null);
      return "classroomForm";
    }
    if (classroom.getId() == null && classroomService.existsByRoomNumber(classroom.getRoomNumber())) {
      result.rejectValue("roomNumber", "error.classroom", "Room Number Already Exists");
      model.addAttribute("roomTypes", RoomType.values());
      model.addAttribute("isEdit", false);
      return "classroomForm";
    }
    classroomService.save(classroom);
    redirectAttributes.addFlashAttribute("successMessage", "Classroom Saved Successfully");
    return "redirect:/classrooms";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    classroomService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Classroom Deleted Successfully");
    return "redirect:/classrooms";
  }
}