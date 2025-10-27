package in.qq.main.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import in.qq.main.entity.Student;
import in.qq.main.repsitory.Student_Repsitory;
import in.qq.main.service.Student_Service;

@Service
public class Student_Service_impl implements Student_Service {

	private Student_Repsitory student_Repsitory;
	
	
	public Student_Service_impl(Student_Repsitory student_Repsitory) {
		super();
		this.student_Repsitory = student_Repsitory;
	}

	@Override
	public List<Student> getAllStudents() {
		return student_Repsitory.findAll();
	}

	@Override
	public Student saveStudent(Student student) {
		return student_Repsitory.save(student);
	}

	@Override
	public Student getStudentById(Long id) {
		return student_Repsitory.findById(id).get();
	}

	@Override
	public Student updateStudent(Student student) {
		// TODO Auto-generated method stub
		return student_Repsitory.save(student );
	}

	@Override
	public void deleteStudentById(Long id) {
student_Repsitory.deleteById(id);		
	}
	

}
