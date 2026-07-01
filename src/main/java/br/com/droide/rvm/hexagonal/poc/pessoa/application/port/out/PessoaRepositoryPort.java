package br.com.droide.rvm.hexagonal.poc.pessoa.application.port.out;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;

import java.util.List;
import java.util.Optional;

public interface PessoaRepositoryPort {

    Pessoa salvar(Pessoa pessoa);

    Optional<Pessoa> buscarPorCpf(String cpf);

    List<Pessoa> listarTodas();

    void excluirPorCpf(String cpf);

    boolean existePorCpf(String cpf);
}
