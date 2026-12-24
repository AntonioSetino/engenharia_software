package br.com.estudos.engenharia.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.estudos.engenharia.dto.LoginRequestDTO;
import br.com.estudos.engenharia.dto.TokenResponseDTO;
import br.com.estudos.engenharia.service.infra.AuthenticationService;
import br.com.estudos.engenharia.service.infra.TokenService;

@RestController
@RequestMapping("/autenticacao")
public class AutenticacaoController {

	public AutenticacaoController(AuthenticationService autenticacaoService, TokenService tokenService) {
		this.autenticacaoService = autenticacaoService;
		this.tokenService = tokenService;
	}
	
	private final AuthenticationService autenticacaoService;
	private final TokenService tokenService;
	
	@GetMapping("/ping")
	public String testar() {
		return "PING!!";
	}
	
	@GetMapping("/ping2")
	public String testar2() {
		return "PING COM OUTRO ROLE!!";
	}
	
	@PostMapping(value = "/autenticar")
	public ResponseEntity<TokenResponseDTO> autenticar(@RequestBody LoginRequestDTO loginRequestDTO) {
		try {
			final Authentication authentication = autenticacaoService.autenticar(loginRequestDTO);
			return new ResponseEntity<TokenResponseDTO>(tokenService.gerarToken(authentication.getName(), authentication.getAuthorities()), HttpStatus.OK);
		} catch (ResponseStatusException e) {
			throw e;
		}
	}
}
