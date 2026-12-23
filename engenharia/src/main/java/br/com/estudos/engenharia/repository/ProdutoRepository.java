package br.com.estudos.engenharia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.estudos.engenharia.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
