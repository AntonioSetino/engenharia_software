package br.com.estudos.engenharia.audit;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class AuditoriaService {

	private final AuditoriaRepository repository;
	
	public void salvar(String classe, String metodo, String args) {
		Auditoria auditoria = new Auditoria();
		auditoria.setData(LocalDateTime.now());
		auditoria.setClasse(classe);
		auditoria.setMetodo(metodo);
		auditoria.setArgs(args);
		repository.save(auditoria);
	}
	
}
