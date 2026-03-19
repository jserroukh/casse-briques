package org.openjfx.model;

public class Currency {
    private int amount;

    public Currency(int initialAmount) {
        this.amount = initialAmount;
    }

    public int getAmount() {
        return amount;
    }

    public void add(int amountToAdd) {
        this.amount += amountToAdd;
    }

    public boolean spend(int amountToSpend) {
        if (amountToSpend <= amount) {
            amount -= amountToSpend;
            return true;
        }
        return false; // Pas assez de monnaie
    }

    public void setAmount(int i) {
        this.amount = i;
    }
}