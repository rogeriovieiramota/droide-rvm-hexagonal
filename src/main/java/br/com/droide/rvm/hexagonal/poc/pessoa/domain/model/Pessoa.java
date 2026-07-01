package br.com.droide.rvm.hexagonal.poc.pessoa.domain.model;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.valueobject.Cpf;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Pessoa {

    private final Cpf cpf;
    private final String nome;
    private final String email;

    public Pessoa alterarDados(String novoNome, String novoEmail) {
        return new Pessoa(this.cpf, novoNome, novoEmail);
    }
}

