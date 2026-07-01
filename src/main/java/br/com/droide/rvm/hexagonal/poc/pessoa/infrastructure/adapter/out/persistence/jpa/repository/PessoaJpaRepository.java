package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.repository;

import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.entity.PessoaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaJpaRepository extends JpaRepository<PessoaEntity, String> {

    boolean existsByCpf(String cpf);
}
