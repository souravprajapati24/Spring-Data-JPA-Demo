package com.sourav.springdatajpademo;

import com.sourav.springdatajpademo.Model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaDemoApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringDataJpaDemoApplication.class, args);

        StudentRepo repo = context.getBean(StudentRepo.class);

        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        Student s3 = context.getBean(Student.class);

        s1.setRollNo(101);
        s1.setName("Sourav");
        s1.setMarks(78);

        s2.setRollNo(102);
        s2.setName("Kunal");
        s2.setMarks(98);
//
        s3.setRollNo(103);
        s3.setName("Naveen");
        s3.setMarks(95);
//
//
//        repo.save(s1); // saving the data in Database
//        repo.save(s2);
//        repo.save(s3);

//        System.out.println(repo.findAll()); // finding / getting all the student form the student table in the data base
//        Optional<Student> s = repo.findById(103); // getting the student by id from databse and converting the optional object into student
//        System.out.println(s.orElse(new Student()));

//        System.out.println(repo.findByName("Sourav"));
//        System.out.println(repo.findByMarks(89));
//        System.out.println(repo.findByMarksGreaterThan(56));

        //repo.save(s1); // save also work for updating the data

        repo.delete(s2);

    }

}
