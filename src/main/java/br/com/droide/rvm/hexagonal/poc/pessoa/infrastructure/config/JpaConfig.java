package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.out.persistence.jpa.repository")
public class JpaConfig {
    // Configurações adicionais de JPA se necessário
}
