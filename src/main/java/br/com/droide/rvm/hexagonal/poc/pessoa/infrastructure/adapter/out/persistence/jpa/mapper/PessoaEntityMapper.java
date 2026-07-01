package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.mapper;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.valueobject.Cpf;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.entity.PessoaEntity;

public class PessoaEntityMapper {

    private PessoaEntityMapper() {
    }

    public static PessoaEntity toEntity(Pessoa pessoa) {
        PessoaEntity entity = new PessoaEntity();
        entity.setCpf(pessoa.getCpf().getValor());
        entity.setNome(pessoa.getNome());
        entity.setEmail(pessoa.getEmail());
        return entity;
    }

    public static Pessoa toDomain(PessoaEntity entity) {
        return new Pessoa(
                new Cpf(entity.getCpf()),
                entity.getNome(),
                entity.getEmail()
        );
    }
}
