package com.example.notetaking.service;

import com.example.notetaking.model.Note;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NoteService {

    private final AtomicLong idGenerator = new AtomicLong(0);
    private final List<Note> notes = new CopyOnWriteArrayList<>();

    public Note createNote(String title, String content) {
        Note note = new Note(
                idGenerator.incrementAndGet(),
                title,
                content,
                LocalDateTime.now()
        );
        notes.add(note);
        return note;
    }

    public List<Note> getAllNotes() {
        return notes;
    }
}
