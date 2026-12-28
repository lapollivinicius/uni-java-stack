package bootcamp.taskme;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Service {

    private static final Model model = new Model();

    public String add(String str) {

        String[] arr = Arrays.stream(str.split("\\s+(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)"))
                .map(s -> s.replaceAll("^\"|\"$", ""))
                .toArray(String[]::new);

        if (arr[1] == null || arr[1].isBlank()) {
            return View.error("invalid description - consult help");
        }

        try {
            String description = arr[1];
            int deadline = Integer.parseInt(arr[2]);
            Task task = new Task(description, deadline);
            model.create(task);
            return View.success("task added");
        } catch (NumberFormatException e) {
            return View.error("invalid deadline - consult help" );
        } catch (Exception e) {
            return View.error("error to add the task");
        }
    }

    public String check(String str) {

        String[] arr = str.split("\\s+");

        try {
            int id = Integer.parseInt(arr[1]);
            Optional<Task> optionalTask = model.read(id);
            if(optionalTask.isEmpty()) return View.error("task not found");
            Task task = optionalTask.get();
            task.setChecked(true);
            model.update(task);
            return View.success("task checked");
        } catch (NumberFormatException e) {
            return View.error("invalid id - consult help");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return View.error("error to check the task");
        }
    }

    public String delete(String str) {

        String[] arr = str.split("\\s+");

        try {
            int id = Integer.parseInt(arr[1]);
            model.delete(id);
            return View.success("task deleted");
        } catch (NumberFormatException e) {
            return View.error("invalid id - consult help");
        } catch (Exception e) {
            return View.error("error to delete task");
        }

    }

    public String list() {
        StringBuilder result = new StringBuilder();

        try {
            List<Task> tasks = model.readAll();

            if (tasks.isEmpty()) return View.error("there's no tasks");
            result.append(String.format("\033[44m%-30s\033[0m\n", "TASKS"));
            result.append(String.format("\033[0;34m%-5s | %-5s | %-20s\033[0m\n", "ID", "DL", "DESCRIPTION"));

            for (Task task: tasks) {
                int deadline = task.getCreated_at().plusHours(task.getDeadline()).minusHours(LocalDateTime.now().getHour()).getHour();
                if (!task.isChecked()) {
                    result.append(
                            String.format("%-5s | %-5s | %-20s\n",
                                    task.getId(),
                                    (deadline + "h"),
                                    task.getDescription()
                            )
                    );
                } else {
                    result.append(
                            String.format("\033[0;32m%-5s | %-5s | %-20s\033[0m\n",
                                    task.getId(),
                                    (deadline + "h"),
                                    task.getDescription()
                            )
                    );
                }
            }

            return result.toString();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return View.error("error to readAll tasks");
        }

    }

    public String clear() {

        try {
            List<Task> tasks = model.readAll();

            if (tasks.isEmpty()) return "tasks not found";

            List<Integer> checkedTaskIds = tasks
                    .stream()
                    .filter(Task::isChecked)
                    .map(Task::getId)
                    .toList();

            if (checkedTaskIds.isEmpty()) return "there's no checked tasks";

            for (Integer id : checkedTaskIds) { model.delete(id); }

            return View.success("task list cleaned");
        } catch (Exception e) {
            return View.error("error to clean task list");
        }
    }

    public String help() {
        return """
                THIS IS A TASK-ME CLI - with java
                follow the commands:
                \033[0;34madd\033[0m    -> add <description:string> <dl:int> (use " to description)
                \033[0;36muse to add a task\033[0m
               \s
                \033[0;34mlist\033[0m   -> list
                \033[0;36muse to list the tasks (checked tasks in green)\033[0m
                \s
                \033[0;34mdelete\033[0m -> delete <id:int>
                \033[0;36muse to delete a task\033[0m
               \s
                \033[0;34mcheck\033[0m  -> check <id:int>
                \033[0;36muse to check a task\033[0m
               \s
                \033[0;34mclean\033[0m  -> clean
                \033[0;36muse to delete all checked tasks\033[0m
               \s
                \033[0;34mreset\033[0m  -> reset (needs confirmation)
                \033[0;36muse to delete all task\033[0m
               \s
                \033[0;34mexit\033[0m   -> exit
                \033[0;36muse to terminate the taskme\033[0m
               \s""";
    }

    public String reset() {

        while (true) {
            System.out.print("are you sure? (Y/N) ");
            String input = View.input().toLowerCase();
            if (input.equals("y")) {
                break;
            } else if (input.equals("n")) {
                return View.error("nothing changed");
            }
        }

        try {
            List<Task> tasks = model.readAll();

            if (tasks.isEmpty()) return "tasks not found";

            List<Integer> taskIds = tasks
                    .stream()
                    .map(Task::getId)
                    .toList();

            for (Integer id : taskIds) { model.delete(id); }

            return View.success("task list reset");
        } catch (Exception e) {
            return View.error("error to reset");
        }
    }

}
