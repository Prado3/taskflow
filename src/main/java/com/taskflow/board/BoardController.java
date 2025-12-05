package com.taskflow.board;

import com.taskflow.exception.ResourceNotFoundException;
import com.taskflow.user.User;
import com.taskflow.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardRepository boardRepository;
    private final UserRepository userRepository;

    @GetMapping
    public List<BoardDto> getAll() {
        return boardRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public BoardDto getById(@PathVariable Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Board not found"));
        return toDto(board);
    }

    @PostMapping
    public BoardDto create(@RequestBody BoardDto dto) {
        Board board = Board.builder()
                .name(dto.getName())
                .build();

        boardRepository.save(board);
        return toDto(board);
    }

    @PutMapping("/{id}")
    public BoardDto update(@PathVariable Long id, @RequestBody BoardDto dto) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Board not found"));

        board.setName(dto.getName());

        boardRepository.save(board);
        return toDto(board);
    }

    @PostMapping("/{boardId}/users/{userId}")
    public BoardDto addUser(@PathVariable Long boardId, @PathVariable Long userId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResourceNotFoundException("Board not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        board.getUsers().add(user);
        boardRepository.save(board);
        return toDto(board);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!boardRepository.existsById(id)) {
            throw new ResourceNotFoundException("Board not found");
        }
        boardRepository.deleteById(id);
    }

    private BoardDto toDto(Board board) {
        BoardDto dto = new BoardDto();
        dto.setId(board.getId());
        dto.setName(board.getName());
        return dto;
    }
}
