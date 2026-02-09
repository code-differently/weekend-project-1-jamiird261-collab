package org.codedifferently;

import java.util.Random;
import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter store name: ");
        String store = scan.nextLine();

        System.out.print("Enter visit ID: ");
        int visitId = scan.nextInt();

        System.out.print("Enter purchase total: ");
        double total = scan.nextDouble();

        System.out.print("Enter your budget: ");
        double budget = scan.nextDouble();

        Random random = new Random();


        Receipt receipt = new Receipt("Target", random.nextInt(91), 200);
        receipt.toString();

        System.out.println("chips"+ random.nextInt(11));

        scan.close();
    }
}