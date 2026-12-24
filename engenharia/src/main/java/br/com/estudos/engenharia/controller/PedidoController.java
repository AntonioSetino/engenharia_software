package br.com.estudos.engenharia.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.estudos.engenharia.dto.PedidoDTO;
import br.com.estudos.engenharia.service.PedidoService;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@SuppressWarnings("unchecked")
@RequiredArgsConstructor
@RestController
@RequestMapping("/pedido")
public class PedidoController {

	private final PedidoService service;
	
	@PostMapping
	public ResponseEntity<PedidoDTO> salvar(@RequestBody PedidoDTO pedidoDTO) {
		try {
			return new ResponseEntity(service.salvar(pedidoDTO), HttpStatus.CREATED);
		} catch (ResponseStatusException e) {
			throw e;
		}
	}
	
	@GetMapping(path = "/{id}")
	public ResponseEntity<PedidoDTO> obter(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity(service.obter(id), HttpStatus.OK);
		} catch (NoResultException e) {
			return new ResponseEntity(HttpStatus.NO_CONTENT);
		}
	}
	
}
