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
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Dinheiro extends Pagamento {
    private BigDecimal troco;

    protected Dinheiro() {
    }

    public Dinheiro(BigDecimal valor, LocalDate dataPagamento, BigDecimal troco) {
        super(valor, dataPagamento);
        this.troco = troco;
    }

    public BigDecimal getTroco() { return troco; }
    public void setTroco(BigDecimal troco) { this.troco = troco; }

    @Override
    public String processar() {
        setStatus("PAGO");
        return "Pagamento em dinheiro processado. Troco: R$ " + troco;
    }
}
