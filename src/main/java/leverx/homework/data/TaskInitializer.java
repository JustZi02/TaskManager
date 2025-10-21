package leverx.homework.data;

import leverx.homework.model.Task;
import leverx.homework.service.TaskManager;
import leverx.homework.utility.TaskEnums;

public class TaskInitializer {
    private static TaskManager taskManager = TaskManager.getInstance();

    public static void initialize()
    {
        taskManager.addTask(new Task(0, "Open the application",TaskEnums.Progress.IN_PROGRESS, TaskEnums.Priority.MEDIUM));
        taskManager.addTask(new Task(1, "Check packages", TaskEnums.Progress.TODO, TaskEnums.Priority.MEDIUM));
        taskManager.addTask(new Task(2, "Give a feedback", TaskEnums.Progress.TODO, TaskEnums.Priority.HIGH));
    }
}
