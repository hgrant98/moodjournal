package com.holly.moodjournal.controller;

import com.holly.moodjournal.model.MoodEntry;
import com.holly.moodjournal.service.MoodEntryService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/moods")
public class MoodEntryController {

    private final MoodEntryService moodEntryService;

    public MoodEntryController(MoodEntryService moodEntryService) {
        this.moodEntryService = moodEntryService;
    }


    @PostMapping
    public MoodEntry createEntry(@RequestBody MoodEntry entry) {
        return moodEntryService.createEntry(entry);
    }

    @GetMapping
    public List<MoodEntry> getAllEntries() {
        return moodEntryService.getAllEntries();
    }

    @GetMapping("/range")
    public List<MoodEntry> getEntriesInDateRange(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate start, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return moodEntryService.getEntriesBetween(start, end);
    }
}
