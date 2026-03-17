package br.com.fiap.checkpoint.main;

import br.com.fiap.checkpoint.dao.FuncionarioDAO;
import br.com.fiap.checkpoint.model.Funcionario;
import br.com.fiap.checkpoint.model.FuncionarioPleno;
import br.com.fiap.checkpoint.model.FuncionarioSenior;
import br.com.fiap.checkpoint.util.GeradorSQL;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("fiapPU");

        EntityManager em = emf.createEntityManager();

        FuncionarioDAO dao = new FuncionarioDAO(em);

        System.out.println("=== SALVANDO FUNCIONARIOS ===");

        FuncionarioSenior senior = new FuncionarioSenior();
        senior.setNome("Julia Senior");
        senior.setHorasTrabalhadas(30);
        senior.setValorHora(80);

        dao.salvar(senior);

        FuncionarioPleno pleno = new FuncionarioPleno();
        pleno.setNome("Julia Pleno");
        pleno.setHorasTrabalhadas(30);
        pleno.setValorHora(60);

        dao.salvar(pleno);

        System.out.println("\n=== BUSCANDO SENIOR ===");
        Funcionario fs = dao.buscar(senior.getId());
        if (fs != null) {
            fs.imprimirInformacoes();
        }

        System.out.println("\n=== BUSCANDO PLENO ===");
        Funcionario fp = dao.buscar(pleno.getId());
        if (fp != null) {
            fp.imprimirInformacoes();
        }

        System.out.println("\n=== ATUALIZANDO SENIOR ===");
        senior.setValorHora(100);
        dao.atualizar(senior);

        Funcionario seniorAtualizado = dao.buscar(senior.getId());
        if (seniorAtualizado != null) {
            seniorAtualizado.imprimirInformacoes();
        }
        System.out.println("\n=== REFLECTION SQL ===");
        GeradorSQL.gerarSelect(senior);

        System.out.println("\n=== REMOVENDO PLENO ===");
        dao.remover(pleno.getId());

        Funcionario plenoRemovido = dao.buscar(pleno.getId());
        if (plenoRemovido == null) {
            System.out.println("Funcionario pleno removido com sucesso");
        }

        em.close();
        emf.close();
    }
}