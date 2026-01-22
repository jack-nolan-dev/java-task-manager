import java.time.LocalDate;

public class Task {
    private String title;
    private String description;
    private LocalDate dueDate;
    private boolean isCompleted;

    public Task(String title, String description, LocalDate dueDate, boolean isCompleted) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isCompleted = isCompleted;
    }

    @Override
    public String toString() {
        String status = isCompleted ? "Completed" : "Incomplete";
        return title + " (Due: " + dueDate + ") - " + status;
    }

    public void markComplete() {
        this.isCompleted = true;
    }

    public String toFileString() {
        return title + ";;" + description + ";;" + dueDate + ";;" + isCompleted;
    }
   
    public static Task fromFileString(String line) {
        String[] parts = line.split(";;");
        String title = parts[0];
        String description = parts[1];
        LocalDate dueDate = LocalDate.parse(parts[2]);
        boolean isCompleted = Boolean.parseBoolean(parts[3]);
        return new Task(title, description, dueDate, isCompleted);
    }

}
