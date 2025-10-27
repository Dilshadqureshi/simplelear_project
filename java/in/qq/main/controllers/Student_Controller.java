package in.qq.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.qq.main.entity.Student;
import in.qq.main.service.Student_Service;

@Controller
public class Student_Controller {
	
	private Student_Service student_Service;
	

	public Student_Controller(Student_Service student_Service) {
		super();
		this.student_Service = student_Service;
	}
	
	
	
	@GetMapping("/students")
	public String listStudents(Model model) {
		model.addAttribute("students",student_Service.getAllStudents());
		return "students";
	}
	
	@GetMapping("students/new")
	public String createStudentForm(Model model) {
		
//		create student object hold student from data
		Student student=new Student(); 
        model.addAttribute("student",student);
        return "create_student";
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student")Student student) {
		student_Service.saveStudent(student);
		return "redirect:/students";
		
	}
	
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable Long id, Model model) {
		model.addAttribute("student",student_Service.getStudentById(id));
		return "edit_student";
	}
	
	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id,
			@ModelAttribute("student") Student student,
			Model model) {
		
//		get student from database by id
		Student existingStudent = student_Service.getStudentById(id);
		existingStudent.setId(id);
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		
//		save updated student object
		
		student_Service.updateStudent(existingStudent);
		return "redirect:/students";
		
	}
	
//	handler method to handle delete student request
	
	@GetMapping("/students/{id}")
	public String deleteStudent(@PathVariable Long id ) {
		student_Service.deleteStudentById(id); 
		return "redirect:/students";
	}

}
