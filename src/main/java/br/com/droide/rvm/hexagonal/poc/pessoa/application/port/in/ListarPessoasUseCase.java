package br.com.droide.rvm.hexagonal.poc.pessoa.application.port.in;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;

import java.util.List;

public interface ListarPessoasUseCase {

    List<Pessoa> listarTodas();
}
