package br.com.droide.rvm.hexagonal.poc.pessoa.domain.valueobject;

import br.com.droide.rvm.hexagonal.poc.pessoa.domain.exception.NegocioException;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class Cpf {

    private final String valor;

    public Cpf(String valor) {
        if (valor == null || !valor.matches("\\d{11}")) {
            throw new NegocioException("CPF inválido. Deve conter exatamente 11 dígitos numéricos.");
        }
        this.valor = valor;
    }

    @Override
    public String toString() {
        return valor;
    }
}

