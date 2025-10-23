package leverx.homework.data;

import leverx.homework.model.Task;
import leverx.homework.service.TaskManager;
import leverx.homework.utility.TaskEnums;

import java.util.function.Consumer;

public class TaskInitializer {
    private static final TaskManager taskManager = TaskManager.getInstance();

    public static void initialize() {
        // Lambda expression
        Consumer<Task> addTaskConsumer = task -> taskManager.addTask(task);

        addTaskConsumer.accept(new Task(0, "Open the application", TaskEnums.Progress.IN_PROGRESS, TaskEnums.Priority.MEDIUM));
        addTaskConsumer.accept(new Task(1, "Check packages", TaskEnums.Progress.TODO, TaskEnums.Priority.MEDIUM));
        addTaskConsumer.accept(new Task(2, "Give a feedback", TaskEnums.Progress.TODO, TaskEnums.Priority.HIGH));
    }
}
