package br.com.estudos.engenharia.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.estudos.engenharia.audit.Auditavel;
import br.com.estudos.engenharia.dto.ClienteDTO;
import br.com.estudos.engenharia.mapper.ClienteMapper;
import br.com.estudos.engenharia.repository.ClienteRepository;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ClienteService {

	private final ClienteRepository repository;
	private final ClienteMapper mapper;
	
	@Auditavel(classe = "ClienteService")
	public ClienteDTO salvar(ClienteDTO clienteDTO) {
		return mapper.toDTO(repository.save(mapper.toPOJO(clienteDTO)));
	}
	
	@Auditavel(classe = "ClienteService")
	public ClienteDTO obter(Long id) {
		return mapper.toDTO(repository.findById(id).orElseThrow(() -> new NoResultException()));
	}
	
	@Auditavel(classe = "ClienteService")
	public List<ClienteDTO> listar(){
		return mapper.toListDTO(repository.findAll());
	}
}
