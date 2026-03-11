package com.rookies3.MySpringbootLab;


import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.rookies3.MySpringbootLab.MyPropRunner;

@SpringBootApplication
public class MySpringbootLabApplication {

	public static void main(String[] args) {


		SpringApplication app = new SpringApplication(MySpringbootLabApplication.class);
		app.setAdditionalProfiles("prod");

		ApplicationContext context =
				app.run(MySpringbootLabApplication.class, args);// 또는 "test"

		MyRunner myrunner = context.getBean(MyRunner.class);

		System.out.println("1-4)MyRunner 클래스 작성하기");
		System.out.println("username : " + myrunner.getusername());
		System.out.println("port : " + myrunner.getport());

	}
}