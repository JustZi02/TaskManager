package leverx.homework.model;

import leverx.homework.utility.TaskEnums;
/*import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;*/

/*@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter*/
public class Task {
    private int id;
    private String taskName;
    private TaskEnums.Progress progress;
    private TaskEnums.Priority priority;

    public Task() {
    }

    public Task(int id, String taskName, TaskEnums.Progress progress, TaskEnums.Priority priority) {
        this.id = id;
        this.taskName = taskName;
        this.progress = progress;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public TaskEnums.Progress getProgress() {
        return progress;
    }

    public void setProgress(TaskEnums.Progress progress) {
        this.progress = progress;
    }

    public TaskEnums.Priority getPriority() {
        return priority;
    }

    public void setPriority(TaskEnums.Priority priority) {
        this.priority = priority;
    }
}
