package com.example.rest_aula.entities;

import com.example.rest_aula.util.ProdutoStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING) // Garante que o JPA salve a STRING ("DISPONIVEL") no banco
    @Column(nullable = false)
    private ProdutoStatus estado;

    public Produto() {}

    public Produto(String nome, ProdutoStatus estado) {
        this.nome = nome;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ProdutoStatus getEstado() {
        return estado;
    }

    public void setEstado(ProdutoStatus estado) {this.estado = estado;}
}