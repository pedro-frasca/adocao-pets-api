package br.com.adocao.adocao_api.service;

import br.com.adocao.adocao_api.model.Pet;
import br.com.adocao.adocao_api.repository.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Anotação que marca esta classe como um componente de serviço do Spring
public class PetService {

    @Autowired
    private PetRepository petRepository; // O Service agora conversa com o Repository

    public List<Pet> listarTodos() {
        return petRepository.findAll();
    }

    public Optional<Pet> buscarPorId(Integer id) {
        return petRepository.findById(id);
    }

    @Transactional // Garante que a operação seja atômica (ou tudo ou nada)
    public Pet salvarPet(Pet pet) {
        // Aqui poderíamos adicionar lógicas de negócio no futuro
        // Ex: validar se a raça é compatível com o animal, etc
        return petRepository.save(pet);
    }

    @Transactional
    public Optional<Pet> atualizarPet(Integer id, Pet petDetalhes) {
        return petRepository.findById(id)
                .map(petExistente -> {
                    petExistente.setNome(petDetalhes.getNome());
                    petExistente.setIdade(petDetalhes.getIdade());
                    petExistente.setPeso(petDetalhes.getPeso());
                    petExistente.setSaude(petDetalhes.getSaude());
                    petExistente.setSexo(petDetalhes.getSexo());
                    petExistente.setStatus(petDetalhes.getStatus());
                    petExistente.setAnimal(petDetalhes.getAnimal());
                    petExistente.setRaca(petDetalhes.getRaca());
                    return petRepository.save(petExistente);
                });
    }

    @Transactional
    public boolean deletarPet(Integer id) {
        if (petRepository.existsById(id)){
            petRepository.deleteById(id);
            return true; // Deletado com sucesso
        }
        return false; // Não encontrado
    }
}
