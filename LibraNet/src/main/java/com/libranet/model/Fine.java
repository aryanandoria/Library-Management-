package com.libranet.model;

public class Fine {
    private int amount;

    public Fine(int amount) {
        this.amount = amount;
    }

    public int getAmount() { return amount; }

    @Override
    public String toString() {
        return "Fine: Rs " + amount;
    }
}