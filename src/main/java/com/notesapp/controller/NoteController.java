package com.notesapp.controller;

import com.notesapp.dto.NoteRequest;
import com.notesapp.dto.NoteResponse;
import com.notesapp.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<NoteResponse> createNote(@PathVariable Long userId, @RequestBody NoteRequest request) {
        NoteResponse response = noteService.createNote(userId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<NoteResponse>> getNotes(@PathVariable Long userId) {
        List<NoteResponse> notes = noteService.getNotesByUser(userId);
        return ResponseEntity.ok(notes);
    }

    @GetMapping("/{userId}/note/{noteId}")
    public ResponseEntity<NoteResponse> getNoteById(@PathVariable Long userId, @PathVariable Long noteId) {
        NoteResponse note = noteService.getNoteById(userId, noteId);
        if (note == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(note);
    }

    @PutMapping("/update/{userId}/{noteId}")
    public ResponseEntity<NoteResponse> updateNote(@PathVariable Long userId, @PathVariable Long noteId, @RequestBody NoteRequest request) {
        NoteResponse response = noteService.updateNote(userId, noteId, request);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{userId}/{noteId}")
    public ResponseEntity<String> deleteNote(@PathVariable Long userId, @PathVariable Long noteId) {
        boolean deleted = noteService.deleteNote(userId, noteId);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Note deleted successfully");
    }

    @GetMapping("/search/{userId}")
    public ResponseEntity<List<NoteResponse>> searchNotes(@PathVariable Long userId, @RequestParam String query) {
        List<NoteResponse> notes = noteService.searchNotes(userId, query);
        return ResponseEntity.ok(notes);
    }

    @GetMapping("/filter/{userId}/{colorTag}")
    public ResponseEntity<List<NoteResponse>> filterByColor(@PathVariable Long userId, @PathVariable String colorTag) {
        List<NoteResponse> notes = noteService.getNotesByColor(userId, colorTag);
        return ResponseEntity.ok(notes);
    }
}
