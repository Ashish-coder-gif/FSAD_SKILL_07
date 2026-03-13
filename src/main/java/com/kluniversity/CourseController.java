package com.kluniversity;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return new ResponseEntity<>(courseService.getAllCourses(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable int id) {
        Course course = courseService.getCourseById(id);
        if (course != null)
            return new ResponseEntity<>(course, HttpStatus.OK);
        return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        Course added = courseService.addCourse(course);
        return new ResponseEntity<>(added, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, 
                                           @RequestBody Course course) {
        Course updated = courseService.updateCourse(id, course);
        if (updated != null)
            return new ResponseEntity<>(updated, HttpStatus.OK);
        return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {
        boolean deleted = courseService.deleteCourse(id);
        if (deleted)
            return new ResponseEntity<>("Course deleted successfully!", HttpStatus.OK);
        return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        List<Course> result = courseService.searchByTitle(title);
        if (!result.isEmpty())
            return new ResponseEntity<>(result, HttpStatus.OK);
        return new ResponseEntity<>("No courses found!", HttpStatus.NOT_FOUND);
    }
}