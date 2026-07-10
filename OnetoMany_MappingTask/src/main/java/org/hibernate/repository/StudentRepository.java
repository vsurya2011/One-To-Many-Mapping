package org.hibernate.repository;

import org.hibernate.entity.Course;
import org.hibernate.entity.Student;


public interface StudentRepository {

    void saveStudent(Student student);

    Student findStudent(int studentId);


    Student findStudentWithCourse(int studentId);

    void updateCourseDetails(int studentId, int courseId, String courseName);

    void deleteStudent(int studentId);


    void addCourse(int studentId, Course course);

    void deleteCourse(int studentId, int courseId);
}