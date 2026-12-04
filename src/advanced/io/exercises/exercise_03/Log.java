package advanced.io.exercises.exercise_03;

import java.time.LocalDateTime;

public class Log {

    private LocalDateTime date;
    private String type;
    private String message;

    public Log(LocalDateTime date, String type, String message) {
        this.date = date;
        this.type = type;
        this.message = message;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return date.toString() + "|" + type.toUpperCase() + "|" + message;
    }
}
