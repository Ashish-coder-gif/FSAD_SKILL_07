package com.kluniversity;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private List<Course> courses = new ArrayList<>();
    private int idCounter = 1;

    public CourseService() {
        courses.add(new Course(idCounter++, "Full Stack Development", 6, 15000.0));
        courses.add(new Course(idCounter++, "Java Programming", 3, 8000.0));
        courses.add(new Course(idCounter++, "Spring Boot", 4, 10000.0));
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(int id) {
        return courses.stream()
                .filter(c -> c.getCourseId() == id)
                .findFirst()
                .orElse(null);
    }

    public Course addCourse(Course course) {
        course.setCourseId(idCounter++);
        courses.add(course);
        return course;
    }

    public Course updateCourse(int id, Course updatedCourse) {
        Course existing = getCourseById(id);
        if (existing != null) {
            existing.setTitle(updatedCourse.getTitle());
            existing.setDuration(updatedCourse.getDuration());
            existing.setFee(updatedCourse.getFee());
            return existing;
        }
        return null;
    }

    public boolean deleteCourse(int id) {
        Course course = getCourseById(id);
        if (course != null) {
            courses.remove(course);
            return true;
        }
        return false;
    }

    public List<Course> searchByTitle(String title) {
        return courses.stream()
                .filter(c -> c.getTitle().toLowerCase()
                .contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }
}