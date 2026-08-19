package com.example.demo.service;

import com.example.demo.dto.Venda;
import com.example.demo.dto.VendasInvalidas;
import com.example.demo.dto.VendasValidas;
import com.example.demo.repository.VendaInvalidaRepository;
import com.example.demo.repository.VendaValidaRepository;
import org.springframework.stereotype.Service;
import com.example.demo.repository.VendaRepository;

import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final VendaValidaRepository vendaValidaRepository;
    private final VendaInvalidaRepository vendaInvalidaRepository;


    public VendaService(VendaRepository vendaRepository, VendaValidaRepository vendaValidaRepository, VendaInvalidaRepository vendaInvalidaRepository) {
        this.vendaRepository = vendaRepository;
        this.vendaValidaRepository = vendaValidaRepository;
        this.vendaInvalidaRepository = vendaInvalidaRepository;
    }

    public List<Venda> findAll() {
        return vendaRepository.findAll();
    }

    public void save(List<Venda> vendas) {
        vendaRepository.saveAll(vendas);

    }

    public void saveValida(List<VendasValidas> vendasValidas) {
        vendaValidaRepository.saveAll(vendasValidas);
    }

    public void saveInvalida(List<VendasInvalidas> vendasInvalidas) {
        vendaInvalidaRepository.saveAll(vendasInvalidas);
    }
}
