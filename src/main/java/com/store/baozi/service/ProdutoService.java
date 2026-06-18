package com.store.baozi.service;

import com.store.baozi.model.Produto;
import com.store.baozi.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> buscar() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        var produto = produtoRepository.findById(id);

        if (produto.isEmpty()) {
            throw new IllegalArgumentException("Nenhum produto foi encontrado para o ID informado.");
        }

        return produto.get();
    }

    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }
}
