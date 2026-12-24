package br.com.estudos.engenharia.dto;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoDTO(Long id, LocalDateTime data, ClienteDTO cliente, List<ItemPedidoDTO> listaItens) {

}
