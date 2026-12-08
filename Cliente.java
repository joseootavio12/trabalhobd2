/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locadorabdoo;
/**
 *
 * @author jose
 */
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class Cliente extends Pessoa {
    private String email;

    @Embedded
    private Endereco endereco;

    private LocalDate dataCadastro;

    protected Cliente() {
    }

    public Cliente(String nome, String documento, LocalDate nascimento,
                   String email, Endereco endereco, LocalDate dataCadastro) {
        super(nome, documento, nascimento);
        this.email = email;
        this.endereco = endereco;
        this.dataCadastro = dataCadastro;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }

    @Override
    public String getTipo() { return "Cliente"; }
}
