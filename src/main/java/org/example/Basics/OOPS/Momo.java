package org.example.Basics.OOPS;

public class Momo implements PaymentMethod {
    String momoId;

    public Momo(String id) {
        this.momoId = id;
    }

    @Override
    public void pay() {
        System.out.println("Making payment via Momo " + momoId);
    }
}
