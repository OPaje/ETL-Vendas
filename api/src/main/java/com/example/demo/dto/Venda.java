package com.example.demo.dto;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "vendas_pd")
public class Venda {

    @Id
    Integer id_venda;
    String data;
    String cliente;
    String produto;
    Integer quantidade;
    String preco_unitario;

    public Venda(Integer id_venda, String data, String cliente, String produto, Integer quantidade, String preco_unitario) {
        this.id_venda = id_venda;
        this.data = data;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco_unitario = preco_unitario;
    }

    public Venda() {

    }


    public Integer getId_venda() {
        return id_venda;
    }

    public void setId_venda(Integer id_venda) {
        this.id_venda = id_venda;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getPreco_unitario() {
        return preco_unitario;
    }

    public void setPreco_unitario(String preco_unitario) {
        this.preco_unitario = preco_unitario;
    }

}
