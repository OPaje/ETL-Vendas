package com.example.demo.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendas_invalidas")
public class VendasInvalidas {

    @Id
    Integer id_venda;
    String data;
    String cliente;
    String produto;
    Integer quantidade;
    Float preco_unitario;
    Float valor_total;

    public VendasInvalidas(Integer id_venda, String data, String cliente, String produto, Integer quantidade, Float preco_unitario, Float valor_total) {
        this.id_venda = id_venda;
        this.data = data;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco_unitario = preco_unitario;
        this.valor_total = valor_total;
    }

    public VendasInvalidas() {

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

    public Float getPreco_unitario() {
        return preco_unitario;
    }

    public void setPreco_unitario(Float preco_unitario) {
        this.preco_unitario = preco_unitario;
    }

    public Float getValor_total() {
        return valor_total;
    }

    public void setValor_total(Float valor_total) {
        this.valor_total = valor_total;
    }
}
