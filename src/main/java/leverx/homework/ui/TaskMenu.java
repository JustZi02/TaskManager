package leverx.homework.ui;

import leverx.homework.model.Task;
import leverx.homework.service.TaskManager;
import leverx.homework.utility.TaskEnums;

import java.util.Scanner;

public class TaskMenu {

   private final TaskManager taskManager = TaskManager.getInstance();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- TASK MANAGER ---");
            System.out.println("1. Show all tasks");
            System.out.println("2. Add new task");
            System.out.println("3. Mark task as done");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // чистим буфер

            switch (choice) {
                case 1 -> taskManager.showAllTasks();
                case 2 -> addTask();
                case 3 -> markDone();
                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void addTask() {
        System.out.print("Enter task name: ");
        String name = scanner.nextLine();

        System.out.print("Enter priority (LOW, MEDIUM, HIGH): ");
        String priorityStr = scanner.nextLine().toUpperCase();

        taskManager.addTask(new Task(0, name, TaskEnums.Progress.TODO,TaskEnums.Priority.valueOf(priorityStr)));
        System.out.println("Task added!");
    }

    private void markDone() {
        System.out.print("Enter task id: ");
        int id = scanner.nextInt();
        taskManager.markDone(id);
    }
}
