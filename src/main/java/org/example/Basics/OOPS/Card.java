package org.example.Basics.OOPS;

public abstract class Card {
    private String cardNo;
    private String userName;

    public Card(String cardNo, String name) {
        this.cardNo = cardNo;
        this.userName = name;
    }

    public String getCardNo() {
        return cardNo;
    }

    public String getUsername() {
        return userName;
    }

    public abstract void pay();
}
