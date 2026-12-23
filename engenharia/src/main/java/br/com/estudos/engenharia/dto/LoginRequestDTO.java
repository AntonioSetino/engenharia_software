package br.com.estudos.engenharia.dto;

public record LoginRequestDTO(String username, String password) {

	@Override
	public final String toString() {
		return String.format("[ username = %s, password = %s ]", username, password);
	}
	
}
