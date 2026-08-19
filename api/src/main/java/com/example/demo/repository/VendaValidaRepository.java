package com.example.demo.repository;

import com.example.demo.dto.Venda;
import com.example.demo.dto.VendasValidas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendaValidaRepository extends JpaRepository<VendasValidas, Integer> {
}
