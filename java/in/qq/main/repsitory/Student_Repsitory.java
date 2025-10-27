package in.qq.main.repsitory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.qq.main.entity.Student;

@Repository
public interface Student_Repsitory extends JpaRepository<Student, Long>{

}
