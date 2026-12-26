package br.com.apilistatarefas.DTO;

//import java.util.Optional;

import jakarta.validation.constraints.NotBlank;

public record TarefaDTO(@NotBlank String titulo, String descricao) {
}
