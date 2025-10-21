package leverx.homework.data;

import leverx.homework.model.Task;
import leverx.homework.service.TaskManager;
import leverx.homework.utility.TaskEnums;

public class TaskInitializer {
    private TaskManager taskManager = TaskManager.getInstance();

    public void initialize()
    {
        taskManager.addTask(new Task(0, "Open the application",TaskEnums.Progress.IN_PROGRESS, TaskEnums.Priority.MEDIUM));
        taskManager.addTask(new Task(1, "Check packages", TaskEnums.Progress.NOT_STARTED, TaskEnums.Priority.MEDIUM));
        taskManager.addTask(new Task(2, "Give a feedback", TaskEnums.Progress.NOT_STARTED, TaskEnums.Priority.HIGH));
    }
}
