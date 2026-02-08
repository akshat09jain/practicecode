package com.example.practiceCode;

import com.example.practiceCode.apr.ImmutableDemo;
import com.example.practiceCode.apr.Immutabledemo2;
import com.example.practiceCode.apr.StudentApp.Guice.AppModule;
import com.example.practiceCode.apr.StudentApp.Guice.Car;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;

@SpringBootApplication
public class PracticeCodeApplication {

	public static void main(String[] args) {
		System.out.println("hi");
		ImmutableDemo demo =new ImmutableDemo();
		System.out.println(demo.getAge());

		Immutabledemo2 immutabledemo2= new Immutabledemo2();
		immutabledemo2.setAge(2);
		immutabledemo2.setAge(21);

		System.out.println(immutabledemo2.getAge());

		HashMap<Integer,Integer> map = new HashMap<>();

		Injector injector = Guice.createInjector(new AppModule());
		Car instance = injector.getInstance(Car.class);
		instance.drive();

		SpringApplication.run(PracticeCodeApplication.class, args);

	}

}
