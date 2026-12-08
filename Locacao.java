/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locadorabdoo;
/**
 *
 * @author jose
 */
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Locacao {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Funcionario funcionario;

    private LocalDate dataLocacao;
    private LocalDate dataDevolucao;
    private BigDecimal valorTotal;
    private String status;

    @OneToMany(mappedBy = "locacao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemLocacao> itens = new ArrayList<>();

    @OneToOne(mappedBy = "locacao", cascade = CascadeType.ALL, orphanRemoval = true)
    private Pagamento pagamento;

    protected Locacao() {
    }

    public Locacao(Cliente cliente, Funcionario funcionario, LocalDate dataLocacao) {
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.dataLocacao = dataLocacao;
        this.valorTotal = BigDecimal.ZERO;
        this.status = "ABERTA";
    }

    public void adicionarItem(Midia midia, int quantidade, BigDecimal valorUnitario) {
        ItemLocacao item = new ItemLocacao(this, midia, quantidade, valorUnitario);
        itens.add(item);
        calcularTotal();
    }

    public void removerItem(ItemLocacao item) {
        itens.remove(item);
        item.setLocacao(null);
        calcularTotal();
    }

    public BigDecimal calcularTotal() {
        valorTotal = itens.stream()
                .map(ItemLocacao::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return valorTotal;
    }

    public void definirPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
        if (pagamento != null) {
            pagamento.setLocacao(this);
        }
    }

    public void finalizar(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
        this.status = "FINALIZADA";
    }

    public Long getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Funcionario getFuncionario() { return funcionario; }
    public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }
    public LocalDate getDataLocacao() { return dataLocacao; }
    public void setDataLocacao(LocalDate dataLocacao) { this.dataLocacao = dataLocacao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public String getStatus() { return status; }
    public List<ItemLocacao> getItens() { return itens; }
    public Pagamento getPagamento() { return pagamento; }
}
