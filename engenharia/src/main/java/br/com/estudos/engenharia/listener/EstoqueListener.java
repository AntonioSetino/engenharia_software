package br.com.estudos.engenharia.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import br.com.estudos.engenharia.event.PedidoCriadoEvent;
import br.com.estudos.engenharia.service.EstoqueService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class EstoqueListener {

	private final EstoqueService estoqueService;
	
	@EventListener
	public void baixar(PedidoCriadoEvent event) {
		event.getPedidoDTO().listaItens().forEach(i -> estoqueService.baixar(i.produto().id(), i.quantidade()));
	}
	
}
