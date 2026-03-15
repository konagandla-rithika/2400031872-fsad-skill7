package com.example.courseapi.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.example.courseapi.model.Course;

@Service
public class CourseService {

    List<Course> courseList = new ArrayList<>();

    // Add Course
    public Course addCourse(Course course) {
        courseList.add(course);
        return course;
    }

    // View all courses
    public List<Course> getAllCourses() {
        return courseList;
    }

    // Update course
    public Course updateCourse(int id, Course updatedCourse) {

        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                c.setTitle(updatedCourse.getTitle());
                c.setDuration(updatedCourse.getDuration());
                c.setFee(updatedCourse.getFee());
                return c;
            }
        }
        return null;
    }

    // Delete course
    public boolean deleteCourse(int id) {

        Iterator<Course> iterator = courseList.iterator();

        while (iterator.hasNext()) {
            Course c = iterator.next();
            if (c.getCourseId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    // Search by title
    public List<Course> searchCourse(String title) {

        List<Course> result = new ArrayList<>();

        for (Course c : courseList) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                result.add(c);
            }
        }

        return result;
    }
}
