package in.qq.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.qq.main.entity.Student;
import in.qq.main.repsitory.Student_Repsitory;

@SpringBootApplication
public class StudentProjectApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(StudentProjectApplication.class, args);
	}
	
	@Autowired
	private Student_Repsitory student_Repsitory;

	@Override
	public void run(String... args) throws Exception {
		
//     Student student1 =new Student("Arif","Quraishi","arif@gmail.com");
//     student_Repsitory.save(student1);
	}

}
