package br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest;

import br.com.droide.rvm.hexagonal.poc.pessoa.application.port.in.*;
import br.com.droide.rvm.hexagonal.poc.pessoa.domain.model.Pessoa;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.dto.request.PessoaRequest;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.dto.response.PessoaResponse;
import br.com.droide.rvm.hexagonal.poc.pessoa.infrastructure.adapter.in.rest.mapper.PessoaMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
@RequiredArgsConstructor
public class PessoaController {

    private final ConsultarPessoaUseCase consultarPessoaUseCase;
    private final ListarPessoasUseCase listarPessoasUseCase;
    private final GerarRelatorioPessoasUseCase gerarRelatorioPessoasUseCase;
    private final IncluirPessoaUseCase incluirPessoaUseCase;
    private final AlterarPessoaUseCase alterarPessoaUseCase;
    private final ExcluirPessoaUseCase excluirPessoaUseCase;

    @GetMapping("/{cpf}")
    public ResponseEntity<PessoaResponse> consultar(@PathVariable String cpf) {
        Pessoa pessoa = consultarPessoaUseCase.consultarPorCpf(cpf);
        return ResponseEntity.ok(PessoaMapper.toResponse(pessoa));
    }

    @GetMapping
    public ResponseEntity<List<PessoaResponse>> listar() {
        List<PessoaResponse> lista = listarPessoasUseCase.listarTodas()
                .stream()
                .map(PessoaMapper::toResponse)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<PessoaResponse>> relatorio() {
        List<PessoaResponse> lista = gerarRelatorioPessoasUseCase.gerarRelatorio()
                .stream()
                .map(PessoaMapper::toResponse)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<PessoaResponse> incluir(@Valid @RequestBody PessoaRequest request) {
        Pessoa pessoa = PessoaMapper.toDomain(request);
        Pessoa salva = incluirPessoaUseCase.incluir(pessoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(PessoaMapper.toResponse(salva));
    }

    @PutMapping("/{cpf}")
    public ResponseEntity<PessoaResponse> alterar(@PathVariable String cpf,
                                                  @Valid @RequestBody PessoaRequest request) {
        // Garante que o CPF do path prevalece
        request.setCpf(cpf);
        Pessoa pessoa = PessoaMapper.toDomain(request);
        Pessoa alterada = alterarPessoaUseCase.alterar(pessoa);
        return ResponseEntity.ok(PessoaMapper.toResponse(alterada));
    }

    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> excluir(@PathVariable String cpf) {
        excluirPessoaUseCase.excluirPorCpf(cpf);
        return ResponseEntity.noContent().build();
    }
}
