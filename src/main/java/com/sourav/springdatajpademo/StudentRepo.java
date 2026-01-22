package com.sourav.springdatajpademo;

import com.sourav.springdatajpademo.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    //@Query("select s from Student s where s.name = ?1") // this is the query which will be executed when someone calls this method
    List<Student> findByName(String name); // your table have name column the jpa willl automatically create the query for you in that case but for complex query you need to write the query

    List<Student> findByMarks(int marks);

    List<Student> findByMarksGreaterThan(int marks);
}
