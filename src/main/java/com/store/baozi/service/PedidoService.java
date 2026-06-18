package com.store.baozi.service;

import com.store.baozi.model.Pedido;
import com.store.baozi.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteService clienteService,
                         ProdutoService produtoService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
    }

    public Pedido registrar(Pedido pedido) {
        clienteService.buscarPorId(pedido.getIdCliente());
        produtoService.buscarPorId(pedido.getIdProduto());
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> buscar() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        var pedido = pedidoRepository.findById(id);

        if (pedido.isEmpty()) {
            throw new IllegalArgumentException("Nenhum produto foi encontrado para o ID informado.");
        }

        return pedido.get();
    }

    public void cancelar(Long id) {
        pedidoRepository.deleteById(id);
    }
}
