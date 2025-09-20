package br.com.adocao.adocao_api.model;

import jakarta.persistence.*;

@Entity(name = "Raca")
@Table(name = "racas")
public class Raca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String nome;

    // Muitos para Um: Muitas raças podem pertencer a um tipo de animal
    @ManyToOne
    @JoinColumn(name = "animal_id") // Nome da coluna da chave estrangeira no banco
    private Animal animal;

    // -------------------------------GETTERS E SETTERS--------------------------------------------

    public Raca(Integer id, String nome, Animal animal) {
        this.id = id;
        this.nome = nome;
        this.animal = animal;
    }

    public Raca() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
}
