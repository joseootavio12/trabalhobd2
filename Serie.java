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
public class Serie extends Midia {
    private int temporadas;
    private int episodios;

    protected Serie() {
    }

    public Serie(String titulo, int ano, String classificacao,
                 int temporadas, int episodios) {
        super(titulo, ano, classificacao);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }

    public int getTemporadas() { return temporadas; }
    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }
    public int getEpisodios() { return episodios; }
    public void setEpisodios(int episodios) { this.episodios = episodios; }

    @Override
    public String getDescricao() {
        return "Série: " + getTitulo() + " (" + getAno() + "), "
                + temporadas + " temporadas e " + episodios + " episódios";
    }
}
