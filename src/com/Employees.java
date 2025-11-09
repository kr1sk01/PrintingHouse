package com;
import java.util.Scanner;
public class Employees
{
    // Type
    // 0 for operator
    // 1 for manager
    public Employees(String name, int type) {
        this.type = type;
    }

    public static void setBaseSalary(double baseSalary) {
        Employees.baseSalary = baseSalary;
    }

    public static void setBonusPercentage(double bonusPercentage) {
        Employees.bonusPercentage = bonusPercentage;
    }
    private String name;

    private static double baseSalary = 0;


    private int type;
    private static double bonusPercentage = 0;

    public String getName() {
        return name;
    }

    public double getTotalSalary() {
        if(type > 0)
            return baseSalary + ((baseSalary * bonusPercentage) / 100);
        else
            return baseSalary;
    }

    @Override
    public String toString() {
        return "Employees{" +
                "name='" + name + '\'' +
                ", type= " + (type > 0 ? "Manager" : "Operator") +
                '}';
    }
}
