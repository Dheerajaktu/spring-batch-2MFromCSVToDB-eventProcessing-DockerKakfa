package com.development.springbatch;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class SpringbatchApplication {

	public static void main(String[] args) {
        log.info("=====>>>>>Starting SpringbatchApplication......");
        SpringApplication.run(SpringbatchApplication.class, args);
	}

}
