package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component 
public class StudentDAO {
   private final StudentRepository repository;

   public StudentDAO(StudentRepository repository) {
      this.repository = repository;

   }
     // Insert a new row into the table 
   public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
   }
    // reading all the students from the table
   public List<StudentEntity> getAllStudents(){
    return repository.findAll();
   }
   
   // Reading data by ID
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
    //delete by id
    public void deleteStudent(int id){
         repository.deleteById(id);
    }
     public StudentEntity updateStudent(int id, StudentEntity student){
        StudentEntity oldData=repository.findById(id).orElseThrow();

        oldData.setName(student.getName());
        oldData.setDepartment(student.getDepartment());
        oldData.setAge(student.getAge());
        
        return repository.save(oldData);
    
     }
    


}