package com.example.chamados.service;

import com.example.chamados.dto.ChamadoRequest;
import com.example.chamados.dto.ChamadoResponse;
import com.example.chamados.dto.ChamadoUpdateRequest;
import com.example.chamados.entity.Categoria;
import com.example.chamados.entity.Chamado;
import com.example.chamados.entity.Status;
import com.example.chamados.exception.RecursoNaoEncontradoException;
import com.example.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final CategoriaService categoriaService;

    public ChamadoService(ChamadoRepository chamadoRepository, CategoriaService categoriaService) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaService = categoriaService;
    }

    public ChamadoResponse cadastrar(ChamadoRequest request) {
        Categoria categoria = categoriaService.buscarEntidade(request.categoriaId());

        Chamado chamado = new Chamado();
        chamado.setTitulo(request.titulo());
        chamado.setDescricao(request.descricao());
        chamado.setLocal(request.local());
        chamado.setPrioridade(request.prioridade());
        chamado.setCategoria(categoria);
        chamado.setStatus(Status.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now().withNano(0));

        return new ChamadoResponse(chamadoRepository.save(chamado));
    }

    public List<ChamadoResponse> listar() {
        return chamadoRepository.findAll().stream()
                .map(chamado -> new ChamadoResponse(chamado))
                .toList();
    }

    public ChamadoResponse buscarPorId(Long id) {
        return new ChamadoResponse(buscarEntidade(id));
    }

    public ChamadoResponse atualizar(Long id, ChamadoUpdateRequest request) {
        Chamado chamado = buscarEntidade(id);
        Categoria categoria = categoriaService.buscarEntidade(request.categoriaId());

        chamado.setTitulo(request.titulo());
        chamado.setDescricao(request.descricao());
        chamado.setLocal(request.local());
        chamado.setPrioridade(request.prioridade());
        chamado.setStatus(request.status());
        chamado.setCategoria(categoria);

        return new ChamadoResponse(chamadoRepository.save(chamado));
    }

    public void excluir(Long id) {
        Chamado chamado = buscarEntidade(id);
        chamadoRepository.delete(chamado);
    }

    private Chamado buscarEntidade(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado: " + id));
    }
}
