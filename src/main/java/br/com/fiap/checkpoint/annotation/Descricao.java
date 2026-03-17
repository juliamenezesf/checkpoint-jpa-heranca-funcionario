package br.com.fiap.checkpoint.annotation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Descricao {

    String descricao();

}