package exercises.exercise_05;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Insert value in meters: ");
        int meters = scan.nextInt();

        System.out.println("In centimeters is " + (meters * 100));

    }

}
