/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locadorabdoo;
/**
 *
 * @author jose
 */
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Funcionario extends Pessoa {
    private String senha;
    private String cargo;
    private BigDecimal salario;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "rua", column = @Column(name = "funcionario_rua")),
        @AttributeOverride(name = "cidade", column = @Column(name = "funcionario_cidade")),
        @AttributeOverride(name = "estado", column = @Column(name = "funcionario_estado")),
        @AttributeOverride(name = "cep", column = @Column(name = "funcionario_cep"))
    })
    private Endereco endereco;

    protected Funcionario() {
    }

    public Funcionario(String nome, String documento, LocalDate nascimento,
                       String senha, String cargo, BigDecimal salario, Endereco endereco) {
        super(nome, documento, nascimento);
        this.senha = senha;
        this.cargo = cargo;
        this.salario = salario;
        this.endereco = endereco;
    }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public BigDecimal getSalario() { return salario; }
    public void setSalario(BigDecimal salario) { this.salario = salario; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    @Override
    public String getTipo() { return "Funcionário"; }
}
