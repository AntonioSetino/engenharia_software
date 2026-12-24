package br.com.estudos.engenharia.service.infra;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import br.com.estudos.engenharia.config.JwtProperties;
import br.com.estudos.engenharia.dto.TokenResponseDTO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TokenService {

	private final JwtEncoder jwtEncoder;
	private final JwtProperties jwtProperties;
	
	public TokenResponseDTO gerarToken(String username, Collection<? extends GrantedAuthority> authorities) {
		final Instant agora = Instant.now();
		String roles = authorities.stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(" "));
		JwtClaimsSet claims = JwtClaimsSet.builder()
				.issuer(jwtProperties.issuer())
				.expiresAt(agora.plus(jwtProperties.expirationMinutes(), ChronoUnit.MINUTES))
				.issuedAt(agora)
				.subject(username)
				.claim("roles", roles)
				.build();
		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		return new TokenResponseDTO(jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue(), "Bearer");
	}
}
