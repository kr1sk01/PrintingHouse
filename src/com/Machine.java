package com;

import java.util.Scanner;
public class Machine {

    public Machine(String name, int color, int capacity, int listsPerMinute) {
        this.name = name;
        this.color = color;
        this.capacity = capacity;
        this.listsPerMinute = listsPerMinute;
        this.currentPaperAmount = 0;
    }

    private String name;
    private int color;
    private Paper paper;

    private int currentPaperAmount;
    private int capacity;
    private int listsPerMinute;

    public void SetCurrentPaperAmount(int amount)
    {
        this.currentPaperAmount = amount;
    }



    public void StartPrinting(Edition edition){
        String editionName = edition.getName();
        int amount = edition.getAmount();
        int type = edition.getType();
        int size = edition.getSize();
        int colored = edition.isColored();

        this.paper = new Paper(size, type);

        Scanner scan = new Scanner(System.in);

        if(colored != this.color)
        {
            System.out.println("Preparing machine for this colortype printing! ");
            this.color = colored;
        }
        if(amount > this.getPaperCapacity())
        {
            LoadMachine(new Paper(size, type), this.getPaperCapacity());
            System.out.println("Start printing of " + edition.getName());
            System.out.println("That will take " + amount/this.listsPerMinute + " minutes.");
            System.out.println("Edition: " + edition.getName() + " has been successfully printed!");
            this.paper = null;
            this.currentPaperAmount = 0;
            amount-=this.getPaperCapacity();
        }else
        {
            LoadMachine(new Paper(size, type), amount);
            System.out.println("Start printing of " + edition.getName());
            System.out.println("That will take " + amount/this.listsPerMinute + " minutes.");
            System.out.println("Edition: " + edition.getName() + " has been successfully printed!");
            this.paper = null;
            this.currentPaperAmount = 0;
            amount-=amount;
        }

    }
    public void LoadMachine(Paper p, int amount)
    {
        this.paper = p;
        this.currentPaperAmount = amount;

    }
    public String getName() {
        return name;
    }

    public int getPaperCapacity() {
        return capacity;
    }

    public int getListsPerMinute() {
        return listsPerMinute;
    }

    public int getCurrentPaperAmount(){return currentPaperAmount;}
    public int getColor()
    {
        // 0 is blackNwhite, 1 is colored
        return color;
    }
    public Paper getPaper()
    {
        return paper;
    }

    public void CheckIfIsEmpty() throws EmpyMachineException
    {
        if(this.currentPaperAmount <= 0) {
            throw new EmpyMachineException("Machine " + this.name + " run out of paper! Machine capacity is " + this.capacity);
        }
    }
    public void status()
    {
        System.out.println("Machine name: " + this.name);
        System.out.println("Colored: " + (getColor() > 0? "yes" : "no"));
        System.out.println("Current paper: " + (this.paper == null ? "" : this.paper.toString()));
        System.out.println("Capacity: " + this.capacity);
        System.out.println("Speed: " + this.listsPerMinute);
        System.out.println("Paper: " + (this.paper == null ? "None" : this.paper.toString()));
    }
}
