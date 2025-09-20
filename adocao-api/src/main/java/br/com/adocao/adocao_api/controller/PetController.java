package br.com.adocao.adocao_api.controller;

import br.com.adocao.adocao_api.model.Pet;
import br.com.adocao.adocao_api.repository.PetRepository;
import br.com.adocao.adocao_api.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin

public class PetController {

    // Agora injetamos o Service, e não mais o Repository!
    @Autowired
    private PetService petService;

    @GetMapping
    public List<Pet> listarTodos() {
        // Apenas chama o service
        return petService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pet> buscarPorId(@PathVariable Integer id) {
        // O controller continua responsável por montar a resposta HTTP
        return petService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pet> adicionarPet(@RequestBody Pet pet) {
        Pet novoPet = petService.salvarPet(pet);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPet);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pet> atualizarPet(@PathVariable Integer id, @RequestBody Pet petDetalhes) {
        return petService.atualizarPet(id, petDetalhes)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPet(@PathVariable Integer id) {
        if (petService.deletarPet(id)) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.notFound().build(); // 404 Not Found
    }
}
