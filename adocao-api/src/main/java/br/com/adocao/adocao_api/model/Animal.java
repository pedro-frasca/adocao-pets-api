package br.com.adocao.adocao_api.model;

import jakarta.persistence.*;

@Entity(name = "Animal") // Marca esta classe como uma entidade JPA (conectada a uma tabela)
@Table(name = "animais") // Especifica o nome da tabela no banco
public class Animal {

    @Id // Marca o campo como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Usa a estratégia de auto-incremento do banco
    private Integer id;

    @Column(nullable = false, length = 50) // Mapeia para uma coluna, não pode ser nula
    private String nome;
// -------------------------------GETTERS E SETTERS--------------------------------------------
    public Animal(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Animal () {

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
}
