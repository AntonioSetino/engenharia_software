package br.com.estudos.engenharia.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import br.com.estudos.engenharia.dto.ClienteDTO;
import br.com.estudos.engenharia.model.Cliente;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

	ClienteDTO toDTO(Cliente cliente);
	Cliente toPOJO(ClienteDTO clienteDTO);
	List<ClienteDTO> toListDTO(List<Cliente> clientes);
	
}
