package com.example.todo_list.todo;

import com.example.todo_list.global.NotFoundException;
import com.example.todo_list.todo.dto.TodoCreateRequest;
import com.example.todo_list.todo.dto.TodoUpdateRequest;
import com.example.todo_list.todo.dto.TodoResponse;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Transactional
    public TodoResponse create(TodoCreateRequest req) {
        Todo saved = todoRepository.save(new Todo(req.title(), req.content()));
        return TodoResponse.from(saved);
    }

    public List<TodoResponse> findAll() {
        return todoRepository.findAll(Sort.by(Sort.Direction.DESC, "id"))
                .stream().map(TodoResponse::from).toList();
    }

    public TodoResponse findById(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Todo not found. id=" + id));
        return TodoResponse.from(todo);
    }

    @Transactional
    public TodoResponse update(Long id, TodoUpdateRequest req) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Todo not found. id=" + id));
        todo.update(req.title(), req.content(), req.completed());
        return TodoResponse.from(todo);
    }

    @Transactional
    public void delete(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new NotFoundException("Todo not found. id=" + id);
        }
        todoRepository.deleteById(id);
    }
}