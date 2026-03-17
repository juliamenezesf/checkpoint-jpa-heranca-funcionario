package br.com.fiap.checkpoint.model;

import jakarta.persistence.Entity;

@Entity
public class FuncionarioPleno extends Funcionario {

    @Override
    public double calcularSalario() {
        return super.calcularSalario() * 1.10;
    }

    @Override
    public void imprimirInformacoes() {
        System.out.println("FUNCIONARIO PLENO");
        super.imprimirInformacoes();
    }
}