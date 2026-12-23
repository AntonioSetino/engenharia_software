package br.com.estudos.engenharia.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.security.jwt")
public record JwtProperties(String secret, String issuer, long expirationMinutes) {

	@Override
	public final String toString() {
		return String.format("[ secret = %s, issuer = %s, expirationMinutes = %s ]",
				secret.toString(), issuer.toString(), String.valueOf(expirationMinutes));
	}
	
}
