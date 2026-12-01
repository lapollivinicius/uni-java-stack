package exercises.exercise_08;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Earn per hour: ");
        double earnPerHour = scan.nextDouble();

        double salary = earnPerHour * 8 * 20;

        System.out.println("Your salary is $" + salary);

    }

}
