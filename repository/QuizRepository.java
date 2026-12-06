
package com.example.onlinequiz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.onlinequiz.entity.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {

    List<Quiz> findByActiveTrue();

    List<Quiz> findByTitleContainingIgnoreCase(String title);
}
