package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence;

import br.com.droide.rvm.hexagonal.poc.pessoa.application.port.out.PessoaRepositoryPort;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.entity.PessoaEntity;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.mapper.PessoaEntityMapper;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.repository.PessoaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PessoaRepositoryAdapter implements PessoaRepositoryPort {

    private final PessoaJpaRepository pessoaJpaRepository;

    @Override
    public Pessoa salvar(Pessoa pessoa) {
        PessoaEntity entity = PessoaEntityMapper.toEntity(pessoa);
        PessoaEntity salvo = pessoaJpaRepository.save(entity);
        return PessoaEntityMapper.toDomain(salvo);
    }

    @Override
    public Optional<Pessoa> buscarPorCpf(String cpf) {
        return pessoaJpaRepository.findById(cpf)
                .map(PessoaEntityMapper::toDomain);
    }

    @Override
    public List<Pessoa> listarTodas() {
        return pessoaJpaRepository.findAll()
                .stream()
                .map(PessoaEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void excluirPorCpf(String cpf) {
        pessoaJpaRepository.deleteById(cpf);
    }

    @Override
    public boolean existePorCpf(String cpf) {
        return pessoaJpaRepository.existsByCpf(cpf);
    }
}
