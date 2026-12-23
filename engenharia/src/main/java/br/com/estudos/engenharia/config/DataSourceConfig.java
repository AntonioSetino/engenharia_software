package br.com.estudos.engenharia.config;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource() throws NamingException {
    	try {
    		return (DataSource) new InitialContext().lookup("java:comp/env/jdbc/engenhariaSoftwareDS");
        } catch (NamingException ex) {
        	ex.printStackTrace();
            throw new IllegalStateException("Falha ao localizar DataSource no JNDI: ", ex);
        } catch (Exception e) {
        	e.printStackTrace();
        	throw e;
        }
    }
}