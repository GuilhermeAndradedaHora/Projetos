package Calculadora;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------CALCULATOR----------");
        int value = 1;
        while (value != 0){

            System.out.println();
            System.out.println("Enter the first number: ");
            double n1 = sc.nextDouble();
            System.out.println("Enter the second number: ");
            double n2 = sc.nextDouble();

            System.out.println("Choose operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            double result;

            switch(operator){
                case '+':
                    result = n1 + n2;
                    break;
                case '-':
                    result = n1 - n2;
                    break;
                case '*':
                    result = n1 * n2;
                    break;
                case '/':
                    result = n1 / n2;
                    break;
                default:
                    System.out.println("Operação Inválida");
                    return;
            }

            System.out.println(n1 +" "+ operator +" "+ n2 +": " + result);
            System.out.println();

            System.out.println("Enter 1 to proceed to calculation");
            System.out.println("Enter 0 to close the application");
            value = sc.nextInt();

        }


        sc.close();
    }
}