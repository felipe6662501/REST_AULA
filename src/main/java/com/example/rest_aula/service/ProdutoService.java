package com.example.rest_aula.service;

import com.example.rest_aula.repositories.ProdutoRepository;
import com.example.rest_aula.entities.Produto;
import com.example.rest_aula.util.ProdutoDuplicadoException;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {this.produtoRepository = produtoRepository;}

    public List<Produto> findAll() {return produtoRepository.findAll();}

    public Optional<Produto> findById(Long id) {return produtoRepository.findById(id);}

    public Produto save(Produto produto) {
        if (produtoRepository.existsByNome(produto.getNome())) {
            throw new ProdutoDuplicadoException("Já existe um produto cadastrado com o nome: " + produto.getNome());
        }
        return produtoRepository.save(produto);
    }

    public boolean existsById(Long id) {return produtoRepository.existsById(id);}

    public void deleteById(Long id) {produtoRepository.deleteById(id);}
}
