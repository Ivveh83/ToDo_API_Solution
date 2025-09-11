package se.lexicon.todo_app.service;

import se.lexicon.todo_app.dto.AttachmentDto;
import se.lexicon.todo_app.dto.TodoDto;
import java.util.List;

public interface TodoService {
    TodoDto create(TodoDto todoDto);
    
    TodoDto findById(Long id);
    
    List<TodoDto> findAll();
    
    TodoDto update(Long id, TodoDto todoDto, List<AttachmentDto> attachmentsToDelete);
    
    void delete(Long id);
    
    List<TodoDto> findByPersonId(Long personId);
    
    List<TodoDto> findByCompleted(boolean completed);
    
    List<TodoDto> findOverdueTodos();
}