package br.com.estudos.engenharia.config;

import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(EncryptionProperties.class)
public class EncryptionConfig {

	private static final int KEY_LENGTH = 256; // bits

    private final EncryptionProperties properties;

    public EncryptionConfig(EncryptionProperties properties) {
        this.properties = properties;
    }

    @Bean
    public SecretKey encryptionSecretKey() {
        try {
            byte[] salt = Base64.getDecoder().decode(properties.salt());

            // PBKDF2 — deriva uma chave AES-256 a partir da passphrase + salt
            // Mesmo que alguém veja a passphrase, precisa do salt e das iterações
            var keySpec = new PBEKeySpec(
                    properties.passphrase().toCharArray(),
                    salt,
                    properties.iterations(),
                    KEY_LENGTH
            );

            var keyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            var derivedKey  = keyFactory.generateSecret(keySpec);

            // Converte para chave AES
            return new SecretKeySpec(derivedKey.getEncoded(), "AES");

        } catch (Exception e) {
            throw new IllegalStateException(
                "Falha ao derivar chave de criptografia. " +
                "Verifique as propriedades app.encryption.*", e
            );
        }
    }
	
}
