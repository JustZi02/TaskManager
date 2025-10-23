package leverx.homework.service;

import leverx.homework.model.Task;
import leverx.homework.utility.TaskEnums;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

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

    //Anonymous class and lambda
    public void addTask(Task task) {
        Consumer<Task> addTaskConsumer = t -> {
            t.setId(tasks.size());
            tasks.add(t);
        };
        addTaskConsumer.accept(task);
    }

    // Lambda
    public void showAllTasks() {
        tasks.forEach(task -> System.out.println(
                task.getId() + ". [" + task.getProgress() + "] " + task.getTaskName()
                        + " (" + task.getPriority() + ")"
        ));
    }

    //Lambda
    public void markDone(int id) {
        Consumer<Integer> markDoneLambda = taskId -> {
            if (taskId >= 0 && taskId < tasks.size()) {
                tasks.get(taskId).setProgress(TaskEnums.Progress.DONE);
            } else {
                System.out.println("Invalid task id!");
            }
        };
        markDoneLambda.accept(id);
    }

    //LambdaL
    public void markInProgress(int id) {
        Consumer<Integer> markInProgressLambda = taskId -> {
            if (taskId >= 0 && taskId < tasks.size()) {
                tasks.get(taskId).setProgress(TaskEnums.Progress.IN_PROGRESS);
            } else {
                System.out.println("Invalid task id!");
            }
        };
        markInProgressLambda.accept(id);
    }



    public Optional<TaskEnums.Progress> getTaskStatus(int id) {
        //Lambda expression
        Supplier<Optional<TaskEnums.Progress>> supplier = () -> {
            if (id >= 0 && id < tasks.size()) {
                return Optional.of(tasks.get(id).getProgress());
            } else {
                return Optional.empty();
            }
        };
        return supplier.get();
    }

}
