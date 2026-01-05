package com.example.StudentCrud.Repository;

import com.example.StudentCrud.model.Studentmodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Studentmodel,Long> {
}
