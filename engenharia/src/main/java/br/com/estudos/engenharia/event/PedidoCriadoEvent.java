package br.com.estudos.engenharia.event;

import org.springframework.context.ApplicationEvent;

import br.com.estudos.engenharia.dto.PedidoDTO;

public class PedidoCriadoEvent extends ApplicationEvent {

	private static final long serialVersionUID = 1L;
	private final PedidoDTO pedidoDTO;

	public PedidoCriadoEvent(Object source, PedidoDTO pedidoDTO) {
		super(source);
		this.pedidoDTO = pedidoDTO;
	}

	public PedidoDTO getPedidoDTO() {
		return pedidoDTO;
	}

}
