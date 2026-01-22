import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class TaskManager {
    public static void main(String[] args) {
        List<Task> tasks = TaskFileHandler.loadTasks();
        boolean running = true;
        Scanner scan = new Scanner(System.in);
        while (running) {
            System.out.println("==== Task Manager ====");
            System.out.println("1. View Tasks");
            System.out.println("2. Add Task");
            System.out.println("3. Mark Task as Complete");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            String choice = scan.nextLine();
            if(choice == null) {
                System.out.println("No choice selected");
                return;
            }
            if (choice.equals("1")) {
                viewTasks(tasks);
            }
            else if (choice.equals("2")) {
                addTask(tasks, scan);
            }
            else if (choice.equals("3")) {
                markTaskComplete(tasks, scan);
            }
            else if (choice.equals("4")) {
                deleteTask(tasks, scan);
            }
            else if (choice.equals("5")) {
                TaskFileHandler.saveTasks(tasks);
                System.out.println("Tasks have been saved. Exiting...");
                running = false;
            }
        }
    }

    private static void viewTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found. ");
        }

        else {
            for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    private static void addTask(List<Task> tasks, Scanner scan) {
        System.out.print("Enter the title of your task: ");
        String title = scan.nextLine();

        System.out.print("Enter the description of your task: ");
        String description = scan.nextLine();
        
        System.out.print("Enter the due date of your task: ");

        try {
            LocalDate dueDate = LocalDate.parse(scan.nextLine());
            Task newTask = new Task(title, description, dueDate, false);
            tasks.add(newTask);
            System.out.println("Task added.");
        } 

        catch (Exception e) {
        System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    private static void markTaskComplete(List<Task> tasks, Scanner scan) {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }

        System.out.println("Enter the task number to mark as complete: ");
        String input = scan.nextLine();

        try {
            int taskNum = Integer.parseInt(input);
            int index = taskNum - 1;

            if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markComplete();
            System.out.println("Task marked as complete.");
            } 
            else {
                System.out.println("Invalid task number.");
            }
        } 

        catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private static void deleteTask(List<Task> tasks, Scanner scan) {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }

        System.out.println("Enter the task number to delete it: ");
        String input = scan.nextLine();

        try {
            int taskNum = Integer.parseInt(input);
            int index = taskNum - 1;

            if (index >= 0 && index < tasks.size()) {
                tasks.remove(index);
                System.out.println("Task has been deleted.");
            } 
            else {
                System.out.println("Invalid task number.");
            }
            
        } 
        
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}
