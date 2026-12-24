package br.com.estudos.engenharia.service;

import java.util.ArrayList;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import br.com.estudos.engenharia.audit.Auditavel;
import br.com.estudos.engenharia.dto.PedidoDTO;
import br.com.estudos.engenharia.event.PedidoCriadoEvent;
import br.com.estudos.engenharia.mapper.ItemPedidoMapper;
import br.com.estudos.engenharia.mapper.PedidoMapper;
import br.com.estudos.engenharia.model.ItemPedido;
import br.com.estudos.engenharia.model.Pedido;
import br.com.estudos.engenharia.repository.PedidoRepository;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PedidoService {

	private final ApplicationEventPublisher eventPublisher;
	private final PedidoRepository repository;
	private final PedidoMapper pedidoMapper;
	private final ItemPedidoMapper itemPedidoMapper;
	
	@Auditavel(classe = "PedidoService")
	public PedidoDTO salvar(PedidoDTO pedidoDTO) {
		PedidoDTO pedidoSalvo = pedidoMapper.toDTO(repository.save(buildPedido(pedidoDTO)));
		eventPublisher.publishEvent(new PedidoCriadoEvent(this, pedidoSalvo));
		return pedidoSalvo;
	}

	private Pedido buildPedido(PedidoDTO pedidoDTO) {
		Pedido pedido = pedidoMapper.toPOJO(pedidoDTO);
		pedido.setListaItens(new ArrayList<>());
		pedidoDTO.listaItens().forEach(i -> {
			ItemPedido itemPedido = itemPedidoMapper.toPOJO(i);
			itemPedido.setPedido(pedido);
			pedido.getListaItens().add(itemPedido);
		});
		return pedido;
	}
	
	@Auditavel(classe = "PedidoService")
	public PedidoDTO obter(Long id) {
		return pedidoMapper.toDTO(repository.findById(id).orElseThrow(() -> new NoResultException()));
	}
	
}
