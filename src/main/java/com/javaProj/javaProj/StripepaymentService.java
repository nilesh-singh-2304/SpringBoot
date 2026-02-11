package com.javaProj.javaProj;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component 
@ConditionalOnProperty(name = "payment.provider", havingValue = "stripe")
public class StripepaymentService implements PaymentServices {

    public String pay(){
        String payment = "Stripe Payment";
        System.out.println("Payment from : " + payment);
        return payment;
    }
}
