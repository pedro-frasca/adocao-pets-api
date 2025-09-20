package br.com.adocao.adocao_api.repository;

import br.com.adocao.adocao_api.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // opcional, mas boa prática
public interface PetRepository extends JpaRepository<Pet, Integer> {
    // JpaRepository<TipoDaEntidade, TipoDoId>
    // Todos os métodos CRUD básicos já estão disponíveis!
}
