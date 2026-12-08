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

@Entity
public class Filme extends Midia {
    private String genero;
    private int duracaoMinutos;
    private String diretor;

    protected Filme() {
    }

    public Filme(String titulo, int ano, String classificacao, String genero,
                 int duracaoMinutos, String diretor) {
        super(titulo, ano, classificacao);
        this.genero = genero;
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }
    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }

    @Override
    public String getDescricao() {
        return "Filme: " + getTitulo() + " (" + getAno() + "), " + genero
                + ", " + duracaoMinutos + " min, direção: " + diretor;
    }
}
