package com.vak.sm.config;
import com.vak.sm.model.*;
import com.vak.sm.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;
@Configuration
public class DataSeeder {
  @Bean
  CommandLineRunner seedData(DepartmentRepository departmentRepository, CourseRepository courseRepository, StudentRepository studentRepository, EnrollmentRepository enrollmentRepository, AdminUserRepository adminUserRepository, ProfessorRepository professorRepository, ClassroomRepository classroomRepository, ScheduleRepository scheduleRepository, SemesterRepository semesterRepository, AnnouncementRepository announcementRepository, AssignmentRepository assignmentRepository, AttendanceRepository attendanceRepository, PasswordEncoder passwordEncoder) {
    return args -> {
      if (adminUserRepository.count() == 0) {
        adminUserRepository.save(new AdminUser("admin", passwordEncoder.encode("admin123")));
      }
      if (departmentRepository.count() == 0) {
        Department cs = departmentRepository.save(new Department("Computer Science", "CS"));
        Department ee = departmentRepository.save(new Department("Electrical Engineering", "EE"));
        Department me = departmentRepository.save(new Department("Mechanical Engineering", "ME"));
        Department ba = departmentRepository.save(new Department("Business Administration", "BA"));
        Department ph = departmentRepository.save(new Department("Physics", "PH"));
        Department ma = departmentRepository.save(new Department("Mathematics", "MA"));
        Course cs101 = courseRepository.save(new Course("Introduction To Programming", "CS101", 3, cs));
        Course cs201 = courseRepository.save(new Course("Data Structures", "CS201", 4, cs));
        Course cs301 = courseRepository.save(new Course("Algorithms", "CS301", 4, cs));
        Course cs401 = courseRepository.save(new Course("Machine Learning", "CS401", 3, cs));
        Course ee101 = courseRepository.save(new Course("Circuit Analysis", "EE101", 3, ee));
        Course ee201 = courseRepository.save(new Course("Digital Electronics", "EE201", 4, ee));
        Course me101 = courseRepository.save(new Course("Thermodynamics", "ME101", 3, me));
        Course me201 = courseRepository.save(new Course("Fluid Mechanics", "ME201", 4, me));
        Course ba101 = courseRepository.save(new Course("Principles Of Management", "BA101", 3, ba));
        Course ba201 = courseRepository.save(new Course("Marketing Fundamentals", "BA201", 3, ba));
        Course ph101 = courseRepository.save(new Course("Classical Mechanics", "PH101", 4, ph));
        Course ma101 = courseRepository.save(new Course("Calculus I", "MA101", 4, ma));
        Course ma201 = courseRepository.save(new Course("Linear Algebra", "MA201", 3, ma));
        Student s1 = new Student("Alice", "Johnson", "alice.johnson@university.edu", "STU001", cs); s1.setDateOfBirth(LocalDate.of(2003, 5, 15)); s1.setStatus(StudentStatus.ACTIVE); studentRepository.save(s1);
        Student s2 = new Student("Bob", "Smith", "bob.smith@university.edu", "STU002", cs); s2.setDateOfBirth(LocalDate.of(2002, 8, 22)); s2.setStatus(StudentStatus.ACTIVE); studentRepository.save(s2);
        Student s3 = new Student("Charlie", "Brown", "charlie.brown@university.edu", "STU003", ee); s3.setDateOfBirth(LocalDate.of(2003, 1, 10)); s3.setStatus(StudentStatus.ACTIVE); studentRepository.save(s3);
        Student s4 = new Student("Diana", "Prince", "diana.prince@university.edu", "STU004", me); s4.setDateOfBirth(LocalDate.of(2002, 12, 3)); s4.setStatus(StudentStatus.ACTIVE); studentRepository.save(s4);
        Student s5 = new Student("Edward", "Norton", "edward.norton@university.edu", "STU005", ba); s5.setDateOfBirth(LocalDate.of(2001, 6, 18)); s5.setStatus(StudentStatus.GRADUATED); studentRepository.save(s5);
        Student s6 = new Student("Fiona", "Green", "fiona.green@university.edu", "STU006", ph); s6.setDateOfBirth(LocalDate.of(2004, 2, 28)); s6.setStatus(StudentStatus.ACTIVE); studentRepository.save(s6);
        Student s7 = new Student("George", "Wilson", "george.wilson@university.edu", "STU007", cs); s7.setDateOfBirth(LocalDate.of(2003, 9, 5)); s7.setStatus(StudentStatus.ACTIVE); studentRepository.save(s7);
        Student s8 = new Student("Hannah", "Lee", "hannah.lee@university.edu", "STU008", ee); s8.setDateOfBirth(LocalDate.of(2002, 4, 12)); s8.setStatus(StudentStatus.INACTIVE); studentRepository.save(s8);
        Student s9 = new Student("Ivan", "Petrov", "ivan.petrov@university.edu", "STU009", ma); s9.setDateOfBirth(LocalDate.of(2003, 7, 25)); s9.setStatus(StudentStatus.ACTIVE); studentRepository.save(s9);
        Student s10 = new Student("Julia", "Roberts", "julia.roberts@university.edu", "STU010", ba); s10.setDateOfBirth(LocalDate.of(2001, 11, 8)); s10.setStatus(StudentStatus.SUSPENDED); studentRepository.save(s10);
        Student s11 = new Student("Kevin", "Hart", "kevin.hart@university.edu", "STU011", cs); s11.setDateOfBirth(LocalDate.of(2004, 3, 20)); s11.setStatus(StudentStatus.ACTIVE); studentRepository.save(s11);
        Student s12 = new Student("Lisa", "Simpson", "lisa.simpson@university.edu", "STU012", ph); s12.setDateOfBirth(LocalDate.of(2003, 10, 14)); s12.setStatus(StudentStatus.ACTIVE); studentRepository.save(s12);
        Professor p1 = new Professor("John", "Doe", "john.doe@university.edu", "EMP001"); p1.setPhone("555-0101"); p1.setSpecialization("Artificial Intelligence"); p1.setDepartment(cs); professorRepository.save(p1);
        Professor p2 = new Professor("Jane", "Smith", "jane.smith@university.edu", "EMP002"); p2.setPhone("555-0102"); p2.setSpecialization("Computer Networks"); p2.setDepartment(cs); professorRepository.save(p2);
        Professor p3 = new Professor("Robert", "Brown", "robert.brown@university.edu", "EMP003"); p3.setPhone("555-0103"); p3.setSpecialization("Power Systems"); p3.setDepartment(ee); professorRepository.save(p3);
        Professor p4 = new Professor("Emily", "Davis", "emily.davis@university.edu", "EMP004"); p4.setPhone("555-0104"); p4.setSpecialization("Thermal Engineering"); p4.setDepartment(me); professorRepository.save(p4);
        Professor p5 = new Professor("Michael", "Wilson", "michael.wilson@university.edu", "EMP005"); p5.setPhone("555-0105"); p5.setSpecialization("Strategic Management"); p5.setDepartment(ba); professorRepository.save(p5);
        Professor p6 = new Professor("Sarah", "Taylor", "sarah.taylor@university.edu", "EMP006"); p6.setPhone("555-0106"); p6.setSpecialization("Quantum Physics"); p6.setDepartment(ph); professorRepository.save(p6);
        Professor p7 = new Professor("David", "Chen", "david.chen@university.edu", "EMP007"); p7.setPhone("555-0107"); p7.setSpecialization("Applied Mathematics"); p7.setDepartment(ma); professorRepository.save(p7);
        Classroom r1 = new Classroom("A101", "Main Building", 50); r1.setRoomType(RoomType.LECTURE); r1.setHasProjector(true); r1.setHasWhiteboard(true); classroomRepository.save(r1);
        Classroom r2 = new Classroom("A102", "Main Building", 40); r2.setRoomType(RoomType.LECTURE); r2.setHasProjector(true); r2.setHasWhiteboard(true); classroomRepository.save(r2);
        Classroom r3 = new Classroom("B201", "Science Block", 30); r3.setRoomType(RoomType.LAB); r3.setHasProjector(true); r3.setHasWhiteboard(false); classroomRepository.save(r3);
        Classroom r4 = new Classroom("B202", "Science Block", 25); r4.setRoomType(RoomType.LAB); r4.setHasProjector(true); r4.setHasWhiteboard(false); classroomRepository.save(r4);
        Classroom r5 = new Classroom("C301", "Engineering Wing", 60); r5.setRoomType(RoomType.LECTURE); r5.setHasProjector(true); r5.setHasWhiteboard(true); classroomRepository.save(r5);
        Classroom r6 = new Classroom("C302", "Engineering Wing", 20); r6.setRoomType(RoomType.SEMINAR); r6.setHasProjector(true); r6.setHasWhiteboard(true); classroomRepository.save(r6);
        Classroom r7 = new Classroom("D101", "Business School", 80); r7.setRoomType(RoomType.AUDITORIUM); r7.setHasProjector(true); r7.setHasWhiteboard(true); classroomRepository.save(r7);
        Enrollment e1 = new Enrollment(s1, cs101, "Spring 2026"); e1.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e1.setScore(92.0); enrollmentRepository.save(e1);
        Enrollment e2 = new Enrollment(s1, cs201, "Spring 2026"); e2.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e2);
        Enrollment e3 = new Enrollment(s2, cs101, "Spring 2026"); e3.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e3.setScore(85.0); enrollmentRepository.save(e3);
        Enrollment e4 = new Enrollment(s2, cs301, "Spring 2026"); e4.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e4);
        Enrollment e5 = new Enrollment(s3, ee101, "Spring 2026"); e5.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e5.setScore(78.0); enrollmentRepository.save(e5);
        Enrollment e6 = new Enrollment(s3, ee201, "Spring 2026"); e6.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e6);
        Enrollment e7 = new Enrollment(s4, me101, "Spring 2026"); e7.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e7.setScore(88.0); enrollmentRepository.save(e7);
        Enrollment e8 = new Enrollment(s6, ph101, "Spring 2026"); e8.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e8);
        Enrollment e9 = new Enrollment(s7, cs101, "Spring 2026"); e9.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e9.setScore(95.0); enrollmentRepository.save(e9);
        Enrollment e10 = new Enrollment(s7, cs401, "Spring 2026"); e10.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e10);
        Enrollment e11 = new Enrollment(s9, ma101, "Spring 2026"); e11.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e11.setScore(90.0); enrollmentRepository.save(e11);
        Enrollment e12 = new Enrollment(s9, ma201, "Spring 2026"); e12.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e12);
        Enrollment e13 = new Enrollment(s11, cs201, "Spring 2026"); e13.setEnrollmentStatus(EnrollmentStatus.ENROLLED); enrollmentRepository.save(e13);
        Enrollment e14 = new Enrollment(s12, ph101, "Spring 2026"); e14.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e14.setScore(82.0); enrollmentRepository.save(e14);
        Enrollment e15 = new Enrollment(s1, ma101, "Spring 2026"); e15.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e15.setScore(70.0); enrollmentRepository.save(e15);
        Enrollment e16 = new Enrollment(s2, ma201, "Spring 2026"); e16.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e16.setScore(65.0); enrollmentRepository.save(e16);
        Enrollment e17 = new Enrollment(s5, ba101, "Fall 2025"); e17.setEnrollmentStatus(EnrollmentStatus.COMPLETED); e17.setScore(55.0); enrollmentRepository.save(e17);
        Schedule sch1 = new Schedule(cs101, "Monday", "09:00", "10:30", "Spring 2026"); sch1.setProfessor(p1); sch1.setClassroom(r1); scheduleRepository.save(sch1);
        Schedule sch2 = new Schedule(cs201, "Wednesday", "09:00", "10:30", "Spring 2026"); sch2.setProfessor(p1); sch2.setClassroom(r1); scheduleRepository.save(sch2);
        Schedule sch3 = new Schedule(cs301, "Tuesday", "14:00", "15:30", "Spring 2026"); sch3.setProfessor(p2); sch3.setClassroom(r2); scheduleRepository.save(sch3);
        Schedule sch4 = new Schedule(ee101, "Monday", "11:00", "12:30", "Spring 2026"); sch4.setProfessor(p3); sch4.setClassroom(r3); scheduleRepository.save(sch4);
        Schedule sch5 = new Schedule(me101, "Thursday", "09:00", "10:30", "Spring 2026"); sch5.setProfessor(p4); sch5.setClassroom(r5); scheduleRepository.save(sch5);
        Schedule sch6 = new Schedule(ba101, "Friday", "13:00", "14:30", "Spring 2026"); sch6.setProfessor(p5); sch6.setClassroom(r7); scheduleRepository.save(sch6);
        Schedule sch7 = new Schedule(ph101, "Tuesday", "11:00", "12:30", "Spring 2026"); sch7.setProfessor(p6); sch7.setClassroom(r2); scheduleRepository.save(sch7);
        Schedule sch8 = new Schedule(ma101, "Wednesday", "14:00", "15:30", "Spring 2026"); sch8.setProfessor(p7); sch8.setClassroom(r1); scheduleRepository.save(sch8);
        Schedule sch9 = new Schedule(cs401, "Thursday", "14:00", "16:00", "Spring 2026"); sch9.setProfessor(p1); sch9.setClassroom(r6); scheduleRepository.save(sch9);
        Semester sem1 = new Semester("Fall 2025", LocalDate.of(2025, 9, 1), LocalDate.of(2025, 12, 20)); semesterRepository.save(sem1);
        Semester sem2 = new Semester("Spring 2026", LocalDate.of(2026, 1, 15), LocalDate.of(2026, 5, 30)); sem2.setCurrent(true); semesterRepository.save(sem2);
        Semester sem3 = new Semester("Summer 2026", LocalDate.of(2026, 6, 1), LocalDate.of(2026, 8, 15)); semesterRepository.save(sem3);
        Announcement a1 = new Announcement("Welcome To Spring 2026", "Welcome to the new semester! Classes begin on January 15th."); a1.setPinned(true); a1.setPriority(AnnouncementPriority.HIGH); announcementRepository.save(a1);
        Announcement a2 = new Announcement("Registration Deadline", "Course registration closes on January 10th. Make sure to enroll in your courses."); a2.setPriority(AnnouncementPriority.URGENT); announcementRepository.save(a2);
        Announcement a3 = new Announcement("Library Hours Extended", "The library will have extended hours during exam week."); announcementRepository.save(a3);
        Announcement a4 = new Announcement("Career Fair Coming Up", "Don't miss the annual career fair on February 15th."); a4.setDepartment(ba); announcementRepository.save(a4);
        Assignment as1 = new Assignment("Programming Assignment 1", cs101, LocalDate.of(2026, 2, 1), 100); as1.setAssignmentType(AssignmentType.HOMEWORK); as1.setDescription("Write a program to calculate factorial."); assignmentRepository.save(as1);
        Assignment as2 = new Assignment("Midterm Exam", cs101, LocalDate.of(2026, 3, 15), 200); as2.setAssignmentType(AssignmentType.MIDTERM); assignmentRepository.save(as2);
        Assignment as3 = new Assignment("Data Structures Project", cs201, LocalDate.of(2026, 4, 1), 150); as3.setAssignmentType(AssignmentType.PROJECT); as3.setDescription("Implement a binary search tree."); assignmentRepository.save(as3);
        Assignment as4 = new Assignment("Lab Report 1", ee101, LocalDate.of(2026, 2, 10), 50); as4.setAssignmentType(AssignmentType.LAB); assignmentRepository.save(as4);
        Assignment as5 = new Assignment("Marketing Plan", ba101, LocalDate.of(2026, 3, 1), 100); as5.setAssignmentType(AssignmentType.PROJECT); assignmentRepository.save(as5);
        attendanceRepository.save(new Attendance(s1, cs101, LocalDate.of(2026, 1, 20), AttendanceStatus.PRESENT));
        attendanceRepository.save(new Attendance(s1, cs101, LocalDate.of(2026, 1, 22), AttendanceStatus.PRESENT));
        attendanceRepository.save(new Attendance(s1, cs101, LocalDate.of(2026, 1, 27), AttendanceStatus.LATE));
        attendanceRepository.save(new Attendance(s2, cs101, LocalDate.of(2026, 1, 20), AttendanceStatus.PRESENT));
        attendanceRepository.save(new Attendance(s2, cs101, LocalDate.of(2026, 1, 22), AttendanceStatus.ABSENT));
        attendanceRepository.save(new Attendance(s7, cs101, LocalDate.of(2026, 1, 20), AttendanceStatus.PRESENT));
        attendanceRepository.save(new Attendance(s7, cs101, LocalDate.of(2026, 1, 22), AttendanceStatus.EXCUSED));
        attendanceRepository.save(new Attendance(s3, ee101, LocalDate.of(2026, 1, 20), AttendanceStatus.PRESENT));
        attendanceRepository.save(new Attendance(s4, me101, LocalDate.of(2026, 1, 23), AttendanceStatus.PRESENT));
        attendanceRepository.save(new Attendance(s6, ph101, LocalDate.of(2026, 1, 21), AttendanceStatus.PRESENT));
      }
    };
  }
}