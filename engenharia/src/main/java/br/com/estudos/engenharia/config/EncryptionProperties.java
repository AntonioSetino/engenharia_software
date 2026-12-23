package br.com.estudos.engenharia.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "encryption")
public record EncryptionProperties(String passphrase, String salt, int iterations) {

}
