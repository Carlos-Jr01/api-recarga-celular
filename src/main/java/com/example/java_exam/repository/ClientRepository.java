package com.example.java_exam.repository;

import com.example.java_exam.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//o repository é quem faz as operações no banco
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
