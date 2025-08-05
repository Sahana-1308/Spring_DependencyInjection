package com.dcl.spring.DI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
	@Autowired
	private Engine engine;

	//Setter Injection
	//Car object is created using non-parameterized Constructor and
	//Engine Object is injected using the Setter method
	//@Autowired
//	public void setEngine(Engine engine) {
//		this.engine = engine;
//	}
	 
	//Constructor Injection
	//Car object is created using parameterized Constructor and
	//Engine Object is injected using the Constructor itself
	//@Autowired-->Optional for constructor
//	public Car(Engine engine) {
//		super();
//		this.engine = engine;
//	}
	public Engine getEngine() {
		return engine;
	}
}
