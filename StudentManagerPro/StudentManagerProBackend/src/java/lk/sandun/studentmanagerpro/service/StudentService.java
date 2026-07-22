package lk.sandun.studentmanagerpro.service;

import lk.sandun.studentmanagerpro.dto.StudentDTO;
import lk.sandun.studentmanagerpro.entity.Student;
import lk.sandun.studentmanagerpro.entity.Subject;
import lk.sandun.studentmanagerpro.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    public List<StudentDTO> getAllStudents() {
        List<StudentDTO> studentList = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Student> query = session.createQuery("FROM Student", Student.class);
            List<Student> students = query.list();

            for (Student s : students) {
                StudentDTO dto = new StudentDTO();
                dto.setStudentId(s.getStudentId());
                dto.setFullName(s.getFullName());
                dto.setEmail(s.getEmail());
                dto.setMobile(s.getMobile());
                dto.setAddress(s.getAddress());
                if (s.getSubject() != null) {
                    dto.setSubjectName(s.getSubject().getName());
                }
                studentList.add(dto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return studentList;
    }

    public String saveStudent(StudentDTO studentDTO) {
        if (studentDTO.getFullName() == null || studentDTO.getFullName().trim().isEmpty()) {
            return "{\"status\":false, \"message\":\"Full Name is required\"}";
        }
        if (studentDTO.getEmail() == null || !studentDTO.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            return "{\"status\":false, \"message\":\"Invalid Email address\"}";
        }
        if (studentDTO.getMobile() == null || !studentDTO.getMobile().matches("\\d{10}")) {
            return "{\"status\":false, \"message\":\"Mobile number must be 10 digits\"}";
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Query checkQuery = session.createQuery("FROM Student WHERE email = :email");
            checkQuery.setParameter("email", studentDTO.getEmail());
            if (!checkQuery.list().isEmpty()) {
                return "{\"status\":false, \"message\":\"Email already exists\"}";
            }

            Student student = new Student();
            student.setFullName(studentDTO.getFullName());
            student.setEmail(studentDTO.getEmail());
            student.setMobile(studentDTO.getMobile());
            student.setAddress(studentDTO.getAddress());

            if (studentDTO.getSubjectId() > 0) {
                Subject subject = session.get(Subject.class, studentDTO.getSubjectId());
                student.setSubject(subject);
            }

            session.save(student);
            transaction.commit();
            return "{\"status\":true, \"message\":\"Student registered successfully\"}";
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            return "{\"status\":false, \"message\":\"Error: " + e.getMessage() + "\"}";
        }
    }
}