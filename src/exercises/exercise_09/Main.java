package exercises.exercise_09;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Temperature in fahrenheit: ");
        double f = scan.nextDouble();

        double c = (5 * (f - 32) / 9);
        System.out.printf("Temperature in celsius is %.2f", c);

    }

}
