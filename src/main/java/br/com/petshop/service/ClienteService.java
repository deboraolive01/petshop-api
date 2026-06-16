package br.com.petshop.service;

import br.com.petshop.model.Cliente;
import br.com.petshop.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public Cliente atualizar(Long id, Cliente cliente) {
        Cliente clienteExistente = repository.findById(id).orElse(null);

        if (clienteExistente != null) {
            clienteExistente.setNome(cliente.getNome());
            clienteExistente.setTelefone(cliente.getTelefone());
            clienteExistente.setEmail(cliente.getEmail());
            clienteExistente.setCpf(cliente.getCpf());
            clienteExistente.setEndereco(cliente.getEndereco());

            return repository.save(clienteExistente);
        }

        return null;
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}