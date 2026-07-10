package org.hibernate.repository.impl;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.config.DatabaseConfig;
import org.hibernate.entity.Course;
import org.hibernate.entity.Student;
import org.hibernate.repository.CourseRepository;
import org.hibernate.repository.StudentRepository;

public class StudentRepositoryImpl implements StudentRepository {


    private static final SessionFactory SESSION_FACTORY =
            DatabaseConfig.getSessionFactory();


    @Override
    public void saveStudent(Student student) {
        try (Session session = SESSION_FACTORY.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(student);
            tx.commit();
        }
    }

    @Override
    public Student findStudent(int studentId) {
        try (Session session = SESSION_FACTORY.openSession()) {
            Student student = session.find(Student.class, studentId);
            Hibernate.initialize(student.getCourseList());
            return student;
        }
    }

    @Override
    public Student findStudentWithCourse(int studentId) {
        try(Session session=SESSION_FACTORY.openSession()){
            Student student=session.find(Student.class,studentId);
            Hibernate.initialize(student.getCourseList());
            return student;
        }
    }

    @Override
    public void updateCourseDetails(int studentId, int courseId, String courseName) {
        try (Session session = SESSION_FACTORY.openSession()) {
            Transaction tx= session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.getCourseList().stream().filter(course -> course.getId()==courseId).findFirst().ifPresent(pet -> pet.setCourseName(courseName));
            session.merge(student);
            Hibernate.initialize(student.getCourseList());
            tx.commit();
        }
    }

    @Override
    public void deleteStudent(int studentId) {
        try (Session session = SESSION_FACTORY.openSession()) {
            Transaction tx= session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            session.remove(student);
            tx.commit();
        }
    }

    @Override
    public void addCourse(int studentId, Course course) {
        try(Session session=SESSION_FACTORY.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            Hibernate.initialize(student.getCourseList().add(course));
            session.persist(course);
            tx.commit();
        }
    }

    @Override
    public void deleteCourse(int studentId, int courseId) {
        try(Session session=SESSION_FACTORY.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.getCourseList().removeIf(course -> course.getId() == courseId);
            session.merge(student);
            tx.commit();
        }
    }
}