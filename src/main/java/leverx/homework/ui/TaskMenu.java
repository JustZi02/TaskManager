package leverx.homework.ui;

import leverx.homework.model.Task;
import leverx.homework.service.TaskManager;
import leverx.homework.utility.TaskEnums;

import java.util.Optional;
import java.util.Scanner;

public class TaskMenu {

    private final TaskManager taskManager = TaskManager.getInstance();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- TASK MANAGER ---");
            System.out.println("1. Show all tasks");
            System.out.println("2. Add new task");
            System.out.println("3. Change status of task");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // чистим буфер

            switch (choice) {
                case 1 -> taskManager.showAllTasks();
                case 2 -> addTask();
                case 3 -> changeStatus();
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

        TaskEnums.Priority priority = null;
        while (priority == null) {
            System.out.print("Enter priority (LOW, MEDIUM, HIGH): ");
            String priorityStr = scanner.nextLine().trim().toUpperCase();

            try {
                priority = TaskEnums.Priority.valueOf(priorityStr);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority! Please enter one of: LOW, MEDIUM, HIGH.");
            }
        }
        taskManager.addTask(new Task(0, name, TaskEnums.Progress.TODO, priority));
        System.out.println("Task added!");
    }


    private void changeStatus() {
        System.out.print("Enter task id: ");
        int id = scanner.nextInt();
        Optional<TaskEnums.Progress> progressOptional = taskManager.getTaskStatus(id);
        if (progressOptional.isEmpty()) {
            System.out.println("Invalid task number!");
            return;
        }
        TaskEnums.Progress progress = progressOptional.get();
        switch (progress) {
            case TODO:
                taskManager.markInProgress(id);
                break;
            case IN_PROGRESS:
                taskManager.markDone(id);
                break;
            case DONE:
                System.out.println("Task was already completed!");
                break;
            default:
                System.out.println("Invalid task number!");

        }

    }
}
