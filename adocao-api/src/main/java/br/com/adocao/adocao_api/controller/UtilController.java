package br.com.adocao.adocao_api.controller;

import br.com.adocao.adocao_api.model.Animal;
import br.com.adocao.adocao_api.model.Raca;
import br.com.adocao.adocao_api.repository.AnimalRepository;
import br.com.adocao.adocao_api.repository.RacaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utils")
@CrossOrigin
public class UtilController {

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private RacaRepository racaRepository;

    // GET http://localhost:8080/api/utils/animais
    @GetMapping("/animais")
    public List<Animal> listAnimais() {
        return animalRepository.findAll();
    }

    // GET http://localhost:8080/api/utils/racas/1 (para raças de cachorro)
    @GetMapping("/racas/{animalId}")
    public List<Raca> listRacasPorAnimal(@PathVariable Integer animalId) {
        return racaRepository.findByAnimalId(animalId);
    }
}
