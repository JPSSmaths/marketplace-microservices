package com.marketplace.config_sever;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
@EnableConfigServer
public class ConfigSeverApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigSeverApplication.class, args);
	}

}
