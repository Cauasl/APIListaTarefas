package br.com.apilistatarefas.service;

import br.com.apilistatarefas.DTO.TarefaDTO;
import br.com.apilistatarefas.DTO.TarefaDTOCompleta;
import br.com.apilistatarefas.database.model.TarefaModel;
import br.com.apilistatarefas.database.model.TarefaStatus;
import br.com.apilistatarefas.database.repository.IRepositorioTarefas;
import br.com.apilistatarefas.exceptions.ExcecaoTarefaCampoInvalido;
import br.com.apilistatarefas.exceptions.ExcecaoTarefaNaoEncontrada;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {
    private final IRepositorioTarefas repository;

    public List<TarefaModel> listarTarefas() {
        return repository.findAll();
    }

    public TarefaModel buscarTarefaPorId(int id) {
        return repository.findById(id).orElseThrow(() -> new ExcecaoTarefaNaoEncontrada(id));
    }

    public TarefaModel criarTarefa(TarefaDTO tarefaDTO) {
        return repository.save(TarefaModel.builder()
                .titulo(tarefaDTO.titulo())
                .descricao(tarefaDTO.descricao() == null ? "" : tarefaDTO.descricao())
                .status(TarefaStatus.PENDENTE)
                .build()
        );
    }

    public TarefaModel atualizarTarefa(int id, TarefaDTO tarefaDTO) {
        TarefaModel tarefa = buscarTarefaPorId(id);

        tarefa.setTitulo(tarefaDTO.titulo());
        tarefa.setDescricao(tarefaDTO.descricao() == null ? tarefa.getDescricao() : tarefaDTO.descricao());

        return repository.save(tarefa);
    }

    public void deletarTarefa(int id) {
        repository.deleteById(id);
    }

    public TarefaModel atualizarTituloTarefa(int id, TarefaDTOCompleta tarefaDTO) {
        if(tarefaDTO.titulo() == null) throw new ExcecaoTarefaCampoInvalido();
        TarefaModel tarefa = buscarTarefaPorId(id);

        tarefa.setTitulo(tarefaDTO.titulo());

        return repository.save(tarefa);
    }

    public TarefaModel atualizarDescricaoTarefa(int id, TarefaDTOCompleta tarefaDTO) {
        if(tarefaDTO.descricao() == null) throw new ExcecaoTarefaCampoInvalido("O campo descricao deve ser preenchido");
        TarefaModel tarefa = buscarTarefaPorId(id);

        tarefa.setDescricao(tarefaDTO.descricao());

        return repository.save(tarefa);
    }

    public TarefaModel atualizarStatusTarefa(int id, TarefaDTOCompleta tarefaDTO) {
        if(tarefaDTO.status() == null) throw new ExcecaoTarefaCampoInvalido("O campo status deve ser preenchido.");
        if(!Arrays.stream(TarefaStatus.values()).anyMatch(status -> status.name().equals(tarefaDTO.status()))) {
            throw new ExcecaoTarefaCampoInvalido("O campo status do corpo não corresponde ao valores definidos. Campos definidos: PENDENTE e CONCLUIDA");
        }
        TarefaModel tarefa = buscarTarefaPorId(id);

        tarefa.setStatus(TarefaStatus.valueOf(tarefaDTO.status()));

        return repository.save(tarefa);
    }
}
