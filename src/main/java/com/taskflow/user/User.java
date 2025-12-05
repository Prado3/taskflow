package com.taskflow.user;

import com.taskflow.board.Board;
import com.taskflow.task.Task;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    // Many-to-Many with Boards
    @ManyToMany(mappedBy = "users")
    private Set<Board> boards = new HashSet<>();

    // One user can create many tasks
    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL)
    private Set<Task> tasks = new HashSet<>();
}
