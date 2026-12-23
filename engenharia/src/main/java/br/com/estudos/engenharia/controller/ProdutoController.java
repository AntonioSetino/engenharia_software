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

import br.com.estudos.engenharia.dto.ProdutoDTO;
import br.com.estudos.engenharia.service.ProdutoService;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@SuppressWarnings("unchecked")
@RequiredArgsConstructor
@RestController
@RequestMapping("/produto")
public class ProdutoController {

	private final ProdutoService service;
	
	@PostMapping
	public ResponseEntity<ProdutoDTO> salvar(@RequestBody ProdutoDTO Produto) {
		try {
			return new ResponseEntity(service.salvar(Produto), HttpStatus.CREATED);
		} catch (ResponseStatusException e) {
			throw e;
		}
	}
	
	@GetMapping(path = "/{id}")
	public ResponseEntity<ProdutoDTO> obter(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity(service.obter(id), HttpStatus.OK);
		} catch (NoResultException e) {
			return new ResponseEntity<ProdutoDTO>(HttpStatus.NO_CONTENT);
		}
	}
	
	@GetMapping
	public ResponseEntity<List<ProdutoDTO>> listar() {
		return new ResponseEntity(service.listar(), HttpStatus.OK);
	}
	
}
