package br.com.estudos.engenharia.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import br.com.estudos.engenharia.dto.ProdutoDTO;
import br.com.estudos.engenharia.model.Produto;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

	ProdutoDTO toDTO(Produto produto);
	Produto toPOJO(ProdutoDTO produtoDTO);
	List<ProdutoDTO> toListDTO(List<Produto> produtos);
	
}
