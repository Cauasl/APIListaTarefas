package br.com.apilistatarefas.database.repository;

import br.com.apilistatarefas.database.model.TarefaModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IRepositorioTarefas extends JpaRepository<TarefaModel, Integer> {
}
