package com.vak.sm.service;
import com.vak.sm.model.Department;
import com.vak.sm.model.StudentStatus;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
@Service
public class AnalyticsService {
  private final StudentService studentService;
  private final CourseService courseService;
  private final EnrollmentService enrollmentService;
  private final DepartmentService departmentService;
  public AnalyticsService(StudentService studentService, CourseService courseService, EnrollmentService enrollmentService, DepartmentService departmentService) {
    this.studentService = studentService;
    this.courseService = courseService;
    this.enrollmentService = enrollmentService;
    this.departmentService = departmentService;
  }
  @Cacheable("analytics")
  public Map<String, Object> getDashboardStats() {
    Map<String, Object> stats = new HashMap<>();
    stats.put("totalStudents", studentService.count());
    stats.put("totalCourses", courseService.count());
    stats.put("totalEnrollments", enrollmentService.count());
    stats.put("totalDepartments", departmentService.count());
    stats.put("activeStudents", studentService.countByStatus(StudentStatus.ACTIVE));
    stats.put("graduatedStudents", studentService.countByStatus(StudentStatus.GRADUATED));
    Double avgScore = enrollmentService.getAverageScore();
    stats.put("averageScore", avgScore != null ? Math.round(avgScore * 100.0) / 100.0 : 0);
    return stats;
  }
  @Cacheable("analytics")
  public Map<String, Long> getStudentsByDepartment() {
    Map<String, Long> data = new LinkedHashMap<>();
    List<Department> departments = departmentService.findAll();
    for (Department dept : departments) {
      data.put(dept.getName(), studentService.countByDepartmentId(dept.getId()));
    }
    return data;
  }
  @Cacheable("analytics")
  public Map<String, Long> getCoursesByDepartment() {
    Map<String, Long> data = new LinkedHashMap<>();
    List<Department> departments = departmentService.findAll();
    for (Department dept : departments) {
      data.put(dept.getName(), courseService.countByDepartmentId(dept.getId()));
    }
    return data;
  }
  @Cacheable("analytics")
  public Map<String, Long> getGradeDistribution() {
    Map<String, Long> data = new LinkedHashMap<>();
    data.put("A", 0L);
    data.put("B", 0L);
    data.put("C", 0L);
    data.put("D", 0L);
    data.put("F", 0L);
    List<Object[]> results = enrollmentService.getGradeDistribution();
    for (Object[] row : results) {
      String grade = (String) row[0];
      Long count = (Long) row[1];
      data.put(grade, count);
    }
    return data;
  }
  @Cacheable("analytics")
  public Map<String, Long> getEnrollmentTrend() {
    Map<String, Long> data = new LinkedHashMap<>();
    List<Object[]> results = enrollmentService.getEnrollmentsBySemester();
    for (Object[] row : results) {
      String semester = (String) row[0];
      Long count = (Long) row[1];
      data.put(semester, count);
    }
    return data;
  }
  @Cacheable("analytics")
  public Map<String, Long> getStudentStatusDistribution() {
    Map<String, Long> data = new LinkedHashMap<>();
    for (StudentStatus status : StudentStatus.values()) {
      data.put(status.name(), studentService.countByStatus(status));
    }
    return data;
  }
}