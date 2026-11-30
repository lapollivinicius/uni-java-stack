package exercises.exercise_97;

public class Calculate {

    public static double timesTwo(double value) {return value * 2;}

    public static double timesThree(double value) {return value * 3;}

    @CalculateWithTax(10)
    public static double timesFour(double value) {return value * 4;}

    @CalculateWithTax(20)
    public static double timesFive(double value) {return value * 5;}

}
