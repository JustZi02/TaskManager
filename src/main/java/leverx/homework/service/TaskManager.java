package leverx.homework.service;

import leverx.homework.model.Task;
import leverx.homework.utility.TaskEnums;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskManager {
    private final List<Task> tasks;
    private static TaskManager instance;

    public static TaskManager getInstance() {
        if (instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }

    private TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        task.setId(tasks.size()); // автоназначение ID
        tasks.add(task);
    }

    public void showAllTasks() {

        //Local class
        class TaskOutput
        {
            public String display(Task display_task)
            {
               return (display_task.getId()
                        + ". [" + display_task.getProgress() + "] "
                        + display_task.getTaskName()
                        + " (" + display_task.getPriority() + ")");
            }
        }
        for (Task task : tasks) {
            System.out.println(new TaskOutput().display(task));
        }
    }

    public void markDone(int id) {
        if (id >= 0 && id < tasks.size()) {
            tasks.get(id).setProgress(TaskEnums.Progress.DONE);
        } else {
            System.out.println("Invalid task id!");
        }
    }

    public void markInProgress(int id) {
        if (id >= 0 && id < tasks.size()) {
            tasks.get(id).setProgress(TaskEnums.Progress.IN_PROGRESS);
        } else {
            System.out.println("Invalid task id!");
        }
    }

    public Optional<TaskEnums.Progress> getTaskStatus(int id) {
        //Anonymous class
        return new java.util.function.Supplier<Optional<TaskEnums.Progress>>() {
            @Override
            public Optional<TaskEnums.Progress> get() {
                if (id >= 0 && id < tasks.size()) {
                    return Optional.of(tasks.get(id).getProgress());
                }
                return Optional.empty();
            }
        }.get();
    }

}
