package bootcamp.taskme;

import java.time.LocalDateTime;

public class Task {

    private int id;
    private String description;
    private int deadline;
    private boolean checked;
    private LocalDateTime created_at;

    public Task(
            int id,
            String description,
            int deadline,
            boolean checked,
            LocalDateTime created_at
    ) {
        this.id = id;
        this.description = description;
        this.deadline = deadline;
        this.checked = checked;
        this.created_at = created_at;
    }

    public Task(
            String description,
            int deadline
    ) {
        this.description = description;
        this.deadline = deadline;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDeadline() {
        return deadline;
    }

    public void setDeadline(int deadline) {
        this.deadline = deadline;
    }

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }
}
