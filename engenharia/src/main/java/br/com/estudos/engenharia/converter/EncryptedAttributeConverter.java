package br.com.estudos.engenharia.converter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.estudos.engenharia.service.infra.EncryptionService;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
@Component
public class EncryptedAttributeConverter implements AttributeConverter<String, String> {

	private static EncryptionService encryptionService;
	
	@Autowired
	public void inject(EncryptionService service) {
		EncryptedAttributeConverter.encryptionService = service;
	}
	
	@Override
	public String convertToDatabaseColumn(String attribute) {
		return encryptionService.encrypt(attribute);
	}

	@Override
	public String convertToEntityAttribute(String dbData) {
		return encryptionService.decrypt(dbData);
	}

}
