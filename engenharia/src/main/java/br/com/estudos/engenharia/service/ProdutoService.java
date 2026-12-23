package br.com.estudos.engenharia.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.estudos.engenharia.audit.Auditavel;
import br.com.estudos.engenharia.dto.ProdutoDTO;
import br.com.estudos.engenharia.mapper.ProdutoMapper;
import br.com.estudos.engenharia.repository.ProdutoRepository;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProdutoService {

	private final ProdutoRepository repository;
	private final ProdutoMapper mapper;
	
	@Auditavel(classe = "ProdutoService")
	public ProdutoDTO salvar(ProdutoDTO produtoDTO) {
		return mapper.toDTO(repository.save(mapper.toPOJO(produtoDTO)));
	}
	
	@Auditavel(classe = "ProdutoService")
	public ProdutoDTO obter(Long id) {
		return mapper.toDTO(repository.findById(id).orElseThrow(() -> new NoResultException()));
	}
	
	@Auditavel(classe = "ProdutoService")
	public List<ProdutoDTO> listar(){
		return mapper.toListDTO(repository.findAll());
	}
	
}
