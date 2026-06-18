package com.store.baozi.service;

import com.store.baozi.model.Cliente;
import com.store.baozi.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> buscar() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        var cliente = clienteRepository.findById(id);

        if (cliente.isEmpty()) {
            throw new IllegalArgumentException("Nenhum cliente foi encontrado para o ID informado.");
        }

        return cliente.get();
    }

    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }
}
