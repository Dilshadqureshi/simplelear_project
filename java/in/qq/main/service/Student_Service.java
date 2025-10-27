package in.qq.main.service;

import java.util.List;

import in.qq.main.entity.Student;

public interface Student_Service {
	List<Student> getAllStudents();
	Student saveStudent(Student student);
	
	Student getStudentById(Long id); 
	Student updateStudent(Student student);
	void deleteStudentById(Long id);

}
