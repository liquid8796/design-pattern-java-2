package org.example.Basics.OOPS;

public class Client {
    public static void main(String[] args) {
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod("Flash2in1DebitCard", new DebitCard("1234", "Flash2in1"));
        ps.addPaymentMethod("Flash2in1CreditCard", new CreditCard("5678", "Flash2in1"));
        ps.addPaymentMethod("MomoWallet", new Momo("0123456789"));

        ps.makePayment("MomoWallet");
        ps.makePayment("Flash2in1CreditCard");
    }
}
