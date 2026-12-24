package br.com.estudos.engenharia.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import br.com.estudos.engenharia.dto.ItemPedidoDTO;
import br.com.estudos.engenharia.model.ItemPedido;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {

	ItemPedidoDTO toDTO(ItemPedido itemPedido);
	ItemPedido toPOJO(ItemPedidoDTO itemPedidoDTO);
	List<ItemPedidoDTO> toListDTO(List<ItemPedido> itensPedido);
	
}
