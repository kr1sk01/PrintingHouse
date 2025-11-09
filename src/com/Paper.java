package com;
import java.util.Scanner;
public class Paper {
    //Paper size (A) 1,2,3,4,5,6... papertype
    //1. normal
    //2. glassy
    //3. newspaper
    public Paper(int size, int paperType) {

        this.size = size;
        this.paperType = paperType;
        this.buyPrice = (double)(3*paperType)/size;
        this.sellPrice = (double)((3*paperType)/size)*2;
    }


    private double sellPrice;
    private double buyPrice;

    private int size;
    private int paperType;

    public String GetPaperType()
    {
        switch(this.paperType)
        {
            case 1:
                return "Normal";
            case 2:
                return "Glossy";
            case 3:
                return "Newspaper";
            default:
                return "Error!";

        }
    }
    public String GetPaperSize()
    {
        switch(this.size)
        {
            case 1:
                return "A1";
            case 2:
                return "A2";
            case 3:
                return "A3";
            case 4:
                return "A4";
            case 5:
                return "A5";
            default:
                return "Error!";
        }
    }

    public int getSize() {
        return size;
    }

    public int getType() {
        return paperType;
    }

    @Override
    public String toString() {
        return "Paper{" +
                "sellPrice= " + sellPrice +
                ", buyPrice= " + buyPrice +
                ", size= A" + size +
                ", paperType= " + paperType +
                '}';
    }

    public double getBuyPrice()  { return buyPrice;  }
    public double getSellPrice() { return sellPrice; }
}
