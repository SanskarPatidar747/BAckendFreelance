package com.notesapp.repository;

import com.notesapp.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUserId(Long userId);
    
    @Query("SELECT n FROM Note n WHERE n.userId = ?1 AND (LOWER(n.title) LIKE LOWER(CONCAT('%', ?2, '%')) OR LOWER(n.description) LIKE LOWER(CONCAT('%', ?2, '%')))")
    List<Note> searchNotes(Long userId, String query);
    
    List<Note> findByUserIdAndColorTag(Long userId, String colorTag);
}
