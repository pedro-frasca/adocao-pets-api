package br.com.adocao.adocao_api.repository;

import br.com.adocao.adocao_api.model.Raca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RacaRepository extends JpaRepository<Raca, Integer> {
    // Podemos criar métodos customizados, o Spring entende pelo nome!
    List<Raca> findByAnimalId(Integer animalId);
}
