package com.holly.moodjournal.controller;

import com.holly.moodjournal.model.MoodEntry;
import com.holly.moodjournal.service.MoodEntryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
