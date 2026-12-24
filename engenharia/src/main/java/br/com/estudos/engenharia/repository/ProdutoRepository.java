package br.com.estudos.engenharia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.estudos.engenharia.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

	@Modifying
	@Query(value = "UPDATE Produto p SET p.qtdEstoque = p.qtdEstoque - :qtdBaixar WHERE p.id = :id")
	void baixarEstoque(@Param("id") Long id, @Param("qtdBaixar") Integer qtdBaixar);
	
}
