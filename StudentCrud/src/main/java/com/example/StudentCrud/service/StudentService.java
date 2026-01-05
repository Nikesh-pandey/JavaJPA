package com.example.StudentCrud.service;
import com.example.StudentCrud.model.Studentmodel;
import com.example.StudentCrud.Dto.studentRequestDTO;
import com.example.StudentCrud.Dto.studentResponseDTO;
import com.example.StudentCrud.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    public studentResponseDTO addAllStudent(studentRequestDTO dto){
        Studentmodel studentmodel= new Studentmodel();
        studentmodel.setName(dto.getName());
        studentmodel.setAge(dto.getAge());
        studentmodel.setGender(dto.getGender());
        studentmodel.setCity(dto.getCity());
        Studentmodel saved= studentRepository.save(studentmodel);
return mapToResponse(saved);
    }
    public  studentResponseDTO mapToResponse(Studentmodel studentmodel){
        return new studentResponseDTO(
        studentmodel.getId(),
        studentmodel.getName(),
        studentmodel.getAge(),
                studentmodel.getGender(),
                studentmodel.getCity()
        );
    }
}
