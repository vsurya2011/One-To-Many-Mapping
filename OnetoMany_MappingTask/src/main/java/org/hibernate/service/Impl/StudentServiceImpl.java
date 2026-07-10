package org.hibernate.service.Impl;

import org.hibernate.dto.CourseDTO;
import org.hibernate.dto.StudentDTO;
import org.hibernate.entity.Course;
import org.hibernate.entity.Student;
import org.hibernate.exception.CourseNotFoundException;
import org.hibernate.exception.StudentNotFoundException;
import org.hibernate.repository.StudentRepository;
import org.hibernate.repository.impl.StudentRepositoryImpl;
import org.hibernate.service.StudentService;
import org.hibernate.util.MapperUtil;

import java.util.Objects;

public class StudentServiceImpl implements StudentService {

    private static StudentRepository studentRepository;

    public StudentServiceImpl() {
        studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        Student student = MapperUtil.convertStudentDtoToEntity(studentDTO);
        studentRepository.saveStudent(student);
    }

    @Override
    public StudentDTO findStudent(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        return MapperUtil.convertStudentEntityToDtoWithoutCourse(student);
    }

    @Override
    public StudentDTO findStudentWithCourse(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        return MapperUtil.convertStudentEntityToDto(student);
    }

    @Override
    public void updateCourserDetails(int studentId, int courseId, String courseName) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }
        studentRepository.updateCourseDetails(studentId,courseId, courseName);
    }

    @Override
    public void deleteStudent(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }
        studentRepository.deleteStudent(studentId);
    }

    @Override
    public void addCourse(int studentId, CourseDTO courseDTO) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }
        Course course=MapperUtil.convertCourseDtoToEntity(courseDTO);
        course.setStudent(student);
        studentRepository.addCourse(studentId,course);
    }

    @Override
    public void deleteCourse(int studentId, int courseId) throws StudentNotFoundException, CourseNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }else if (Objects.isNull(student.getCourseList().stream().filter(course ->courseId==course.getId() ).findFirst().isEmpty())) {
            throw  new CourseNotFoundException("");
        }else {
            studentRepository.deleteCourse(studentId,courseId);
        }
    }
}