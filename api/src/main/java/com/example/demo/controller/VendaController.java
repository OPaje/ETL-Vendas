package com.example.demo.controller;

import com.example.demo.dto.Venda;
import com.example.demo.dto.VendasInvalidas;
import com.example.demo.dto.VendasValidas;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.VendaService;

import java.util.List;

@RestController
@RequestMapping("/venda")
public class VendaController {
    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Venda>> listAll() {
        List<Venda> vendas = vendaService.findAll();

        return ResponseEntity.ok(vendas);
    }

    @PostMapping()
    public ResponseEntity<?> save(@RequestBody List<Venda> venda) {
        vendaService.save(venda);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/save/validas")
    public ResponseEntity<?> saveValida(@RequestBody List<VendasValidas> venda) {
        vendaService.saveValida(venda);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/save/invalidas")
    public ResponseEntity<?> saveInvalida(@RequestBody List<VendasInvalidas> venda) {
        vendaService.saveInvalida(venda);
        return ResponseEntity.ok().build();
    }

}
