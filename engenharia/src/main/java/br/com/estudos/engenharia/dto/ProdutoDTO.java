package br.com.estudos.engenharia.dto;

import java.math.BigDecimal;

public record ProdutoDTO(Long id, String nome, Integer qtdEstoque, BigDecimal valor) {

}
