package br.com.estudos.engenharia.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.estudos.engenharia.dto.ClienteDTO;
import br.com.estudos.engenharia.model.Cliente;
import br.com.estudos.engenharia.repository.ClienteRepository;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ClienteService {

	private final ClienteRepository repository;
	
	public Cliente salvar(Cliente cliente) {
		return repository.save(cliente);
	}
	
	public ClienteDTO obter(Long id) {
		Cliente cliente = repository.findById(id).orElseThrow(() -> new NoResultException());
		return new ClienteDTO(cliente.getId(), cliente.getNome(), cliente.getCpf());
	}
	
	public List<ClienteDTO> listar(){
		return repository.findAll().stream().map(c -> new ClienteDTO(c.getId(), c.getNome(), c.getCpf())).toList();
	}
}
