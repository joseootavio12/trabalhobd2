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
public class Pix extends Pagamento {
    private String chave;

    protected Pix() {
    }

    public Pix(BigDecimal valor, LocalDate dataPagamento, String chave) {
        super(valor, dataPagamento);
        this.chave = chave;
    }

    public String getChave() { return chave; }
    public void setChave(String chave) { this.chave = chave; }

    @Override
    public String processar() {
        setStatus("PAGO");
        return "Pagamento via Pix processado. Chave: " + chave;
    }
}
