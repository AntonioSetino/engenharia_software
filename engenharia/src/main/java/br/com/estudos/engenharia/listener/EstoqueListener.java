package br.com.estudos.engenharia.listener;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import br.com.estudos.engenharia.event.PedidoCriadoEvent;
import br.com.estudos.engenharia.service.EstoqueService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class EstoqueListener {

	private final EstoqueService estoqueService;
	
	// o metodo executa somente se a transacao atual for comitada com sucesso
	@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
	public void baixar(PedidoCriadoEvent event) {
		event.getPedidoDTO().listaItens().forEach(i -> estoqueService.baixar(i.produto().id(), i.quantidade()));
	}
	
}
