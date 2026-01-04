package com.project.flashcards.repository;

import com.project.flashcards.model.FlashcardSet;
import com.project.flashcards.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FlashcardSetRepository extends JpaRepository<FlashcardSet, Long> {
    List<FlashcardSet> findByOwner(User owner);
}
