package leverx.homework.model;

import leverx.homework.utility.TaskEnums;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Task {
    private String taskName;
    private TaskEnums.Progress progress;
    private TaskEnums.Priority priority;


}
