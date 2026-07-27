package com.campus.courseservice;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final List<Course> courses = List.of(
            new Course(1L, "Microservices with Spring", 30),
            new Course(2L, "Cloud Computing", 40),
            new Course(3L, "Data Structures", 60)
    );

    private final StudentClient studentClient;

    public CourseController(StudentClient studentClient) {
        this.studentClient = studentClient;
    }

    @GetMapping
    public List<Course> all() {
        return courses;
    }

    @PostMapping("/{courseId}/enroll/{studentId}")
    public Map<String, Object> enroll(
            @PathVariable Long courseId,
            @PathVariable Long studentId) {

        Course course = courses.stream()
                .filter(c -> c.id().equals(courseId))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Course not found: " + courseId));

        StudentDto student = studentClient.getStudent(studentId);

        return Map.of(
                "message", "Enrollment successful!",
                "course", course.title(),
                "student", student.name(),
                "email", student.email()
        );
    }
}