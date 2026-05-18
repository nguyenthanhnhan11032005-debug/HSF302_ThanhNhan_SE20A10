package nhannguyenth.fudn.chapter1_exercise1;

import nhannguyenth.fudn.chapter1_exercise1.pojo.Student;
import nhannguyenth.fudn.chapter1_exercise1.service.StudentService;
import nhannguyenth.fudn.chapter1_exercise1.service.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class Chapter1Exercise1ApplicationTests {

	public static  void main(String[] args) {
		SpringApplication.run(Chapter1Exercise1ApplicationTests.class, args);
		StudentService studentService = new StudentServiceImpl();

		Student s = new Student();
		s.setEmail("nguyenthanhnhan" + System.currentTimeMillis() + "@gmail.com");
		s.setPassword("123456");
		s.setFirstName("Nhan");
		s.setLastName("Thanh");
		s.setMarks(99);

		Student created = studentService.create(s);
		System.out.println("Created: " + created.getId());

		// 2) READ ALL
		List<Student> all = studentService.getAll();
		System.out.println("TOTAL STUDENTS: " + all.size());

		// 3) READ BY ID
		Optional<Student> byId = studentService.getById(created.getId());
		System.out.println("FIND BY ID: " + byId.orElse(null));

		// 4) UPDATE
		created.setFirstName("NguyenNguyen");
		created.setMarks(95);
		Student updated = studentService.update(created);
		System.out.println(
				"UPDATE OK -> firstName: "
						+ updated.getFirstName()
						+ ", marks: "
						+ updated.getMarks()
		);

		// 5) DELETE
		studentService.deleteById(updated.getId());
		System.out.println("DELETE OK -> id: " + updated.getId());
	}

}
