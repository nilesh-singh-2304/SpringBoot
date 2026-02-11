package com.javaProj.javaProj;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component     //is annnotation ko daalne se he yeh class ek bean bn jaati h 
//jha jha component tag milta hh vha spring uska bean bna leta h and apn paas rkh leta h
@ConditionalOnProperty(name = "payment.provider", havingValue = "razorpay")
public class RazorPayPaymentService implements PaymentServices {

    public String pay(){
        String payment = "Razorpay Payment";
        System.out.println("Payment from : " + payment);
        return payment;
    }
}
