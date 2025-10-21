package leverx.homework.model;

import leverx.homework.utility.TaskEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Task {
    private int id;
    private String taskName;
    private TaskEnums.Progress progress;
    private TaskEnums.Priority priority;


}
