package br.com.droide.rvm.hexagonal.poc.pessoa.application.port.in;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;

public interface IncluirPessoaUseCase {

    Pessoa incluir(Pessoa pessoa);
}
