package br.com.fiap.checkpoint.util;

import br.com.fiap.checkpoint.annotation.Descricao;

public class GeradorSQL {

    public static void gerarSelect(Object obj) {

        Class<?> classe = obj.getClass();

        if (classe.isAnnotationPresent(Descricao.class)) {

            Descricao desc = classe.getAnnotation(Descricao.class);

            String tabela = desc.descricao();

            String sql = "SELECT * FROM " + tabela;

            System.out.println("SQL GERADO:");
            System.out.println(sql);
        }
    }
}