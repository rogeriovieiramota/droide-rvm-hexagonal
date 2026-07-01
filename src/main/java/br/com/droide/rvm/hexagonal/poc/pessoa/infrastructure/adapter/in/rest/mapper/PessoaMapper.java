package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.mapper;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.valueobject.Cpf;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.dto.request.PessoaRequest;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.dto.response.PessoaResponse;

public class PessoaMapper {

    private PessoaMapper() {
    }

    public static Pessoa toDomain(PessoaRequest request) {
        return new Pessoa(
                new Cpf(request.getCpf()),
                request.getNome(),
                request.getEmail()
        );
    }

    public static PessoaResponse toResponse(Pessoa pessoa) {
        return new PessoaResponse(
                pessoa.getCpf().getValor(),
                pessoa.getNome(),
                pessoa.getEmail()
        );
    }
}
