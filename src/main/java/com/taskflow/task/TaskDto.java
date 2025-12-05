package com.taskflow.task;

import lombok.Data;

@Data
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Long boardId;
    private Long createdById;
}
