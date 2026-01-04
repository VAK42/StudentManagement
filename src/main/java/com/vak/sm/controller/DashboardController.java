package com.vak.sm.controller;
import com.vak.sm.service.AnalyticsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;
@Controller
public class DashboardController {
  private final AnalyticsService analyticsService;
  public DashboardController(AnalyticsService analyticsService) {
    this.analyticsService = analyticsService;
  }
  @GetMapping("/")
  public String index() {
    return "redirect:/dashboard";
  }
  @GetMapping("/dashboard")
  public String dashboard(Model model) {
    Map<String, Object> stats = analyticsService.getDashboardStats();
    model.addAttribute("stats", stats);
    model.addAttribute("studentsByDepartment", analyticsService.getStudentsByDepartment());
    model.addAttribute("coursesByDepartment", analyticsService.getCoursesByDepartment());
    model.addAttribute("gradeDistribution", analyticsService.getGradeDistribution());
    model.addAttribute("enrollmentTrend", analyticsService.getEnrollmentTrend());
    model.addAttribute("studentStatusDistribution", analyticsService.getStudentStatusDistribution());
    return "dashboard";
  }
}