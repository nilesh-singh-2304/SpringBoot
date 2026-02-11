package com.javaProj.javaProj;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaProjApplication implements CommandLineRunner {   //CLIrunner runs only when the whole context is made for the Sb application , so it is not necessary to run the main method of the Helloooo class here

	public static void main(String[] args) {
		SpringApplication.run(JavaProjApplication.class, args);
	}

	// private RazorPayPaymentService paymentService = new RazorPayPaymentService(); //yeh tightly coupled hh , if we wanna use other payment service , we need to create new class and manually configure everything again , so we need to use dependency injection here
	// private final RazorPayPaymentService psyService; // this works as we have mentioned this serivce as a component
	// //2 ways to use bean is to:
	// //make the parent class dependent of the service i.e. main class ka kaam he nhi chlega jb tk service nhi milegi
	// //constructor
	// //final keyword bs constructor Di me he use ho skta h
	// public JavaProjApplication(RazorPayPaymentService psyService) {  //yha Di se apn aap bean inject ho jyega 
	// 	this.psyService = psyService;  // this is constructor dependecny injection
	// }

	// // we can do field injection also , but we need to use @Autowired annotation to do that
	// @Autowired  
	// private RazorPayPaymentService paymentServicee;  // this is field dependecny injection
	// //Di will auto configure that which service we have to use and inject it into the application


	private final PaymentServices paymentService;

	public JavaProjApplication(PaymentServices paymentService) {  //abhi hmara SB dono beans k beech m confuse rhega ki stipe daaalu ya fr rzp , so we have to configure ki kb konsi service load hogi
		this.paymentService = paymentService;
		// now we are not limited to a particular service , not its a generic one 
		//we need to tell conditional configurations in the applications.properties file , or bhi kyi tareeke hote hh
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		String payment = paymentService.pay();
		System.out.println(payment);

		// String paymmment = psyService.pay();
		// System.out.println(paymmment);

		// String paymente = paymentServicee.pay();
		// System.out.println(paymente);

	}

}
