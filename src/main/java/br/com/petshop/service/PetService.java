package br.com.petshop.service;

import br.com.petshop.model.Pet;
import br.com.petshop.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository repository;

    public PetService(PetRepository repository) {
        this.repository = repository;
    }

    public List<Pet> listarTodos() {
        return repository.findAll();
    }

    public Pet buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Pet salvar(Pet pet) {
        return repository.save(pet);
    }

    public Pet atualizar(Long id, Pet pet) {
        Pet petExistente = repository.findById(id).orElse(null);

        if (petExistente != null) {
            petExistente.setNome(pet.getNome());
            petExistente.setEspecie(pet.getEspecie());
            petExistente.setRaca(pet.getRaca());
            petExistente.setIdade(pet.getIdade());
            petExistente.setCliente(pet.getCliente());

            return repository.save(petExistente);
        }

        return null;
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}