package br.com.estudos.engenharia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.estudos.engenharia.dto.ClienteDTO;
import br.com.estudos.engenharia.model.Cliente;
import br.com.estudos.engenharia.service.ClienteService;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/cliente")
public class ClienteController {

	private final ClienteService service;
	
	@PostMapping
	public ResponseEntity<Cliente> salvar(@RequestBody Cliente cliente) {
		try {
			return new ResponseEntity(service.salvar(cliente), HttpStatus.CREATED);
		} catch (ResponseStatusException e) {
			throw e;
		}
	}
	
	@GetMapping(path = "/{id}")
	public ResponseEntity<ClienteDTO> obter(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity(service.obter(id), HttpStatus.OK);
		} catch (NoResultException e) {
			return new ResponseEntity<ClienteDTO>(HttpStatus.NO_CONTENT);
		}
	}
	
	@GetMapping
	public ResponseEntity<List<ClienteDTO>> listar() {
		return new ResponseEntity(service.listar(), HttpStatus.OK);
	}
	
}
