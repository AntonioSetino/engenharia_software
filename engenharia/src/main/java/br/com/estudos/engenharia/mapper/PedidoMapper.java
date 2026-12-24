package br.com.estudos.engenharia.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import br.com.estudos.engenharia.dto.PedidoDTO;
import br.com.estudos.engenharia.model.Pedido;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

	PedidoDTO toDTO(Pedido pedido);
	Pedido toPOJO(PedidoDTO pedidoDTO);
	List<PedidoDTO> toListDTO(List<Pedido> pedidos);
	
}
