package br.com.fiap.checkpoint.dao;

import br.com.fiap.checkpoint.model.Funcionario;
import jakarta.persistence.EntityManager;

public class FuncionarioDAO {

    private EntityManager em;

    public FuncionarioDAO(EntityManager em) {
        this.em = em;
    }

    public void salvar(Funcionario f) {
        em.getTransaction().begin();
        em.persist(f);
        em.getTransaction().commit();
        System.out.println("INSERT realizado no banco");
    }

    public Funcionario buscar(Long id) {
        Funcionario f = em.find(Funcionario.class, id);

        if (f != null) {
            System.out.println("SELECT realizado no banco");
        } else {
            System.out.println("Funcionario não encontrado");
        }

        return f;
    }

    public void atualizar(Funcionario f) {
        em.getTransaction().begin();
        em.merge(f);
        em.getTransaction().commit();
        System.out.println("UPDATE realizado no banco");
    }

    public void remover(Long id) {
        Funcionario f = em.find(Funcionario.class, id);

        if (f != null) {
            em.getTransaction().begin();
            em.remove(f);
            em.getTransaction().commit();
            System.out.println("DELETE realizado no banco");
        } else {
            System.out.println("Funcionario não encontrado para remoção");
        }
    }
}