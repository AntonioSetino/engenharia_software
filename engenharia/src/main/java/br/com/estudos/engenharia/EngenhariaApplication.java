package br.com.estudos.engenharia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableAsync;

import br.com.estudos.engenharia.config.JwtProperties;

@EnableAsync
@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class EngenhariaApplication extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(EngenhariaApplication.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(EngenhariaApplication.class, args);
	}

}
