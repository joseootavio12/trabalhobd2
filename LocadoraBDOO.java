/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locadorabdoo;
/**
 *
 * @author jose
 */
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class LocadoraBDOO {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            // Cria/abre o arquivo do banco na pasta de execução do projeto.
            emf = Persistence.createEntityManagerFactory("LocadoraBDOO.odb");
            em = emf.createEntityManager();

            em.getTransaction().begin();

            Endereco enderecoCliente = new Endereco(
                    "Rua A", "Estrela do Sul", "MG", "38525-000");

            Endereco enderecoFuncionario = new Endereco(
                    "Rua B", "Estrela do Sul", "MG", "38525-000");

            Cliente cliente = new Cliente(
                    "Ana Souza", "12345678900",
                    LocalDate.of(2000, 5, 10),
                    "ana@email.com", enderecoCliente, LocalDate.now());

            Funcionario funcionario = new Funcionario(
                    "José Otávio", "98765432100",
                    LocalDate.of(2000, 1, 1),
                    "senha123", "Gerente",
                    new BigDecimal("2500.00"), enderecoFuncionario);

            Filme filme = new Filme(
                    "Matrix", 1999, "14 anos",
                    "Ficção científica", 136, "Lana e Lilly Wachowski");

            Serie serie = new Serie(
                    "Dark", 2017, "16 anos", 3, 26);
            
            em.persist(cliente);
            em.persist(funcionario);
            em.persist(filme);
            em.persist(serie);

            Locacao locacao = new Locacao(cliente, funcionario, LocalDate.now());
            locacao.adicionarItem(filme, 1, new BigDecimal("15.00"));
            locacao.adicionarItem(serie, 1, new BigDecimal("20.00"));

            Pix pix = new Pix(
                    locacao.calcularTotal(), LocalDate.now(), "ana@email.com");
            System.out.println(pix.processar());
            locacao.definirPagamento(pix);

            em.persist(locacao);

            em.getTransaction().commit();
            
            
            System.out.println("\\n=== OBJETOS PERSISTIDOS ===");
            System.out.println("Cliente: " + cliente.getNome());
            System.out.println("Funcionário: " + funcionario.getNome());
            System.out.println("Mídias: " + filme.getDescricao());
            System.out.println("Mídias: " + serie.getDescricao());
            System.out.println("Locação ID: " + locacao.getId());
            System.out.println("Total: R$ " + locacao.getValorTotal());

            System.out.println("\\n=== CONSULTA POLIMÓRFICA DE PESSOAS ===");
            List<Pessoa> pessoas = em.createQuery(
                    "SELECT p FROM Pessoa p", Pessoa.class).getResultList();

            for (Pessoa pessoa : pessoas) {
                System.out.println(pessoa.getTipo() + ": " + pessoa.getNome());
            }

            System.out.println("\\n=== CONSULTA POLIMÓRFICA DE MÍDIAS ===");
            List<Midia> midias = em.createQuery(
                    "SELECT m FROM Midia m", Midia.class).getResultList();

            for (Midia midia : midias) {
                System.out.println(midia.getDescricao());
            }

            System.out.println("\\n=== CONSULTA DE LOCAÇÕES ===");
            List<Locacao> locacoes = em.createQuery(
                    "SELECT l FROM Locacao l", Locacao.class).getResultList();

            for (Locacao l : locacoes) {
                System.out.println("Locação " + l.getId()
                        + " | Cliente: " + l.getCliente().getNome()
                        + " | Itens: " + l.getItens().size()
                        + " | Total: R$ " + l.getValorTotal());
            }

            System.out.println("\\nExecução concluída com sucesso!");

        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Erro durante a execução:");
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }
}
