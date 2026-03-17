package br.com.fiap.checkpoint.model;
import jakarta.persistence.Entity;
import br.com.fiap.checkpoint.annotation.Descricao;

@Entity
@Descricao(descricao = "TB_FUNCIONARIO")
public class FuncionarioSenior extends Funcionario {
    @Override
    public double calcularSalario() {

        double salarioBase = super.calcularSalario();

        int blocos = getHorasTrabalhadas() / 15;

        double bonus = blocos * 200;

        return salarioBase + bonus;
    }

    @Override
    public void imprimirInformacoes() {

        System.out.println("FUNCIONARIO SENIOR");
        super.imprimirInformacoes();
    }

}