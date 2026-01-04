package com.project.flashcards.repository;

import com.project.flashcards.model.Flashcard;
import com.project.flashcards.model.FlashcardSet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {
    List<Flashcard> findByFlashcardSet(FlashcardSet flashcardSet);
}
