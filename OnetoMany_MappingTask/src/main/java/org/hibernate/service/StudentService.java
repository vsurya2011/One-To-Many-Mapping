package org.hibernate.service;

import org.hibernate.dto.CourseDTO;
import org.hibernate.dto.StudentDTO;
import org.hibernate.exception.CourseNotFoundException;
import org.hibernate.exception.StudentNotFoundException;
public interface StudentService {
    void saveStudent(StudentDTO studentDTO);

    StudentDTO findStudent(int studentId) throws StudentNotFoundException;

    StudentDTO findStudentWithCourse(int studentId) throws StudentNotFoundException;

    void updateCourserDetails(int studentId, int courseId, String courseName) throws StudentNotFoundException;

    void deleteStudent(int studentId) throws StudentNotFoundException;

    void addCourse(int studentId, CourseDTO courseDTO) throws StudentNotFoundException;

    void deleteCourse(int studentId, int courseId) throws StudentNotFoundException, CourseNotFoundException;
}