package com.holly.moodjournal.service;

import com.holly.moodjournal.model.MoodEntry;
import com.holly.moodjournal.repository.MoodEntryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MoodEntryService {

    private final MoodEntryRepository moodEntryRepository;

    public MoodEntryService(MoodEntryRepository moodEntryRepository) {
        this.moodEntryRepository = moodEntryRepository;
    }

    public MoodEntry createEntry(MoodEntry entry) {
        return moodEntryRepository.save(entry);
    }

    public List<MoodEntry> getAllEntries() {
        return moodEntryRepository.findAll();
    }

    public List<MoodEntry> getEntriesBetween(LocalDate start, LocalDate end) {
        return moodEntryRepository.findByEntryDateBetweenOrderByEntryDateAsc(start, end);
    }
}
