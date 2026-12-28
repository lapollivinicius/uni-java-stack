package bootcamp.taskme;

import java.util.Arrays;

public class Controller {

    private static final Service service = new Service();

    public static void router(String str) {

        String command = str.split("\\s+")[0];

        switch (command) {
            case "clear":
                View.render(service.clear());
                break;
            case "reset":
                View.render(service.reset());
                break;
            case "exit":
                View.exit();
                break;
            case "help":
                View.render(service.help());
                break;
            case "list":
                View.render(service.list());
                break;
            case "add":
                View.render(service.add(str));
                break;
            case "check":
                View.render(service.check(str));
                break;
            case "delete":
                View.render(service.delete(str));
                break;
            default:
                View.render(View.error("invalid command - digit exit or help"));
        }
    }
}
