package advanced.annotation.exercises.exercise_02;

import java.util.List;

@Component
public class UserRepository {

    @Autowired
    private List<String> database;

    @PostConstruct
    public void connect() {
        System.out.println("connecting...");
    }

    public void setup() {
        System.out.println("Creating tables...");
    }

}
