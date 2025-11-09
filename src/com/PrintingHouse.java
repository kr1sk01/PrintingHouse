package com;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingHouse {
    public PrintingHouse(String name) {
        this.name = name;
    }
    private String name;

    double editionAmountForDiscount = 0;
    double editionDiscountPercentage = 0;
    double employeeSalary;
    double employeeBonusPercentage = 0;
    //Printing House vars
    double INCOME = 0;
    double EXPENSES = 0;
    ArrayList<Employees> employees = new ArrayList<>();
    ArrayList<Machine> machines = new ArrayList<>();
    ArrayList<Edition> editions = new ArrayList<>();

    double incomeForBonus;


    public void Menu() {

        int choice;
        System.out.println("Hello! What do you want to do ?");
        System.out.println("1. Add Machine");
        System.out.println("2. Hire Employee");
        System.out.println("3. Print Edition");
        System.out.println("4. Show All Printed Editions");
        System.out.println("5. Calculate Income and Expenses");
        System.out.println("6. Change Base Salary");
        System.out.println("7. Set Salary Bonus Percentage");
        System.out.println("8. Set Printing House Bonus Price Line");
        System.out.println("9. Write status to file");
        System.out.println("10. Set edition amount and percentage for discount");
        Scanner s = new Scanner(System.in);
        choice = s.nextInt();
        switch(choice)
        {
            case 1:
                AddMachine();
                Menu();
            case 2:
                HireEmployee();
                Menu();
            case 3:
                PrintEdition();
                Menu();
            case 4:
                ShowAllPrintedEditions();
                Menu();
            case 5:
                CalculateIncomeAndExpenses();
                System.out.println("Expenses: " + this.EXPENSES);
                System.out.println("Income: " + this.INCOME);
                Menu();
            case 6:
                System.out.println("What would be amount for base salary ?");
                employeeSalary = s.nextDouble();
                Employees.setBaseSalary(employeeSalary);
                Menu();
            case 7:
                System.out.println("What would be bonus percentage ?");
                employeeBonusPercentage = s.nextDouble();
                Employees.setBonusPercentage(employeeBonusPercentage);
                Menu();
            case 8:
                System.out.println("How much would be the bonus line ?");
                incomeForBonus = s.nextDouble();
                Menu();
            case 9:
                WriteToFile();
                Menu();
            case 10:
                SetEditionAmountAndPercentageForDiscount();
                Menu();
            default:
                Menu();

        }

    }
    public void AddMachine()
    {

        String machineName;
        int machineColor;
        int machineCapacity;
        int machineListsPerMinute;

        Scanner s = new Scanner(System.in);

        System.out.println("What would be the name of the machine ?");
        machineName = s.next();

        System.out.println("What would be the color of the machine (  1 - colored, 0 - black N white)?");
        machineColor = s.nextInt();

        System.out.println("What would be the capacity of the machine ?");
        machineCapacity = s.nextInt();

        System.out.println("What would be the speed of the machine (list per hour)?");
        machineListsPerMinute = s.nextInt();

        machines.add(new Machine(machineName, machineColor, machineCapacity, machineListsPerMinute));

    }
    public void HireEmployee()
    {
        String empName;
        int empType;

        Scanner s = new Scanner(System.in);

        System.out.println("What would be the name of the employee ?");
        empName = s.next();
        System.out.println("What will be the position of the employee ? ( 1 - manager, 0 - operator )");
        empType = s.nextInt();
        employees.add(new Employees(empName,empType));

    }
    public void ShowAllPrintedEditions()
    {
        for (Edition e: this.editions) {
            System.out.println(e.toString());
        }
    }
    public void CalculateIncomeAndExpenses()
    {
        this.INCOME = 0;
        this.EXPENSES = 0;
        //Get both from machines

        for (Edition e: this.editions) {
            double incomeToAdd = e.GetEditionIncome();
            if(e.getAmount() >= this.editionAmountForDiscount && this.editionAmountForDiscount !=0)
                incomeToAdd -= ((incomeToAdd * this.editionDiscountPercentage) / 100);
            this.INCOME += incomeToAdd;
        }
        if(this.INCOME < this.incomeForBonus)
        {
            this.employeeBonusPercentage = 0;
            Employees.setBonusPercentage(this.employeeBonusPercentage);
        }
        //Get both from employees
        for(Employees employee : this.employees)
        {
            this.EXPENSES += employee.getTotalSalary();
        }
        for (Edition e: this.editions) {
            double expenseToAdd = e.GetEditionExpense();
            this.EXPENSES += expenseToAdd;
        }
    }
    public void WriteToFile()
    {
        this.CalculateIncomeAndExpenses();
        String fileName = this.name+".txt";

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("Expenses: " + EXPENSES + "\n");
            writer.write("Income: " + INCOME + "\n");

            for (Edition e: editions) {
                writer.write(e.toString() + "\n");
            }
            writer.close();
        }catch (Exception e)
        {
            System.out.println("Cannot write to file!");
        }

    }
    public void SetEditionAmountAndPercentageForDiscount()
    {
        Scanner s = new Scanner(System.in);
        System.out.println("How much would be the amount ?");
        this.editionAmountForDiscount = s.nextInt();
        System.out.println("How much would be the discount (%) ?");
        this.editionDiscountPercentage = s.nextInt();
    }
    public void PrintEdition()
    {
        //Edition vars
        String editionName;
        int editionAmount;
        int editionType;
        int editionSize;
        int editionColor;

        Scanner s = new Scanner(System.in);

        if(employees.isEmpty())
        {
            System.out.println("You don't have any workers yet, please hire!");
            Menu();
        }
        if(!machines.isEmpty())
        {
            System.out.println("What would be the name of the edition ?");
            editionName = s.next();
            System.out.println("What would be the amount ?");
            editionAmount = s.nextInt();
            System.out.println("What would be paper size ? ( 1 - A1, 2 - A2, 3 - A3, 4 - A4, 5 - A5)");
            editionSize = s.nextInt();
            System.out.println("What would be the paper type ? ( 1 - normal, 2 - glassy, 3 - newspaper)");
            editionType = s.nextInt();
            System.out.println("Should it be colored or not ? ( 1 - yes, 0 - no )");
            editionColor = s.nextInt();
            System.out.println("Which machine do you want to use ? Index from 1 to N (if machine exists )");
            int counter = 1;
            for (Machine machine: machines) {
                System.out.println("id: " + counter);
                machine.status();
                counter++;
            }
            int machineToUse = s.nextInt();
            System.out.println(machines.get(machineToUse-1).toString());
            System.out.println(machineToUse);
            try
            {
                editions.add(new Edition(editionName,editionAmount,editionSize,editionType,editionColor));
                machines.get(machineToUse-1).StartPrinting(editions.get(editions.size()-1));

            }catch(Exception e)
            {
                System.out.println("Invalid machine id, please try again!");
                PrintEdition();
            }
        }else
        {
            System.out.println("You should first create a machine from the menu !");
        }
    }

}
