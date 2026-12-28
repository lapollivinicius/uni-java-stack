package advanced.threads.exercises.exercise_05;

public class Main {

    public static void main(String[] args) {

        Cache cache = Cache.getInstance();

        cache.set("K1", "V1");
        cache.set("K2", "V2");
        cache.set("K3", "V3");

        String value = cache.get("K2");

        System.out.println(value);


    }

}
