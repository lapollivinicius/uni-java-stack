package bootcamp.racing;

public class Race {

    public static void main(String[] args) {

        int DISTANCE = 30;

        new Car(DISTANCE, 'A').start();
        new Car(DISTANCE, 'B').start();
        new Car(DISTANCE, 'C').start();


    }

}
