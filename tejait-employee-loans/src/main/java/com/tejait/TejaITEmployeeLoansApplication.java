package com.tejait;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
//@SpringBootApplication(scanBasePackages = {"com.tejait.jwtsecurity"})
@EnableFeignClients
//@Configuration
//@EnableAutoConfiguration
//@ComponentScan("com.tejait.*")// scan the component classes
public class TejaITEmployeeLoansApplication {

	public static final Logger logger=LogManager.getLogger(TejaITEmployeeLoansApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(TejaITEmployeeLoansApplication.class, args);
		logger.debug("Debug level");
		logger.info("Info level");
		logger.warn("Warn level");
		logger.error("Error level");
		logger.fatal("Fatal level");
	}
}
