package com.tcs.Introduction;

import com.tcs.CakeBaker.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.tcs")
public class IntroductionApplication implements CommandLineRunner {

	private final CakeBaker cakeBaker;

	public IntroductionApplication(CakeBaker cakeBaker){
		this.cakeBaker = cakeBaker;
	}

	public static void main(String[] args) {

		SpringApplication.run(IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		this.cakeBaker.bakeCake();
	}
}
