/**
 *World population growth calculator
 * By Sabelo Mojapelo
 * 8 September 2025
 */

import java.util.Scanner;
public class WorldPopulationGrowthCalculator {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter current world population: ");
        double population = input.nextDouble();
        
        System.out.print("Enter the time interval in years: ");
        double time = input.nextDouble();
        
        double newPopulation = population * Math.pow(1.00836, time);
        
        System.out.printf("%s%.0f%s%.0f", "The world population in ", time, " years will be ", newPopulation);
    }
}
