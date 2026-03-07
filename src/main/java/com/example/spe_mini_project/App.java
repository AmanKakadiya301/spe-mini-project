package com.example.spe_mini_project;

import java.util.Scanner;

public class App {
    
    public static double squareRoot(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("Cannot compute square root of negative number");
        }
        return Math.sqrt(x);
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial of negative number undefined");
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * i;
        }

        return result;
    }

    public static double naturalLog(double x) {
        if (x <= 0) {
            throw new IllegalArgumentException("Log of non-positive number undefined");
        }
        return Math.log(x);
    }

    public static double power(double a, double b) {
        return Math.pow(a, b);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Scientific Calculator =====");
            System.out.println("1. Square-Root");
            System.out.println("2. Factorial");
            System.out.println("3. Natural Log");
            System.out.println("4. Power");
            System.out.println("5. Exit");


            System.out.print("Enter your choice: ");
            
            // while (!sc.hasNextInt()) {
            //     try {
            //         Thread.sleep(2000);   // wait quietly
            //     } catch (InterruptedException e) {
            //         Thread.currentThread().interrupt();
            //     }
            // }
            System.out.flush();
            
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter number: ");
                    double x = sc.nextDouble();
                    System.out.println("Result = " + squareRoot(x));
                    break;

                case 2:
                    System.out.print("Enter number: ");
                    int f = sc.nextInt();
                    System.out.println("Result = " + factorial(f));
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    double l = sc.nextDouble();
                    System.out.println("Result = " + naturalLog(l));
                    break;

                case 4:
                    System.out.print("Enter base: ");
                    double a = sc.nextDouble();

                    System.out.print("Enter exponent: ");
                    double b = sc.nextDouble();

                    System.out.println("Result = " + power(a, b));
                    break;

                case 5:
                    System.out.println("Exiting calculator...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Enter 1-5.");
            }
        }
    }
}
