package br.com.estudos.engenharia.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import br.com.estudos.engenharia.event.PedidoCriadoEvent;

@Component
public class NotificacaoPedidoListener {

	@Async //sem bloquear o fluxo de execucao do momento
	@EventListener // executa o metodo abaixo, mesmo que a transacao atual falhe
	public void notificar(PedidoCriadoEvent event) {
		System.out.println(String.format("### Pedido de id [ %s ] criado ao cliente de id [ %s ] ###", 
				event.getPedidoDTO().id(), event.getPedidoDTO().cliente().id()));
	}
	
}
