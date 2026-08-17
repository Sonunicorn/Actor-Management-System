package com.dcl.ams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.dcl.ams.controller.ActorController;
import com.dcl.ams.model.Actor;

@SpringBootApplication
public class ActorManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ActorManagementSystemApplication.class, args);
		
	}

}
