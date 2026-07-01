package br.com.droide.rvm.hexagonal.poc.pessoa.application.service;

import br.com.droide.rvm.hexagonal.poc.pessoa.application.port.in.*;
import br.com.droide.rvm.hexagonal.poc.pessoa.application.port.out.PessoaRepositoryPort;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.exception.NegocioException;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.exception.PessoaNotFoundException;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PessoaService implements
        ConsultarPessoaUseCase,
        ListarPessoasUseCase,
        GerarRelatorioPessoasUseCase,
        IncluirPessoaUseCase,
        AlterarPessoaUseCase,
        ExcluirPessoaUseCase {

    private final PessoaRepositoryPort pessoaRepositoryPort;

    @Override
    public Pessoa consultarPorCpf(String cpf) {
        return pessoaRepositoryPort.buscarPorCpf(cpf)
                .orElseThrow(() -> new PessoaNotFoundException(cpf));
    }

    @Override
    public List<Pessoa> listarTodas() {
        return pessoaRepositoryPort.listarTodas();
    }

    @Override
    public List<Pessoa> gerarRelatorio() {
        // Aqui poderia ter lógica de negócio específica de relatório
        return pessoaRepositoryPort.listarTodas();
    }

    @Override
    public Pessoa incluir(Pessoa pessoa) {
        if (pessoaRepositoryPort.existePorCpf(pessoa.getCpf().getValor())) {
            throw new NegocioException("Já existe pessoa cadastrada com o CPF: " + pessoa.getCpf().getValor());
        }
        return pessoaRepositoryPort.salvar(pessoa);
    }

    @Override
    public Pessoa alterar(Pessoa pessoa) {
        if (!pessoaRepositoryPort.existePorCpf(pessoa.getCpf().getValor())) {
            throw new PessoaNotFoundException(pessoa.getCpf().getValor());
        }
        return pessoaRepositoryPort.salvar(pessoa);
    }

    @Override
    public void excluirPorCpf(String cpf) {
        if (!pessoaRepositoryPort.existePorCpf(cpf)) {
            throw new PessoaNotFoundException(cpf);
        }
        pessoaRepositoryPort.excluirPorCpf(cpf);
    }
}
