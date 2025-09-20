package br.com.adocao.adocao_api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity(name = "Pet")
@Table(name = "pets")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    private Integer idade;

    @Column(precision = 5, scale = 2)
    private BigDecimal peso;

    @Column(columnDefinition = "TEXT") // Para campos de texto mais longos
    private String saude;

    @Enumerated(EnumType.STRING) // Diz ao JPA para salvar o nome do enum ("Macho", "Fêmea")
    @Column(nullable = false)
    private Sexo sexo;

    @Enumerated(EnumType.STRING)
    private Status status = Status.disponivel; // Valor padrão

    @ManyToOne
    @JoinColumn(name = "animal_id")
    private Animal animal;

    @ManyToOne
    @JoinColumn(name = "raca_id")
    private Raca raca;
// -------------------------------GETTERS E SETTERS--------------------------------------------

    public Pet(Integer id, String nome, Integer idade, BigDecimal peso, String saude, Sexo sexo, Status status, Animal animal, Raca raca) {

        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.saude = saude;
        this.sexo = sexo;
        this.status = status;
        this.animal = animal;
        this.raca = raca;
    }

    public Pet() {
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

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public String getSaude() {
        return saude;
    }

    public void setSaude(String saude) {
        this.saude = saude;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public Raca getRaca() {
        return raca;
    }

    public void setRaca(Raca raca) {
        this.raca = raca;
    }
}
