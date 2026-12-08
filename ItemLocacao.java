/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locadorabdoo;
/**
 *
 * @author jose
 */
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;

@Entity
public class ItemLocacao {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Locacao locacao;

    @ManyToOne
    private Midia midia;

    private int quantidade;
    private BigDecimal valorUnitario;

    protected ItemLocacao() {
    }

    public ItemLocacao(Locacao locacao, Midia midia,
                       int quantidade, BigDecimal valorUnitario) {
        this.locacao = locacao;
        this.midia = midia;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
    }

    public BigDecimal getSubtotal() {
        return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public Long getId() { return id; }
    public Locacao getLocacao() { return locacao; }
    public void setLocacao(Locacao locacao) { this.locacao = locacao; }
    public Midia getMidia() { return midia; }
    public void setMidia(Midia midia) { this.midia = midia; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal valorUnitario) { this.valorUnitario = valorUnitario; }
}
