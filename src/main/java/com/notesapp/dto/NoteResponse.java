package com.notesapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteResponse {
    private Long id;
    private String title;
    private String description;
    private String colorTag;
    private String imageBase64;
    private String createdAt;
    private String updatedAt;
}
