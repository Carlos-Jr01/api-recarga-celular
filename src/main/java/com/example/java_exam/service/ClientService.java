package com.example.java_exam.service;

import com.example.java_exam.dto.ClientDTO;
import com.example.java_exam.model.Client;
import com.example.java_exam.repository.ClientRepository;
import org.springframework.stereotype.Service;

//serve as operações que o controller vai executar
@Service
public class ClientService {
    private final ClientRepository repository;

    public ClientService (ClientRepository repository){
        this.repository = repository;
    }

    public boolean saveClient(ClientDTO dto){
        Client client = new Client();
        client.setNome(dto.getNome());
        client.setCpf(dto.getCpf());
        client.setEmail(dto.getEmail());

        repository.save(client);
        return true;
    }

}
