package br.com.petshop.service;

import br.com.petshop.model.Agendamento;
import br.com.petshop.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;

    public AgendamentoService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public List<Agendamento> listarTodos() {
        return repository.findAll();
    }

    public Agendamento salvar(Agendamento agendamento) {
        return repository.save(agendamento);
    }
}