package br.com.estudos.engenharia.audit;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "auditoria", schema = "public")
public class Auditoria {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name = "data")
	private LocalDateTime data;
	
	@Column(name = "classe", nullable = false, length = 50)
	private String classe;
	
	@Column(name = "metodo", nullable = false, length = 50)
	private String metodo;
	
	@Column(name = "args", nullable = false, length = 100)
	private String args;
	
}
