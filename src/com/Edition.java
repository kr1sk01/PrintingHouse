package com;
import java.util.Scanner;
public class Edition extends Paper {
    public Edition(String name, int amount, int size, int paperType, int colored) {
        super(size, paperType);
        this.name = name;
        this.colored = colored;
        this.amount = amount;

    }
    private String name;
    private int colored;
    private int amount;
    public int getAmount(){ return amount; }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int isColored() {
        return colored;
    }

    public void setColored(int colored) {
        this.colored = colored;
    }

    public double GetEditionIncome()
    {
        if(this.colored > 0)
            return super.getSellPrice()*1.2*this.amount;
        else
            return super.getSellPrice()*this.amount;

    }
    public double GetEditionExpense()
    {
            return super.getBuyPrice()*amount;
    }
    @Override
    public String toString() {
        return "Edition{" +
                "name='" + name + '\'' +
                ", colored=" + colored +
                ", amount= " + this.getAmount() +
                ", size= A" + super.getSize() +
                ", paperType= " + super.getType() +
                '}';
    }
}
