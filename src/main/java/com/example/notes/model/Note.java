package com.example.notes.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity // Говорит Spring: "Этот класс связан с таблицей в БД"
@Table(name = "notes") // Название таблицы в базе данных
public class Note {

    @Id // Это первичный ключ (PRIMARY KEY)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // БД сама будет генерировать ID (AUTO_INCREMENT)
    private Long id;

    @Column(nullable = false) // В SQL это будет NOT NULL
    private String title;

    @Column(nullable = false, length = 1000) // Текст заметки, максимум 1000 символов
    private String content;

    @Column(name = "created_at", updatable = false) // Колонка в БД будет называться created_at
    private LocalDateTime createdAt;

    // Пустой конструктор обязателен для JPA
    public Note() {
        this.createdAt = LocalDateTime.now(); // При создании заметки ставим текущее время
    }

    // --- Геттеры и сеттеры (нужны, чтобы Spring мог читать и записывать данные)
    // ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}