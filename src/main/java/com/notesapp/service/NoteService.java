package com.notesapp.service;

import com.notesapp.dto.NoteRequest;
import com.notesapp.dto.NoteResponse;
import com.notesapp.entity.Note;
import com.notesapp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Base64;
import java.util.stream.Collectors;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public NoteResponse createNote(Long userId, NoteRequest request) {
        Note note = new Note();
        note.setUserId(userId);
        note.setTitle(request.getTitle());
        note.setDescription(request.getDescription());
        note.setColorTag(request.getColorTag());

        if (request.getImageBase64() != null && !request.getImageBase64().isEmpty()) {
            note.setImageData(Base64.getDecoder().decode(request.getImageBase64()));
        }

        Note savedNote = noteRepository.save(note);
        return convertToResponse(savedNote);
    }

    public NoteResponse updateNote(Long userId, Long noteId, NoteRequest request) {
        Optional<Note> noteOpt = noteRepository.findById(noteId);
        
        if (noteOpt.isEmpty() || !noteOpt.get().getUserId().equals(userId)) {
            return null;
        }

        Note note = noteOpt.get();
        note.setTitle(request.getTitle());
        note.setDescription(request.getDescription());
        note.setColorTag(request.getColorTag());

        if (request.getImageBase64() != null && !request.getImageBase64().isEmpty()) {
            note.setImageData(Base64.getDecoder().decode(request.getImageBase64()));
        }

        Note updatedNote = noteRepository.save(note);
        return convertToResponse(updatedNote);
    }

    public boolean deleteNote(Long userId, Long noteId) {
        Optional<Note> noteOpt = noteRepository.findById(noteId);
        
        if (noteOpt.isEmpty() || !noteOpt.get().getUserId().equals(userId)) {
            return false;
        }

        noteRepository.deleteById(noteId);
        return true;
    }

    public List<NoteResponse> getNotesByUser(Long userId) {
        return noteRepository.findByUserId(userId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public NoteResponse getNoteById(Long userId, Long noteId) {
        Optional<Note> noteOpt = noteRepository.findById(noteId);
        
        if (noteOpt.isEmpty() || !noteOpt.get().getUserId().equals(userId)) {
            return null;
        }

        return convertToResponse(noteOpt.get());
    }

    public List<NoteResponse> searchNotes(Long userId, String query) {
        return noteRepository.searchNotes(userId, query).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<NoteResponse> getNotesByColor(Long userId, String colorTag) {
        return noteRepository.findByUserIdAndColorTag(userId, colorTag).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private NoteResponse convertToResponse(Note note) {
        NoteResponse response = new NoteResponse();
        response.setId(note.getId());
        response.setTitle(note.getTitle());
        response.setDescription(note.getDescription());
        response.setColorTag(note.getColorTag());
        
        if (note.getImageData() != null) {
            response.setImageBase64(Base64.getEncoder().encodeToString(note.getImageData()));
        }
        
        response.setCreatedAt(note.getCreatedAt().toString());
        response.setUpdatedAt(note.getUpdatedAt().toString());
        
        return response;
    }
}
