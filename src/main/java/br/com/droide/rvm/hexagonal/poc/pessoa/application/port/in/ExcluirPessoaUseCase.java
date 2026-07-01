package br.com.droide.rvm.hexagonal.poc.pessoa.application.port.in;

public interface ExcluirPessoaUseCase {

    void excluirPorCpf(String cpf);
}
