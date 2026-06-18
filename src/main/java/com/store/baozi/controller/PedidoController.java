package com.store.baozi.controller;

import com.store.baozi.model.Pedido;
import com.store.baozi.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<Pedido> salvar(@RequestBody Pedido cliente) {
        var resultado = pedidoService.registrar(cliente);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> buscar() {
        var resultado = pedidoService.buscar();
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        var resultado = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        pedidoService.cancelar(id);
        return ResponseEntity.noContent().build();
    }
}
