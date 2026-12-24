package br.com.estudos.engenharia.service.infra;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

import org.springframework.stereotype.Service;

@Service
public class EncryptionService {

	private static final String ALGORITHM  = "AES/GCM/NoPadding";
    private static final int    IV_LENGTH  = 12;  // 96 bits — ideal para GCM
    private static final int    TAG_LENGTH = 128; // 128 bits — máxima segurança

    private final SecretKey secretKey;

    public EncryptionService(SecretKey encryptionSecretKey) {
        this.secretKey = encryptionSecretKey;
    }

    public String encrypt(String plainText) {
        if (plainText == null || plainText.isBlank()) {
            return plainText;
        }

        try {
            var iv     = generateIV();
            var cipher = buildCipher(Cipher.ENCRYPT_MODE, iv);

            byte[] encryptedData = cipher.doFinal(
                plainText.getBytes(StandardCharsets.UTF_8)
            );

            return encodeToBase64(iv, encryptedData);

        } catch (Exception e) {
            throw new RuntimeException("Falha ao criptografar dado", e);
        }
    }

    public String decrypt(String encryptedText) {
        if (encryptedText == null || encryptedText.isBlank()) {
            return encryptedText;
        }

        try {
            byte[] decoded = Base64.getDecoder().decode(encryptedText);

            var iv            = extractIV(decoded);
            var encryptedData = extractData(decoded);
            var cipher        = buildCipher(Cipher.DECRYPT_MODE, iv);

            return new String(cipher.doFinal(encryptedData), StandardCharsets.UTF_8);

        } catch (Exception e) {
            throw new RuntimeException("Falha ao descriptografar dado", e);
        }
    }

    // ── Métodos privados ──────────────────────────────────────────────────────

    private byte[] generateIV() {
        var iv = new byte[IV_LENGTH];
        new SecureRandom().nextBytes(iv);
        return iv;
    }

    private Cipher buildCipher(int mode, byte[] iv) throws Exception {
        var cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(mode, secretKey, new GCMParameterSpec(TAG_LENGTH, iv));
        return cipher;
    }

    private String encodeToBase64(byte[] iv, byte[] encryptedData) {
        // Formato armazenado: [IV - 12 bytes][dado cifrado + TAG]
        var result = new byte[IV_LENGTH + encryptedData.length];
        System.arraycopy(iv,            0, result, 0,         IV_LENGTH);
        System.arraycopy(encryptedData, 0, result, IV_LENGTH, encryptedData.length);
        return Base64.getEncoder().encodeToString(result);
    }

    private byte[] extractIV(byte[] decoded) {
        var iv = new byte[IV_LENGTH];
        System.arraycopy(decoded, 0, iv, 0, IV_LENGTH);
        return iv;
    }

    private byte[] extractData(byte[] decoded) {
        var data = new byte[decoded.length - IV_LENGTH];
        System.arraycopy(decoded, IV_LENGTH, data, 0, data.length);
        return data;
    }
	
}
