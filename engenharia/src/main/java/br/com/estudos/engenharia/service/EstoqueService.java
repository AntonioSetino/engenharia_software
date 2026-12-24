package br.com.estudos.engenharia.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.estudos.engenharia.audit.Auditavel;
import br.com.estudos.engenharia.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EstoqueService {

	private final ProdutoRepository produtoRepository;
	
	@Auditavel(classe = "EstoqueService")
	@Transactional
	public void baixar(Long idProduto, Integer qtdBaixar) {
		produtoRepository.baixarEstoque(idProduto, qtdBaixar);
	}
	
}
