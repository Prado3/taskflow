package com.taskflow.task;

import com.taskflow.board.Board;
import com.taskflow.user.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    // Many tasks belong to one board
    @ManyToOne
    @JoinColumn(name = "board_id")
    private Board board;

    // Many tasks created by one user
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}
