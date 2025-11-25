package com.example.rest_aula.service;

import com.example.rest_aula.repositories.ClienteRepository;
import com.example.rest_aula.entities.Cliente;
import com.example.rest_aula.util.EmailDuplicadoException;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {this.clienteRepository = clienteRepository;}

    public List<Cliente> findAll() {return clienteRepository.findAll();}

    public Optional<Cliente> findById(Long id) {return clienteRepository.findById(id);}

    public Cliente save(Cliente cliente) {
        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new EmailDuplicadoException("Já existe um cliente cadastrado com o email: " + cliente.getEmail());
        }
        return clienteRepository.save(cliente);
    }

    public boolean existsById(Long id) {return clienteRepository.existsById(id);}

    public void deleteById(Long id) {clienteRepository.deleteById(id);}
}
