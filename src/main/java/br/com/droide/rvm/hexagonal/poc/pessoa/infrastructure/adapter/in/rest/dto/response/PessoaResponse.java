package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PessoaResponse {

    private String cpf;
    private String nome;
    private String email;
}
