package bootcamp.taskme;

public class Main {

    public static void main(String[] args) {

        View.render("\033[41mWELLCOME TO TASKME CLI\033[0m");
        View.render("\033[0;33muse \"help\" to know more");

        while (true) {
            Controller.router(View.input());
        }
    }


}
