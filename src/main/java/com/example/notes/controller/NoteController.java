package com.example.notes.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notes.model.Note;
import com.example.notes.repository.NoteRepository;

@RestController // Говорит Spring: "Этот класс принимает HTTP-запросы и возвращает JSON"
@RequestMapping("/api/notes") // Все запросы к этому классу начинаются с этого адреса
public class NoteController {

    private final NoteRepository noteRepository;

    // Внедряем наш репозиторий (базу данных) в контроллер
    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // 1. GET /api/notes - Получить список ВСЕХ заметок
    @GetMapping
    public List<Note> getAllNotes() {
        return noteRepository.findAll(); // Spring Data JPA сам сделает SELECT * FROM notes
    }

    // 2. POST /api/notes - Создать новую заметку
    @PostMapping
    public Note createNote(@RequestBody Note note) {
        // @RequestBody берет JSON из запроса и превращает его в объект Note
        return noteRepository.save(note); // Сохраняет в БД
    }

    // 3. GET /api/notes/{id} - Получить ОДНУ заметку по её ID
    @GetMapping("/{id}")
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) {
        // ResponseEntity позволяет вернуть не только данные, но и HTTP-статус
        // (например, 200 OK или 404 Not Found)
        return noteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. PUT /api/notes/{id} - Обновить существующую заметку
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id, @RequestBody Note noteDetails) {
        return noteRepository.findById(id)
                .map(existingNote -> {
                    existingNote.setTitle(noteDetails.getTitle());
                    existingNote.setContent(noteDetails.getContent());
                    Note updatedNote = noteRepository.save(existingNote);
                    return ResponseEntity.ok(updatedNote);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE /api/notes/{id} - Удалить заметку
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        if (noteRepository.existsById(id)) {
            noteRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}