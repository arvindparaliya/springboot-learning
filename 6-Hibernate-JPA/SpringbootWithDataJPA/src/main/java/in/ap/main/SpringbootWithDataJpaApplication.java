package in.ap.main;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.ap.main.entities.Student;
import in.ap.main.service.StudentService;
import in.ap.main.service.StudentServiceImpl;

@SpringBootApplication
public class SpringbootWithDataJpaApplication {
  
	public static void main(String[] args) {
	
		ApplicationContext context = SpringApplication.run(SpringbootWithDataJpaApplication.class, args);
		StudentService stdService = context.getBean(StudentServiceImpl.class);
		
		
		//================================DELETE OPERTAION======================================//
				boolean status = stdService.deleteStdDetails(1L);
				if (status) {
					System.out.println("Student delete Successfully!");
				}else {
					System.out.println("Student not found!");
				}
				
		
//		//================================SELECT OPERTAION======================================//
//		boolean status = stdService.updateStdDetails(1L, 99.9f);
//		if (status) {
//			System.out.println("Student update Successfully!");
//		}else {
//			System.out.println("Student not found!");
//		}
//		
			
		//================================SELECT OPERTAION======================================//
		
//		List<Student> stdList = stdService.getAllStdDetails();
//		for(Student std : stdList) {
//			System.out.println("Id :"+ std.getId());
//			System.out.println("Name :"+ std.getName());
//			System.out.println("Roll No. :"+ std.getRollNo());
//			System.out.println("Marks :"+ std.getMarks());
//			
//			System.out.println("---------------------------------");
//		}
		
		//================================SELECT OPERTAION ->"2">======================================//
		
//		Student std = stdService.getStdDetails(2L);
//		
//		if(std !=null) {
//			System.out.println("Id :"+ std.getId());
//			System.out.println("Name :"+ std.getName());
//			System.out.println("Roll No. :"+ std.getRollNo());
//			System.out.println("Marks :"+ std.getMarks());
//		}else {
//			System.out.println("Student Not found!");
//		}
//		
//		
	
		//================================INSERT OPERTAION======================================//
//		Student std = new Student();
//		std.setName("amit");
//		std.setRollNo(102);
//		std.setMarks(95.7f);
//		
//		boolean status = stdService.addStudentDetails(std);
//		if(status) {
//			System.out.println("Student details added successfully!");
//			
//		}else {
//			System.out.println("Failed!");
//		}
	}

}
