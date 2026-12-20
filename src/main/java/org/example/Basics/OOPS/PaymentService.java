package org.example.Basics.OOPS;

import java.util.HashMap;

public class PaymentService {
    //Storing + Making payments
    HashMap<String, PaymentMethod> paymentMethods;

    PaymentService() {
        this.paymentMethods = new HashMap<>();
    }

    public void addPaymentMethod(String name, PaymentMethod pm) {
        paymentMethods.put(name, pm);
    }

    public void makePayment(String name) {
        PaymentMethod pm = paymentMethods.get(name);
        pm.pay(); //Run time Polymorphism
    }
}
