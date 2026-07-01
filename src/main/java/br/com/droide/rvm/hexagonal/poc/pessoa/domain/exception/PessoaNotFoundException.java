package br.com.droide.rvm.hexagonal.poc.pessoa.domain.exception;

public class PessoaNotFoundException extends RuntimeException {

    public PessoaNotFoundException(String cpf) {
        super("Pessoa não encontrada para o CPF: " + cpf);
    }
}
