package br.com.estudos.engenharia.dto;

import java.math.BigDecimal;

public record ItemPedidoDTO(Long id, ProdutoDTO produto, Integer quantidade, BigDecimal total) {

}
