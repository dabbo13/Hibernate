package com.acc.datos.hibernate_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;
import util.VerificadorConexion;

@SpringBootApplication
public class HibernateProjectApplication {

	public static void main(String[] args) throws Exception {
        VerificadorConexion veriCon = new VerificadorConexion();
        veriCon.run(args);
		SpringApplication.run(HibernateProjectApplication.class, args);
	}

}
