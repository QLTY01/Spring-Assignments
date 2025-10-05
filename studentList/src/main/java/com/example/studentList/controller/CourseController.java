package com.example.studentList.controller;

import com.example.studentList.model.Course;
import com.example.studentList.services.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Show list of all courses
    @GetMapping
    public String getAllCourses(Model model) {
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        return "courses"; // courses.html
    }

    // Show form to create a new course
    @GetMapping("/new")
    public String showCreateCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "course"; // course.html
    }

    // Handle form submission
    @PostMapping
    public String createCourse(@ModelAttribute Course course) {
        courseService.createCourse(course);
        return "redirect:/courses";
    }

    // View a single course
    @GetMapping("/{id}")
    public String viewCourse(@PathVariable UUID id, Model model) {
        Course course = courseService.getCourseById(id);
        model.addAttribute("course", course);
        return "course_detail"; // course_detail.html
    }
}
