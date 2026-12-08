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
public class Cartao extends Pagamento {
    private String numero;
    private String bandeira;

    protected Cartao() {
    }

    public Cartao(BigDecimal valor, LocalDate dataPagamento,
                  String numero, String bandeira) {
        super(valor, dataPagamento);
        this.numero = numero;
        this.bandeira = bandeira;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getBandeira() { return bandeira; }
    public void setBandeira(String bandeira) { this.bandeira = bandeira; }

    @Override
    public String processar() {
        setStatus("PAGO");
        return "Pagamento no cartão " + bandeira + " processado.";
    }
}
