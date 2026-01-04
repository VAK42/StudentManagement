package com.vak.sm.controller;
import com.vak.sm.model.Schedule;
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
@RequestMapping("/schedules")
public class ScheduleController {
  private final ScheduleService scheduleService;
  private final CourseService courseService;
  private final ProfessorService professorService;
  private final ClassroomService classroomService;
  public ScheduleController(ScheduleService scheduleService, CourseService courseService, ProfessorService professorService, ClassroomService classroomService) {
    this.scheduleService = scheduleService;
    this.courseService = courseService;
    this.professorService = professorService;
    this.classroomService = classroomService;
  }
  @GetMapping
  public String list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Model model) {
    Page<Schedule> schedulePage = scheduleService.findAll(PageRequest.of(page, size, Sort.by("dayOfWeek", "startTime")));
    model.addAttribute("schedules", schedulePage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", schedulePage.getTotalPages());
    model.addAttribute("totalItems", schedulePage.getTotalElements());
    return "scheduleList";
  }
  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("schedule", new Schedule());
    model.addAttribute("courses", courseService.findAll());
    model.addAttribute("professors", professorService.findAll());
    model.addAttribute("classrooms", classroomService.findAll());
    model.addAttribute("daysOfWeek", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"});
    model.addAttribute("isEdit", false);
    return "scheduleForm";
  }
  @GetMapping("/edit/{id}")
  public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
    return scheduleService.findById(id).map(schedule -> {
      model.addAttribute("schedule", schedule);
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("professors", professorService.findAll());
      model.addAttribute("classrooms", classroomService.findAll());
      model.addAttribute("daysOfWeek", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"});
      model.addAttribute("isEdit", true);
      return "scheduleForm";
    }).orElseGet(() -> {
      redirectAttributes.addFlashAttribute("errorMessage", "Schedule Not Found");
      return "redirect:/schedules";
    });
  }
  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("schedule") Schedule schedule, BindingResult result, @RequestParam Long courseId, @RequestParam(required = false) Long professorId, @RequestParam(required = false) Long classroomId, Model model, RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
      model.addAttribute("courses", courseService.findAll());
      model.addAttribute("professors", professorService.findAll());
      model.addAttribute("classrooms", classroomService.findAll());
      model.addAttribute("daysOfWeek", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"});
      model.addAttribute("isEdit", schedule.getId() != null);
      return "scheduleForm";
    }
    courseService.findById(courseId).ifPresent(schedule::setCourse);
    if (professorId != null) { professorService.findById(professorId).ifPresent(schedule::setProfessor); }
    if (classroomId != null) { classroomService.findById(classroomId).ifPresent(schedule::setClassroom); }
    scheduleService.save(schedule);
    redirectAttributes.addFlashAttribute("successMessage", "Schedule Saved Successfully");
    return "redirect:/schedules";
  }
  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    scheduleService.deleteById(id);
    redirectAttributes.addFlashAttribute("successMessage", "Schedule Deleted Successfully");
    return "redirect:/schedules";
  }
}